package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;

/* loaded from: classes.dex */
public final class q3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231462d;

    public q3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        this.f231462d = repairerMvvmListDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231462d.finish();
        return true;
    }
}
