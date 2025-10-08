package i05;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.privacy.SnsTagDetailUI;

/* loaded from: classes7.dex */
public class r0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsTagDetailUI f266053d;

    public r0(SnsTagDetailUI snsTagDetailUI) {
        this.f266053d = snsTagDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f266053d.finish();
        return false;
    }
}
