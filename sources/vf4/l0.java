package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class l0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayCashierFingerprintDialog f381444d;

    public l0(WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog) {
        this.f381444d = wcPayCashierFingerprintDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "dialog dismiss", null);
        WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog = this.f381444d;
        q0 q0Var = wcPayCashierFingerprintDialog.f170195i;
        if (q0Var != null) {
            m2.j("MicroMsg.WcPayCashierFingerprintDialog", "release fingerprint", null);
            q0Var.f381457c.cancel();
            qd5.m.c().b();
            q0Var.f381457c = null;
            wcPayCashierFingerprintDialog.f170195i = null;
        }
        wcPayCashierFingerprintDialog.f170196m = null;
    }
}
