package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;

/* loaded from: classes4.dex */
public class p3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleFriendUI f341104d;

    public p3(GoogleFriendUI googleFriendUI) {
        this.f341104d = googleFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f341104d.finish();
        return true;
    }
}
