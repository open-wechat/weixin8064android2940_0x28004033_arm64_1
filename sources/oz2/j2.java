package oz2;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;

/* loaded from: classes10.dex */
public class j2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323345d;

    public j2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323345d = contactLabelManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        ContactLabelManagerUI contactLabelManagerUI = this.f323345d;
        if (contactLabelManagerUI.f134778w) {
            contactLabelManagerUI.T6();
            return true;
        }
        contactLabelManagerUI.finish();
        return false;
    }
}
