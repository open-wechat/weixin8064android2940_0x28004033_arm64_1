package x24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI;

/* loaded from: classes10.dex */
public class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InviteFriendsBy3rdUI f419577d;

    public y(InviteFriendsBy3rdUI inviteFriendsBy3rdUI) {
        this.f419577d = inviteFriendsBy3rdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f419577d.finish();
        return true;
    }
}
