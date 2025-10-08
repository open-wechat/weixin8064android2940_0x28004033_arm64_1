package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSetTextStatusDemoUI;

/* loaded from: classes.dex */
public final class l5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSetTextStatusDemoUI f231417d;

    public l5(RepairerSetTextStatusDemoUI repairerSetTextStatusDemoUI) {
        this.f231417d = repairerSetTextStatusDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231417d.finish();
        return true;
    }
}
