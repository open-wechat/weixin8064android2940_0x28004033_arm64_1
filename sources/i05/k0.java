package i05;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;

/* loaded from: classes7.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPrivacyContactsFromRangeUI f266033d;

    public k0(SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI) {
        this.f266033d = selectPrivacyContactsFromRangeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI = this.f266033d;
        selectPrivacyContactsFromRangeUI.hideVKB();
        selectPrivacyContactsFromRangeUI.finish();
        return false;
    }
}
