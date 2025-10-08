package x24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchUI;

/* loaded from: classes7.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactSearchUI f419571d;

    public u(ContactSearchUI contactSearchUI) {
        this.f419571d = contactSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ContactSearchUI.f162523g;
        this.f419571d.K6();
        return false;
    }
}
