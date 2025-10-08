package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;

/* loaded from: classes.dex */
public final class v1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292488d;

    public v1(CleanCacheUI cleanCacheUI) {
        this.f292488d = cleanCacheUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f292488d.finish();
        return false;
    }
}
