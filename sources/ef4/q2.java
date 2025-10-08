package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import com.tencent.mm.ui.xa;

/* loaded from: classes6.dex */
public final class q2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221067d;

    public q2(WeCoinRechargeView weCoinRechargeView) {
        this.f221067d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221067d;
        weCoinRechargeView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "updateRightOptionMenu: [url] " + str, null);
        weCoinRechargeView.removeAllOptionMenu();
        if (str != null) {
            String string = weCoinRechargeView.getString(R.string.l90);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            weCoinRechargeView.addTextOptionMenu(0, string, new k3(weCoinRechargeView, new l3(weCoinRechargeView, str)), null, xa.TRANSPARENT_BG_BLACK_TEXT);
        }
    }
}
