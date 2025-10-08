package ef4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import tw4.t4;

/* loaded from: classes6.dex */
public final class e3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f220963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f220964e;

    public e3(WeCoinRechargeView weCoinRechargeView, WeCoinRechargeView weCoinRechargeView2) {
        this.f220963d = weCoinRechargeView;
        this.f220964e = weCoinRechargeView2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "setOnMenuSelectedListener click.", null);
        boolean z16 = false;
        if (menuItem != null && menuItem.getItemId() == 1) {
            z16 = true;
        }
        if (z16) {
            WeCoinRechargeView weCoinRechargeView = this.f220963d;
            df4.n0 n0Var = weCoinRechargeView.f169168e;
            if (n0Var == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            d3 d3Var = new d3(weCoinRechargeView, this.f220964e);
            n0Var.f211036r.postValue(Boolean.TRUE);
            new bf4.f().j().s(new df4.k0(n0Var, d3Var));
        }
    }
}
