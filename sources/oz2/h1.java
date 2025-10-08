package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;

/* loaded from: classes7.dex */
public class h1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323323d;

    public h1(ContactLabelEditUI contactLabelEditUI) {
        this.f323323d = contactLabelEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f323323d.onBackPressed();
        return true;
    }
}
