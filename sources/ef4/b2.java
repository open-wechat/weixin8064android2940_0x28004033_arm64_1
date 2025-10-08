package ef4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;

/* loaded from: classes6.dex */
public final class b2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f220901d;

    public b2(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f220901d = weCoinIncomeDetailView;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f220901d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        sVar.D3(10);
        weCoinIncomeDetailView.finish();
        return true;
    }
}
