package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerAccessibilityDemoUI;

/* loaded from: classes.dex */
public final class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerAccessibilityDemoUI f231512d;

    public x(RepairerAccessibilityDemoUI repairerAccessibilityDemoUI) {
        this.f231512d = repairerAccessibilityDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231512d.finish();
        return true;
    }
}
