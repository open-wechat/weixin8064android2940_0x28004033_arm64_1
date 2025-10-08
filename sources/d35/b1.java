package d35;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f207817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f207818e;

    public b1(d1 d1Var, boolean z16) {
        this.f207817d = d1Var;
        this.f207818e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ft4.f stateCenter;
        d1 d1Var = this.f207817d;
        BaseMvvmActivity baseMvvmActivityC3 = d1Var.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.y0(this.f207818e ? d1Var.I3().o().getHeight() : 0));
    }
}
