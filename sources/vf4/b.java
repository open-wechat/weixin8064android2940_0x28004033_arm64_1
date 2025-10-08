package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ i f381405d;

    public b(i iVar) {
        this.f381405d = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        h hVar = this.f381405d.f381433v;
        if (hVar != null) {
            w wVar = (w) hVar;
            m2.j("MicroMsg.WcPayCashierDialog", "on bankcard dialog cancel", null);
            WcPayCashierDialog wcPayCashierDialog = wVar.f381468c;
            ((ArrayList) wcPayCashierDialog.f170187x0).remove(wcPayCashierDialog.F.f381434w);
            wcPayCashierDialog.F = null;
            if (wVar.f381467b) {
                wcPayCashierDialog.show();
            } else {
                wcPayCashierDialog.show();
            }
        }
    }
}
