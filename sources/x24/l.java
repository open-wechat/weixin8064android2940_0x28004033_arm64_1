package x24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI;

/* loaded from: classes.dex */
public class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddMoreFriendsUI f419554d;

    public l(AddMoreFriendsUI addMoreFriendsUI) {
        this.f419554d = addMoreFriendsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f419554d.finish();
        return true;
    }
}
