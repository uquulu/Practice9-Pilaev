import java.util.Scanner;

public class Task1 {


    public static String inputString() {
        Scanner sc = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Введіть строку (мін. 2 слова, кожне ≥ 3 символів): ");
            input = sc.nextLine().trim();

            String[] words = input.split("\\s+");

            if (words.length < 2) {
                System.out.println("Помилка: потрібно мінімум 2 слова.");
                continue;
            }

            boolean valid = true;
            for (String word : words) {
                if (word.length() < 3) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return input;
            } else {
                System.out.println("Помилка: кожне слово має містити мінімум 3 символи.");
            }
        }
    }


    public static String reverseString(String s) {
        return new StringBuilder(s).reverse().toString();
    }


    public static String reverseWords(String s) {
        String[] words = s.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            result.append(new StringBuilder(word).reverse()).append(" ");
        }

        return result.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = inputString();

        System.out.println("Оберіть дію:");
        System.out.println("1 - Перевернути всю строку");
        System.out.println("2 - Перевернути кожне слово");

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Результат: " + reverseString(text));
        } else if (choice == 2) {
            System.out.println("Результат: " + reverseWords(text));
        } else {
            System.out.println("Невірний вибір.");
        }
    }
}