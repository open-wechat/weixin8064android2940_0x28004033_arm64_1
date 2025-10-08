package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSvgDemoUI;

/* loaded from: classes.dex */
public final class i6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSvgDemoUI f231392d;

    public i6(RepairerSvgDemoUI repairerSvgDemoUI) {
        this.f231392d = repairerSvgDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231392d.finish();
        return true;
    }
}
