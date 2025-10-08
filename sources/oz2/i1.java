package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;

/* loaded from: classes7.dex */
public class i1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323330d;

    public i1(ContactLabelEditUI contactLabelEditUI) {
        this.f323330d = contactLabelEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ContactLabelEditUI.M6(this.f323330d);
        return true;
    }
}
