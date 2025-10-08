package x24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchUI;

/* loaded from: classes7.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactSearchUI f419572d;

    public v(ContactSearchUI contactSearchUI) {
        this.f419572d = contactSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ContactSearchUI contactSearchUI = this.f419572d;
        contactSearchUI.hideVKB();
        contactSearchUI.finish();
        return true;
    }
}
