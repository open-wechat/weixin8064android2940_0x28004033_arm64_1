package ef4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.ui.xa;

/* loaded from: classes6.dex */
public final class q1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221066d;

    public q1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221066d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        int i16 = WeCoinIncomeDetailView.F;
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221066d;
        weCoinIncomeDetailView.removeAllOptionMenu();
        if (str != null) {
            String string = weCoinIncomeDetailView.getString(R.string.l9v);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            weCoinIncomeDetailView.addTextOptionMenu(0, string, new j2(weCoinIncomeDetailView, str), null, xa.TRANSPARENT_BG_BLACK_TEXT);
        }
    }
}
