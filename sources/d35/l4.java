package d35;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class l4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f207924d;

    public l4(o4 o4Var) {
        this.f207924d = o4Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        ft4.f stateCenter;
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f207924d.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return false;
        }
        stateCenter.v(new x25.c());
        return false;
    }
}
