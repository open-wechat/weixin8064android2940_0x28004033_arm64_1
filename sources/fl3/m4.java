package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;

/* loaded from: classes.dex */
public final class m4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231430d;

    public m4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231430d = repairerPatchDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231430d.finish();
        return true;
    }
}
