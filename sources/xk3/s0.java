package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;

/* loaded from: classes10.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f424516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BankRemitMoneyInputUI f424517e;

    public s0(BankRemitMoneyInputUI bankRemitMoneyInputUI, int i16) {
        this.f424517e = bankRemitMoneyInputUI;
        this.f424516d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f424517e.f147211m.scrollBy(0, this.f424516d);
    }
}
