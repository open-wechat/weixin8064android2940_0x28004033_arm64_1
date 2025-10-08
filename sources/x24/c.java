package x24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsByOtherWayUI;

/* loaded from: classes7.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddMoreFriendsByOtherWayUI f419532d;

    public c(AddMoreFriendsByOtherWayUI addMoreFriendsByOtherWayUI) {
        this.f419532d = addMoreFriendsByOtherWayUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f419532d.finish();
        return true;
    }
}
