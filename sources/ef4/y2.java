package ef4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class y2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221126d;

    public y2(WeCoinRechargeView weCoinRechargeView) {
        this.f221126d = weCoinRechargeView;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeCoinRechargeView weCoinRechargeView = this.f221126d;
        df4.n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(8);
        weCoinRechargeView.finish();
        return false;
    }
}
