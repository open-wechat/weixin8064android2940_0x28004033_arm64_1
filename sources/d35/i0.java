package d35;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ j0 f207879d;

    public i0(j0 j0Var) {
        this.f207879d = j0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        ft4.f stateCenter;
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f207879d.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return false;
        }
        stateCenter.v(new x25.c());
        return false;
    }
}
