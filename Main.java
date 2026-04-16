import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==== Simple Calculator ====");

        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        System.out.print("Choose operation (+, -, *, /): ");
        char op = input.next().charAt(0);

        double answer = 0;
        boolean valid = true;

        switch (op) {

            case '+':
                answer = first + second;
                break;

            case '-':
                answer = first - second;
                break;

            case '*':
                answer = first * second;
                break;

            case '/':
                if (second != 0) {
                    answer = first / second;
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                    valid = false;
                }
                break;

            default:
                System.out.println("Invalid operation selected!");
                valid = false;
        }

        if (valid) {
            System.out.println("Result: " + first + " " + op + " " + second + " = " + answer);
        }

        input.close();
    }
}