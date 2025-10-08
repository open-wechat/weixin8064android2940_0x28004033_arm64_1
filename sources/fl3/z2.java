package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;

/* loaded from: classes.dex */
public final class z2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231538d;

    public z2(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        this.f231538d = repairerMvvmDBDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231538d.finish();
        return true;
    }
}
