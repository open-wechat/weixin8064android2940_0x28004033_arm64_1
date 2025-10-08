package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;

/* loaded from: classes4.dex */
public final class a1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f291825d;

    public a1(CleanCacheNewUI cleanCacheNewUI) {
        this.f291825d = cleanCacheNewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f291825d.finish();
        return false;
    }
}
