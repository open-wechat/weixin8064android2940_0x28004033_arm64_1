package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;

/* loaded from: classes6.dex */
public class l3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323362d;

    public l3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323362d = contactLabelSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ContactLabelSelectUI contactLabelSelectUI = this.f323362d;
        contactLabelSelectUI.getClass();
        contactLabelSelectUI.finish();
        return false;
    }
}
