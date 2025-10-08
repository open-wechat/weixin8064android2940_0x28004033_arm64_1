package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import tw4.o4;

/* loaded from: classes4.dex */
public final class a3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f220896d;

    public a3(WeCoinRechargeView weCoinRechargeView) {
        this.f220896d = weCoinRechargeView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        WeCoinRechargeView weCoinRechargeView = this.f220896d;
        g4Var.d(1, weCoinRechargeView.getResources().getColor(R.color.a2y), weCoinRechargeView.getString(R.string.f49417l94));
    }
}
