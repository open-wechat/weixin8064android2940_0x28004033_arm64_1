package ix2;

import android.view.MenuItem;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274943d;

    public j0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274943d = groupSolitatireEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GroupSolitatireEditUI.V;
        this.f274943d.T6();
        return true;
    }
}
