package vf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f381417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(false);
        this.f381417d = iVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        i iVar = this.f381417d;
        iVar.dismiss();
        h hVar = iVar.f381433v;
        if (hVar != null) {
            m2.j("MicroMsg.WcPayCashierDialog", "on click add new bankcard", null);
            WcPayCashierDialog wcPayCashierDialog = ((w) hVar).f381468c;
            ((ArrayList) wcPayCashierDialog.f170187x0).remove(wcPayCashierDialog.F.f381434w);
            wcPayCashierDialog.F = null;
            g0 g0Var = wcPayCashierDialog.f170178p0;
            if (g0Var != null) {
                g0Var.a();
            }
            wcPayCashierDialog.dismiss();
        }
    }
}
