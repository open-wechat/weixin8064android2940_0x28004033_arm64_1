package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ r f381454d;

    public q(r rVar) {
        this.f381454d = rVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WcPayCashierDialog", "on cancel", null);
        WcPayCashierDialog wcPayCashierDialog = this.f381454d.f381460e;
        wcPayCashierDialog.G = null;
        wcPayCashierDialog.show();
    }
}
