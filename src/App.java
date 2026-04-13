import java.util.Scanner;
public class App {
    public static boolean validarPar(int numero) {
        return numero % 2 == 0;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        if (validarPar(numero)) {
            System.out.println("O número é PAR.");
        } else {
            System.out.println("O número é ÍMPAR.");
        }

        scanner.close();
    }
}