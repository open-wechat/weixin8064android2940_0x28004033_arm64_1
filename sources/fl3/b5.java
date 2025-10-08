package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPullDownWidgetDemoUI;

/* loaded from: classes.dex */
public final class b5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPullDownWidgetDemoUI f231326d;

    public b5(RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI) {
        this.f231326d = repairerPullDownWidgetDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231326d.finish();
        return true;
    }
}
