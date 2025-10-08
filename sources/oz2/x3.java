package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class x3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323475d;

    public x3(ContactLabelUI contactLabelUI) {
        this.f323475d = contactLabelUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Throwable {
        ContactLabelUI contactLabelUI = this.f323475d;
        if (contactLabelUI.f134812h) {
            Iterator it = contactLabelUI.A.iterator();
            boolean z16 = false;
            while (it.hasNext()) {
                if (!contactLabelUI.D.contains((String) it.next())) {
                    z16 = true;
                }
            }
            if (!x8.K0(contactLabelUI.f134815n.getEdittextText())) {
                z16 = true;
            }
            if (z16) {
                ContactLabelUI.O6(contactLabelUI);
            } else {
                contactLabelUI.finish();
            }
        } else {
            ContactLabelUI.O6(contactLabelUI);
        }
        return false;
    }
}
