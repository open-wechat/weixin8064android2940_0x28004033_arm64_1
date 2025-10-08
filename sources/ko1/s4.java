package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingTabsUI;

/* loaded from: classes7.dex */
public final class s4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanChattingTabsUI f292445d;

    public s4(CleanChattingTabsUI cleanChattingTabsUI) {
        this.f292445d = cleanChattingTabsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f292445d.finish();
        return false;
    }
}
