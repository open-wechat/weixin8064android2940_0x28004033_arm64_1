package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;

/* loaded from: classes.dex */
public final class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231474d;

    public s0(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231474d = repairerDemoSelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231474d.finish();
        return true;
    }
}
