package w24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.openapi.AppProfileUI;

/* loaded from: classes9.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppProfileUI f388652d;

    public j(AppProfileUI appProfileUI) {
        this.f388652d = appProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f388652d.finish();
        return true;
    }
}
