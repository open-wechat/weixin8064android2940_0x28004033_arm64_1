package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;

/* loaded from: classes7.dex */
public final class b1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheProgressUI f291842d;

    public b1(CleanCacheProgressUI cleanCacheProgressUI) {
        this.f291842d = cleanCacheProgressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f291842d.finish();
        return true;
    }
}
