package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;

/* loaded from: classes.dex */
public final class x5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanOtherAccountUI f292547d;

    public x5(CleanOtherAccountUI cleanOtherAccountUI) {
        this.f292547d = cleanOtherAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f292547d.finish();
        return false;
    }
}
