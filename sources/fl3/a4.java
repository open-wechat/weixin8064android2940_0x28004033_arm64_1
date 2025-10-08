package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI;

/* loaded from: classes.dex */
public final class a4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewLifeDebugUI f231317d;

    public a4(RepairerNewLifeDebugUI repairerNewLifeDebugUI) {
        this.f231317d = repairerNewLifeDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231317d.finish();
        return false;
    }
}
