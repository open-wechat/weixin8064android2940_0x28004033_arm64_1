package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;

/* loaded from: classes7.dex */
public final class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323329d;

    public i0(ContactEditLabel contactEditLabel) {
        this.f323329d = contactEditLabel;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        ContactEditLabel contactEditLabel = this.f323329d;
        contactEditLabel.hideVKB();
        contactEditLabel.onBackPressed();
        return false;
    }
}
