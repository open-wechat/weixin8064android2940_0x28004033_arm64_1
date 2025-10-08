package sz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.InviteFriendUI;

/* loaded from: classes7.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InviteFriendUI f359745d;

    public k0(InviteFriendUI inviteFriendUI) {
        this.f359745d = inviteFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f359745d.finish();
        return true;
    }
}
