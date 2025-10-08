package x24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchResultUI;

/* loaded from: classes7.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactSearchResultUI f419556d;

    public n(ContactSearchResultUI contactSearchResultUI) {
        this.f419556d = contactSearchResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f419556d.finish();
        return true;
    }
}
