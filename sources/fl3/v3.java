package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmMainDBDemoUI;

/* loaded from: classes.dex */
public final class v3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmMainDBDemoUI f231500d;

    public v3(RepairerMvvmMainDBDemoUI repairerMvvmMainDBDemoUI) {
        this.f231500d = repairerMvvmMainDBDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231500d.finish();
        return true;
    }
}
