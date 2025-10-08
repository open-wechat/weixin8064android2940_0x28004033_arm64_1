package vf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.m4;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.ui.sb;
import com.tencent.mm.wallet_core.model.a2;

/* loaded from: classes10.dex */
public class r extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381460e;

    public r(WcPayCashierDialog wcPayCashierDialog) {
        this.f381460e = wcPayCashierDialog;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        WcPayCashierDialog wcPayCashierDialog = this.f381460e;
        PayInfo payInfo = wcPayCashierDialog.L;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 12, "");
        wcPayCashierDialog.hide();
        m4 m4Var = wcPayCashierDialog.G;
        if (m4Var == null) {
            wcPayCashierDialog.G = m4.d(wcPayCashierDialog.getContext(), wcPayCashierDialog.M, wcPayCashierDialog.N.f169635d, new p(this), new q(this));
        } else {
            m4Var.dismiss();
            wcPayCashierDialog.G = null;
        }
    }
}
