package sz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.RecoverFriendUI;

/* loaded from: classes7.dex */
public class w0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecoverFriendUI f359781d;

    public w0(RecoverFriendUI recoverFriendUI) {
        this.f359781d = recoverFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f359781d.finish();
        return true;
    }
}
