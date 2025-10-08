package vf4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class n0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierFingerprintDialog f381448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog) {
        super(false);
        this.f381448d = wcPayCashierFingerprintDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "click switch payway", null);
        WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog = this.f381448d;
        wcPayCashierFingerprintDialog.dismiss();
        r0 r0Var = wcPayCashierFingerprintDialog.f170196m;
        if (r0Var != null) {
            u uVar = (u) r0Var;
            uVar.getClass();
            m2.j("MicroMsg.WcPayCashierDialog", "switch pay way", null);
            WcPayCashierDialog wcPayCashierDialog = uVar.f381464a;
            wcPayCashierDialog.Q = true;
            wcPayCashierDialog.f170168d.setVisibility(0);
            wcPayCashierDialog.E = null;
            WcPayCashierDialog.d(wcPayCashierDialog);
        }
    }
}
