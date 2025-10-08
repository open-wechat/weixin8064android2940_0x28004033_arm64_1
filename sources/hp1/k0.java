package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.CollectHKMainUI;

/* loaded from: classes6.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectHKMainUI f263983d;

    public k0(CollectHKMainUI collectHKMainUI) {
        this.f263983d = collectHKMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f263983d.getContext(), "https://hkwallet.moneydata.hk/hybrid/www/weixin/f2f/zh_hk/faq.shtml", true);
        return false;
    }
}
