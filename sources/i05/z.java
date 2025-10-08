package i05;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.privacy.FinderBlockListUI;

/* loaded from: classes7.dex */
public class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListUI f266071d;

    public z(FinderBlockListUI finderBlockListUI) {
        this.f266071d = finderBlockListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f266071d.finish();
        return false;
    }
}
