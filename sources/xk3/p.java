package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424503d;

    public p(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424503d = bankRemitBankcardInputUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f424503d.showVKB();
    }
}
