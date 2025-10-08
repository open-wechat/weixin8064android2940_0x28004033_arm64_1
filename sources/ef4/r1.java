package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;

/* loaded from: classes6.dex */
public final class r1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221075d;

    public r1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221075d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = WeCoinIncomeDetailView.F;
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221075d;
        weCoinIncomeDetailView.Q6((Long) obj);
        WeCoinIncomeDetailView.L6(weCoinIncomeDetailView);
    }
}
