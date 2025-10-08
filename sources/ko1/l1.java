package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheSubListUI;

/* loaded from: classes8.dex */
public final class l1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheSubListUI f292203d;

    public l1(CleanCacheSubListUI cleanCacheSubListUI) {
        this.f292203d = cleanCacheSubListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f292203d.finish();
        return true;
    }
}
