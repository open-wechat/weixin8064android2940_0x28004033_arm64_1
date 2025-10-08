package c35;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class a1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f19375d;

    public a1(e1 e1Var) {
        this.f19375d = e1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        ft4.f stateCenter;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.Mvvm.SelectLabelActionBarUIC", "BackBtnListener: ", null);
        BaseMvvmActivity baseMvvmActivityC3 = this.f19375d.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return true;
        }
        stateCenter.v(new x25.b());
        return true;
    }
}
