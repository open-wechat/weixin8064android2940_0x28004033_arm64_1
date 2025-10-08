package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBDemoUI;

/* loaded from: classes.dex */
public final class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerDBDemoUI f231401d;

    public k0(RepairerDBDemoUI repairerDBDemoUI) {
        this.f231401d = repairerDBDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231401d.finish();
        return true;
    }
}
