import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        String cpf;
        int tamanhoCpf;

        System.out.print("Informe o seu CPF:  "); cpf = leia.next();
        tamanhoCpf = cpf.length();

        if(tamanhoCpf == 11){
            System.out.println("\nA sequencia informada tem a quantidade de caracteres ideal para ser um CPF!\n");
            int contNumeros = 0;
            for(int i = 0; i < tamanhoCpf; i ++){
                if (Character.isDigit(cpf.charAt(i))){
                    contNumeros ++;
                }
            }
            if (contNumeros == 11) {
                System.out.println("Esse CPF tem 11 números, ideal para um CPF!\n");
                System.out.println("CPF formatado: \n");
                for (int i = 0; i < tamanhoCpf; i++) {
                    System.out.print(cpf.charAt(i));
                    if (i == 2 || i == 5) {
                        System.out.print(".");
                    }
                    if (i == 8) {
                        System.out.print("-");
                    }
                }
                System.out.println("\n");
                validaDigito(cpf);
            }
            else{
                System.out.println("Mas não contém a quantidade de números ideal para formar um CPF!\n");
            }
        }
        else {
            System.out.println("A sequecia informada não tem a quantidade de caracteres ideal para ser um CPF!\n");
        }
        System.out.println();
        leia.close();
    }
    public static void validaDigito(String cpf){
        int soma = 0;
        int multiplicador = 10;
        for(int x = 0; x < 9; x ++){
            soma += Character.getNumericValue(cpf.charAt(x)) * multiplicador;
            multiplicador -= 1;
        }
        int resto = soma % 11;
        int digitoVerificador1 = (resto < 2) ? 0 : (11 - resto);

        if(digitoVerificador1 == Character.getNumericValue(cpf.charAt(9))){
            soma = 0;
            multiplicador = 11;
            for (int i = 0; i < 10; i++) {
                soma += Character.getNumericValue(cpf.charAt(i)) * multiplicador;
                multiplicador -= 1;
            }
            int resto2 = soma % 11;
            int digitoVerificador2 = (resto2 < 2) ? 0 : (11 - resto2);

            if(digitoVerificador2 == Character.getNumericValue(cpf.charAt(10))){
                System.out.println("O CPF informado passou no nosso teste de verificação e é Válido!\n");
            }else {
                System.out.println("O CPF informado não passou no teste do segundo dígito e portanto não é Válido!\n");
            }
        }else{
            System.out.println("O CPF informado não passou no teste do primeiro dígito e portanto não é Válido!\n");
        }
    }
}