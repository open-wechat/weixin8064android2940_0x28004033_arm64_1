package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;

/* loaded from: classes7.dex */
public final class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323344d;

    public j0(ContactEditLabel contactEditLabel) {
        this.f323344d = contactEditLabel;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        ContactEditLabel.K6(this.f323344d);
        return true;
    }
}
