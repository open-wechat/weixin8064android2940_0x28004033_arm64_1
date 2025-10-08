package b23;

import android.view.MenuItem;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;

/* loaded from: classes10.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11314d;

    public q(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11314d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f11314d.finish();
        return true;
    }
}
