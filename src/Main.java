public class RabbitAndTurtle {
    public static void main(String[] args) {
        // Создаём два потока с разными приоритетами
        AnimalThread rabbit = new AnimalThread("Кролик", Thread.NORM_PRIORITY + 2);
        AnimalThread turtle = new AnimalThread("Черепашка", Thread.NORM_PRIORITY - 2);

        rabbit.start();
        turtle.start();

        // Контролируем гонку
        while (rabbit.isAlive() && turtle.isAlive()) {
            int diff = rabbit.getDistance() - turtle.getDistance();

            // Если один сильно отстал — повышаем ему приоритет
            if (diff > 5) {
                turtle.setPriority(Thread.MAX_PRIORITY);
                rabbit.setPriority(Thread.MIN_PRIORITY);
            } else if (diff < -5) {
                rabbit.setPriority(Thread.MAX_PRIORITY);
                turtle.setPriority(Thread.MIN_PRIORITY);
            } else {
                // Примерно равны — ставим обычный приоритет
                rabbit.setPriority(Thread.NORM_PRIORITY);
                turtle.setPriority(Thread.NORM_PRIORITY);
            }

            try {
                Thread.sleep(100); // чтобы не перегружать процессор
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\nГонка окончена!");
    }
}

class AnimalThread extends Thread {
    private String animalName;
    private int distance = 0;
    private static final int FINISH = 200;

    public AnimalThread(String name, int priority) {
        this.animalName = name;
        this.setName(name);
        this.setPriority(priority);
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public void run() {
        while (distance < FINISH) {
            distance++;
            System.out.println(animalName + " пробежал " + distance + " м");
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(animalName + " достиг финиша!");
    }
}
