package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes4.dex */
public final class m2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221035d;

    public m2(WeCoinRechargeView weCoinRechargeView) {
        this.f221035d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221035d;
        weCoinRechargeView.getClass();
        if (bool == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(weCoinRechargeView.getContext(), weCoinRechargeView.getContext().getString(R.string.ggc), false, 3, null);
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = weCoinRechargeView.f169183w;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        weCoinRechargeView.f169183w = r3VarG;
    }
}
