package ef4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class u2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221104d;

    public u2(WeCoinRechargeView weCoinRechargeView) {
        this.f221104d = weCoinRechargeView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((df4.j0) obj).f210994b;
        WeCoinRechargeView weCoinRechargeView = this.f221104d;
        if (z16) {
            df4.n0 n0Var = weCoinRechargeView.f169168e;
            if (n0Var == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            if (n0Var.f211035q) {
                return;
            }
            WeCoinRechargeView.K6(weCoinRechargeView);
            return;
        }
        df4.n0 n0Var2 = weCoinRechargeView.f169168e;
        if (n0Var2 == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        if (n0Var2.f211035q) {
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WECOIN_PAGE_HAS_SHOW_TUTORIAL_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        Object objM = r2VarD.m(y2Var, bool);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objM).booleanValue()) {
            return;
        }
        WeCoinRechargeView.L6(weCoinRechargeView);
        if (bool != null) {
            TextView textView = weCoinRechargeView.f169180t;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mSwitchDeviceTipsView");
                throw null;
            }
            textView.setText(weCoinRechargeView.getString(R.string.l_2));
        }
        if (weCoinRechargeView.f169168e != null) {
            rg0.j1.u().d().x(y2Var, Boolean.TRUE);
        } else {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
    }
}
