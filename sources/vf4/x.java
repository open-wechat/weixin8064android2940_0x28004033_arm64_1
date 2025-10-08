package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381469d;

    public x(WcPayCashierDialog wcPayCashierDialog) {
        this.f381469d = wcPayCashierDialog;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WcPayCashierDialog", "on canceled", null);
        WcPayCashierDialog wcPayCashierDialog = this.f381469d;
        wcPayCashierDialog.Z = true;
        g0 g0Var = wcPayCashierDialog.f170178p0;
        if (g0Var != null) {
            g0Var.onCancel();
        }
    }
}
