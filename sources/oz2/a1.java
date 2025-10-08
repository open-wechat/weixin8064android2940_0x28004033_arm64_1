package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelCreateUI;

/* loaded from: classes.dex */
public final class a1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelCreateUI f323265d;

    public a1(ContactLabelCreateUI contactLabelCreateUI) {
        this.f323265d = contactLabelCreateUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ContactLabelCreateUI contactLabelCreateUI = this.f323265d;
        contactLabelCreateUI.setResult(0);
        super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
        return true;
    }
}
