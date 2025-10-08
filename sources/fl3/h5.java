package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSeparationControllerUI;

/* loaded from: classes.dex */
public final class h5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSeparationControllerUI f231380d;

    public h5(RepairerSeparationControllerUI repairerSeparationControllerUI) {
        this.f231380d = repairerSeparationControllerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231380d.finish();
        return true;
    }
}
