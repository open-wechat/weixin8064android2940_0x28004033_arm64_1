package te2;

import com.tencent.mm.ui.tools.z3;

/* loaded from: classes6.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f364138d;

    public z0(a1 a1Var) {
        this.f364138d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f364138d;
        if (a1Var.f363855g == null) {
            a1Var.f363855g = new z3(a1Var.getActivity());
            a1 a1Var2 = this.f364138d;
            z3 z3Var = a1Var2.f363855g;
            if (z3Var != null) {
                z3Var.f197543b = new y0(a1Var2);
            }
        }
        z3 z3Var2 = this.f364138d.f363855g;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
