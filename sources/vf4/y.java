package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class y implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381470d;

    public y(WcPayCashierDialog wcPayCashierDialog) {
        this.f381470d = wcPayCashierDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WcPayCashierDialog", "on dismissed", null);
        WcPayCashierDialog wcPayCashierDialog = this.f381470d;
        wcPayCashierDialog.Z = true;
        Iterator it = wcPayCashierDialog.f170187x0.iterator();
        while (it.hasNext()) {
            a aVar = (a) ((h0) it.next());
            aVar.getClass();
            m2.j("MicroMsg.WcPayCashierBankcardDialog", "cashier dialog has dismissed", null);
            aVar.f381403a.dismiss();
        }
        r1.r0(wcPayCashierDialog.f170176o, wcPayCashierDialog.f170186x);
    }
}
