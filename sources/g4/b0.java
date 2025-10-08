package g4;

import android.view.MenuItem;
import com.tencent.mm.plugin.fav.ui.FavSearchUI;
import com.tencent.mm.plugin.fav.ui.y4;

/* loaded from: classes13.dex */
public class b0 implements MenuItem.OnActionExpandListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f235873d;

    public b0(d0 d0Var) {
        this.f235873d = d0Var;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        y4 y4Var = (y4) this.f235873d;
        y4Var.getClass();
        int i16 = FavSearchUI.P;
        FavSearchUI favSearchUI = y4Var.f95938a;
        if (favSearchUI.R6()) {
            return false;
        }
        favSearchUI.finish();
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        this.f235873d.getClass();
        return true;
    }
}
