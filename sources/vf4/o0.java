package vf4;

import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;

/* loaded from: classes10.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierFingerprintDialog f381451d;

    public o0(WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog) {
        this.f381451d = wcPayCashierFingerprintDialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f381451d.e();
    }
}
