package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerAnimationDemoUI;

/* loaded from: classes.dex */
public final class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerAnimationDemoUI f231328d;

    public c0(RepairerAnimationDemoUI repairerAnimationDemoUI) {
        this.f231328d = repairerAnimationDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231328d.finish();
        return true;
    }
}
