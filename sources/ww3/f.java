package ww3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyMoneyDetailUI;

/* loaded from: classes.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyDetailUI f417791d;

    public f(SnsLuckyMoneyDetailUI snsLuckyMoneyDetailUI) {
        this.f417791d = snsLuckyMoneyDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f417791d.finish();
        return true;
    }
}
