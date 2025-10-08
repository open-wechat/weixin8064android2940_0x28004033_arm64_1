package i05;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.privacy.SportBlackListUI;

/* loaded from: classes7.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SportBlackListUI f266060d;

    public u0(SportBlackListUI sportBlackListUI) {
        this.f266060d = sportBlackListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f266060d.finish();
        return false;
    }
}
