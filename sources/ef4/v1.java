package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;

/* loaded from: classes6.dex */
public final class v1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinIncomeDetailView f221108d;

    public v1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221108d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = WeCoinIncomeDetailView.F;
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221108d;
        weCoinIncomeDetailView.getClass();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        weCoinIncomeDetailView.M6();
    }
}
