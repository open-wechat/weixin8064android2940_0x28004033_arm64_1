package vf4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.k4;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.a2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class p implements k4 {

    /* renamed from: a */
    public final /* synthetic */ r f381452a;

    public p(r rVar) {
        this.f381452a = rVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.k4
    public void a(FavorPayInfo favorPayInfo) throws Throwable {
        m2.j("MicroMsg.WcPayCashierDialog", "on select favor: %s", favorPayInfo.f169635d);
        r rVar = this.f381452a;
        WcPayCashierDialog wcPayCashierDialog = rVar.f381460e;
        wcPayCashierDialog.G = null;
        PayInfo payInfo = wcPayCashierDialog.L;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 15, favorPayInfo.f169635d);
        List listH = com.tencent.mm.plugin.wallet_core.ui.g0.h(favorPayInfo.f169636e, favorPayInfo.f169637f);
        WcPayCashierDialog wcPayCashierDialog2 = rVar.f381460e;
        wcPayCashierDialog2.N.f169639h = "";
        if (com.tencent.mm.plugin.wallet_core.ui.g0.j(favorPayInfo, wcPayCashierDialog2.P)) {
            if (((ArrayList) listH).size() == 0) {
                favorPayInfo.f169639h = rVar.f381460e.getContext().getString(R.string.klp);
            } else {
                favorPayInfo.f169639h = rVar.f381460e.getContext().getString(R.string.klq);
            }
            rVar.f381460e.j(true, -100, false, favorPayInfo);
        } else {
            WcPayCashierDialog wcPayCashierDialog3 = rVar.f381460e;
            wcPayCashierDialog3.N = favorPayInfo;
            wcPayCashierDialog3.show();
        }
        rVar.f381460e.s();
        rVar.f381460e.w();
        WcPayCashierDialog wcPayCashierDialog4 = rVar.f381460e;
        wcPayCashierDialog4.h(wcPayCashierDialog4.C.f170161f);
    }
}
