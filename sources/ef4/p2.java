package ef4;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes4.dex */
public final class p2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221062d;

    public p2(WeCoinRechargeView weCoinRechargeView) {
        this.f221062d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Long l16 = (Long) obj;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221062d;
        weCoinRechargeView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "updateTotalBalance: [blance] " + l16, null);
        TextView textView = weCoinRechargeView.f169170g;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mNoBalanceTipsTv");
            throw null;
        }
        textView.setVisibility(0);
        LinearLayout linearLayout = weCoinRechargeView.f169169f;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("mTotalBalanceLl");
            throw null;
        }
        linearLayout.setVisibility(8);
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        if (jLongValue > 0) {
            TextView textView2 = weCoinRechargeView.f169178r;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mWeCoinBalanceView");
                throw null;
            }
            textView2.setText("" + jLongValue);
            TextView textView3 = weCoinRechargeView.f169170g;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("mNoBalanceTipsTv");
                throw null;
            }
            textView3.setVisibility(8);
            LinearLayout linearLayout2 = weCoinRechargeView.f169169f;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("mTotalBalanceLl");
                throw null;
            }
        }
    }
}
