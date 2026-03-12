import java.util.Scanner;
//Inicializar dados do cliente
//Menu de opções
//Visualização do saldo
//Enviar valor
//Receber valor
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double saldoInicial = 2500;
        int opcao = 0;
        System.out.println("Dados iniciais do cliente: \nNome: Vinicius Santos\nTipo da conta: Corrente\nSaldo Inicial: R$ " + saldoInicial);
        System.out.println("Operações");
        System.out.println("1- Consultar saldos\n2- Receber valor\n3- Transferir valor\n4- Sair");

        while (opcao != 4){
            System.out.println("Digite a opção desejada: ");
            opcao = scanner.nextInt();
            if (opcao == 1){
                System.out.println("Saldo atual: " + saldoInicial);
            } else if (opcao == 2) {
                System.out.println("Informe o valor a receber: ");
                double recebeValor = scanner.nextDouble();
                saldoInicial = saldoInicial + recebeValor;
                System.out.println("Saldo atualizado: R$" + saldoInicial);
            } else if (opcao == 3) {
                System.out.println("Informe o valor de tranferência: ");
                double enviaValor = scanner.nextDouble();
                saldoInicial = saldoInicial - enviaValor;
                System.out.println("Saldo atualizado: R$" + saldoInicial);
            } else if (opcao == 4) {
                System.out.println("Obrigado, volte sempre!");
                break;
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }
}
