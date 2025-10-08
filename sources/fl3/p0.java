package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBSelectDemoUI;

/* loaded from: classes.dex */
public final class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerDBSelectDemoUI f231452d;

    public p0(RepairerDBSelectDemoUI repairerDBSelectDemoUI) {
        this.f231452d = repairerDBSelectDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231452d.finish();
        return true;
    }
}
