package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.a2;

/* loaded from: classes10.dex */
public class k0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayCashierFingerprintDialog f381442d;

    public k0(WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog) {
        this.f381442d = wcPayCashierFingerprintDialog;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        r0 r0Var = this.f381442d.f170196m;
        if (r0Var != null) {
            u uVar = (u) r0Var;
            uVar.getClass();
            m2.j("MicroMsg.WcPayCashierDialog", "verify canceled", null);
            WcPayCashierDialog wcPayCashierDialog = uVar.f381464a;
            wcPayCashierDialog.Q = true;
            wcPayCashierDialog.f170168d.setVisibility(0);
            wcPayCashierDialog.E = null;
            PayInfo payInfo = wcPayCashierDialog.L;
            a2.a(payInfo != null ? payInfo.f181649e : 0, payInfo == null ? "" : payInfo.f181654m, 24, "");
        }
    }
}
