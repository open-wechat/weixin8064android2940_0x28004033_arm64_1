package ef4;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import java.math.RoundingMode;

/* loaded from: classes6.dex */
public final class o2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221045d;

    public o2(WeCoinRechargeView weCoinRechargeView) {
        this.f221045d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        df4.j jVar = (df4.j) obj;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221045d;
        weCoinRechargeView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "updateIncomeBalance: [blance] " + jVar, null);
        LinearLayout linearLayout = (LinearLayout) weCoinRechargeView.findViewById(R.id.pka);
        linearLayout.setVisibility(8);
        if (jVar == null || !jVar.f210991a) {
            return;
        }
        df4.n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(6);
        linearLayout.setOnClickListener(new i3(weCoinRechargeView));
        String strO = com.tencent.mm.wallet_core.ui.r1.o(com.tencent.mm.wallet_core.ui.r1.i("" + jVar.f210992b, "100", 2, RoundingMode.HALF_UP).doubleValue());
        WcPayMoneyLoadingView wcPayMoneyLoadingView = weCoinRechargeView.f169177q;
        if (wcPayMoneyLoadingView == null) {
            kotlin.jvm.internal.o.o("mBalanceView");
            throw null;
        }
        wcPayMoneyLoadingView.e(strO, false);
        linearLayout.setVisibility(0);
    }
}
