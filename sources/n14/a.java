package n14;

import android.view.MenuItem;
import com.tencent.mm.plugin.sport.ui.SportBlackListUI;

/* loaded from: classes7.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SportBlackListUI f308217d;

    public a(SportBlackListUI sportBlackListUI) {
        this.f308217d = sportBlackListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f308217d.finish();
        return false;
    }
}
