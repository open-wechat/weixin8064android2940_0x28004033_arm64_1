package ef4;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes4.dex */
public final class r2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221076d;

    public r2(WeCoinRechargeView weCoinRechargeView) {
        this.f221076d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221076d;
        weCoinRechargeView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "updateFaqView: [url] " + str, null);
        if (str != null) {
            LinearLayout linearLayout = weCoinRechargeView.f169172i;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new h3(weCoinRechargeView, str));
            } else {
                kotlin.jvm.internal.o.o("mFaqLinearLayout");
                throw null;
            }
        }
    }
}
