package u24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.autoadd.AutoAddFriendUI;

/* loaded from: classes9.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AutoAddFriendUI f369194d;

    public c(AutoAddFriendUI autoAddFriendUI) {
        this.f369194d = autoAddFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f369194d.finish();
        return true;
    }
}
