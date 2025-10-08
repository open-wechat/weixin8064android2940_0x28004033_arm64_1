package xk3;

import android.app.Dialog;
import android.content.DialogInterface;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f424470d;

    public f0(g0 g0Var) {
        this.f424470d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.BankRemitBankcardInputUI", "coperationTipDialogNoTransparent onCancel()", null);
        g0 g0Var = this.f424470d;
        BankRemitBankcardInputUI bankRemitBankcardInputUI = g0Var.f424474e;
        bankRemitBankcardInputUI.U = false;
        bankRemitBankcardInputUI.T = false;
        Dialog dialog = bankRemitBankcardInputUI.E;
        if (dialog != null && dialog.isShowing()) {
            g0Var.f424474e.E.dismiss();
        }
        if (g0Var.f424474e.getContentView().getVisibility() == 8 || g0Var.f424474e.getContentView().getVisibility() == 4) {
            m2.j("MicroMsg.BankRemitBankcardInputUI", "usr cancel, & visibility not visiable, so finish", null);
            g0Var.f424474e.finish();
        }
        g0Var.f424474e.forceCancel();
    }
}
