package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f220953d;

    /* renamed from: e */
    public final /* synthetic */ WeCoinRechargeView f220954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(WeCoinRechargeView weCoinRechargeView, WeCoinRechargeView weCoinRechargeView2) {
        super(1);
        this.f220953d = weCoinRechargeView;
        this.f220954e = weCoinRechargeView2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        WeCoinRechargeView weCoinRechargeView = this.f220953d;
        if (zBooleanValue) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(weCoinRechargeView);
            r1Var.g(weCoinRechargeView.getString(R.string.l9d));
            r1Var.a(false);
            r1Var.m(R.string.l9e);
            r1Var.o();
        } else {
            i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
            c3 c3Var = new c3(weCoinRechargeView);
            ((h90.z0) u0Var).getClass();
            yp3.k0.b(this.f220954e, 8L, false, c3Var);
        }
        return oh5.f0.f319900a;
    }
}
