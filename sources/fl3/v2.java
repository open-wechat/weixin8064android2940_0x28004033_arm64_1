package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMMXWebDebugUI;

/* loaded from: classes.dex */
public final class v2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMMXWebDebugUI f231499d;

    public v2(RepairerMMXWebDebugUI repairerMMXWebDebugUI) {
        this.f231499d = repairerMMXWebDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231499d.finish();
        return true;
    }
}
