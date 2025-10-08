package q13;

import android.view.MenuItem;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes6.dex */
public class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332288d;

    public s(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI) {
        this.f332288d = wxaLuckyMoneyPrepareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        r1.Y(this.f332288d.getContext(), WxaLuckyMoneyPrepareUI.A, false);
        return true;
    }
}
