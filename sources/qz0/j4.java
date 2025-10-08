package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes4.dex */
public class j4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341054d;

    public j4(MobileFriendUI mobileFriendUI) {
        this.f341054d = mobileFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MobileFriendUI mobileFriendUI = this.f341054d;
        mobileFriendUI.hideVKB();
        mobileFriendUI.finish();
        return true;
    }
}
