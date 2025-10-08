package ef4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinBalanceDetailView;

/* loaded from: classes7.dex */
public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeCoinBalanceDetailView f221096d;

    public t(WeCoinBalanceDetailView weCoinBalanceDetailView) {
        this.f221096d = weCoinBalanceDetailView;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = WeCoinBalanceDetailView.f169123p;
        WeCoinBalanceDetailView weCoinBalanceDetailView = this.f221096d;
        weCoinBalanceDetailView.K6(23);
        weCoinBalanceDetailView.finish();
        return false;
    }
}
