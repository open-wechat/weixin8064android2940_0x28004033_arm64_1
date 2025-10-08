package sz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;

/* loaded from: classes13.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactAddUI f359742d;

    public j(FindMContactAddUI findMContactAddUI) {
        this.f359742d = findMContactAddUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        FindMContactAddUI.Q6(this.f359742d);
        return true;
    }
}
