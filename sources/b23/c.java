package b23;

import android.view.MenuItem;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyFreePwdSetting;

/* loaded from: classes10.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyFreePwdSetting f11293d;

    public c(SnsLuckyMoneyFreePwdSetting snsLuckyMoneyFreePwdSetting) {
        this.f11293d = snsLuckyMoneyFreePwdSetting;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f11293d.finish();
        return false;
    }
}
