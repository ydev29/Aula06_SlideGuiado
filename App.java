//Nome: Yuri Gabriel Carajá de Assunção
//Matrícula: 1261944881

public class App {
    public static int maior(int a, int b) {
    if (a > b) {
        return a;
    } else {
        return b;
    }
    }

    public static void main(String[] args) {
        int maximo = maior(10, 42);
        System.out.println("O maior número é: " + maximo);
    }
}