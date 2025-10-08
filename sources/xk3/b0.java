package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;

/* loaded from: classes10.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f424457d;

    public b0(c0 c0Var) {
        this.f424457d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424457d.f424461d;
        int i16 = BankRemitBankcardInputUI.X;
        bankRemitBankcardInputUI.V6();
    }
}
