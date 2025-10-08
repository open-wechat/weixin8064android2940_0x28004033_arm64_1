package c35;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f19405d;

    public l(n nVar) {
        this.f19405d = nVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        ft4.f stateCenter;
        kotlin.jvm.internal.o.g(it, "it");
        n nVar = this.f19405d;
        nVar.I3(5);
        BaseMvvmActivity baseMvvmActivityC3 = nVar.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return false;
        }
        stateCenter.v(new x25.c());
        return false;
    }
}
