package p13;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI;

/* loaded from: classes10.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyDetailUI f323684d;

    public f(WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI) {
        this.f323684d = wxaLuckyMoneyDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI = this.f323684d;
        Intent intent = wxaLuckyMoneyDetailUI.f136350n;
        if (intent != null) {
            wxaLuckyMoneyDetailUI.setResult(0, intent);
        } else {
            wxaLuckyMoneyDetailUI.setResult(-1, null);
        }
        wxaLuckyMoneyDetailUI.finish();
        return true;
    }
}
