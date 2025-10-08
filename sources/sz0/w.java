package sz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;

/* loaded from: classes13.dex */
public class w implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359780d;

    public w(FindMContactInviteUI findMContactInviteUI) {
        this.f359780d = findMContactInviteUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        FindMContactInviteUI.Q6(this.f359780d);
        return true;
    }
}
