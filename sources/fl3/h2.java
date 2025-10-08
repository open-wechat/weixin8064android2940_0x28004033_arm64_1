package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;

/* loaded from: classes.dex */
public final class h2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231376d;

    public h2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI) {
        this.f231376d = repairerImageLoaderDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231376d.finish();
        return true;
    }
}
