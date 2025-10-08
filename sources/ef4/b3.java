package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import tw4.o4;

/* loaded from: classes4.dex */
public final class b3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f220902d;

    public b3(WeCoinRechargeView weCoinRechargeView) {
        this.f220902d = weCoinRechargeView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.f(2, this.f220902d.getString(R.string.f49416l93));
    }
}
