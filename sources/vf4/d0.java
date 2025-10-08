package vf4;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sb;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.ui.r1;
import cq2.e1;
import cq2.j2;

/* loaded from: classes10.dex */
public class d0 extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381410e;

    public d0(WcPayCashierDialog wcPayCashierDialog) {
        this.f381410e = wcPayCashierDialog;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) throws Resources.NotFoundException {
        WcPayCashierDialog wcPayCashierDialog = this.f381410e;
        m2.j("MicroMsg.WcPayCashierDialog", "click pay btn: %s", Integer.valueOf(wcPayCashierDialog.f170167J));
        PayInfo payInfo = wcPayCashierDialog.L;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 20, "");
        wcPayCashierDialog.D();
        int i16 = wcPayCashierDialog.f170167J;
        if (i16 != 1) {
            if (i16 != 2) {
                m2.j("MicroMsg.WcPayCashierDialog", "wrong mode, switch pwd", null);
                wcPayCashierDialog.C(true);
                return;
            }
            wcPayCashierDialog.getClass();
            m2.j("MicroMsg.WcPayCashierDialog", "go to verify faceid", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15817, 3);
            wcPayCashierDialog.Q = false;
            i14.n.b();
            e1 e1Var = (e1) bv4.n0.c(e1.class);
            Bundle bundle = new Bundle();
            bundle.putInt("face_auth_scene", 1);
            ((j2) e1Var).aa((MMActivity) wcPayCashierDialog.H, new v(wcPayCashierDialog), bundle);
            wcPayCashierDialog.f170168d.setVisibility(8);
            return;
        }
        wcPayCashierDialog.getClass();
        m2.j("MicroMsg.WcPayCashierDialog", "go to verify fingerprint", null);
        WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog = wcPayCashierDialog.E;
        if (wcPayCashierFingerprintDialog != null) {
            wcPayCashierFingerprintDialog.dismiss();
        }
        i14.n.b();
        wcPayCashierDialog.Q = false;
        wcPayCashierDialog.E = new WcPayCashierFingerprintDialog(wcPayCashierDialog.getContext());
        String str = wcPayCashierDialog.L.f181666y;
        if (x8.K0(str)) {
            str = wcPayCashierDialog.M.f169641J;
        }
        WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog2 = wcPayCashierDialog.E;
        String str2 = wcPayCashierDialog.L.f181654m;
        wcPayCashierFingerprintDialog2.getClass();
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "set view data: %s", str2);
        q0 q0Var = wcPayCashierFingerprintDialog2.f170195i;
        q0Var.f381455a = str2;
        q0Var.f381456b = str;
        wcPayCashierDialog.E.f170196m = new u(wcPayCashierDialog);
        ((MMActivity) wcPayCashierDialog.H).getLifecycle().a(wcPayCashierDialog.E);
        wcPayCashierDialog.E.show();
        wcPayCashierDialog.f170168d.setVisibility(8);
        r1.s0(9, 1);
    }
}
