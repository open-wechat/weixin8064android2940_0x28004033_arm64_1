package s72;

import android.app.Activity;

/* loaded from: classes3.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f353007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f353008e;

    public i1(j1 j1Var, Activity activity) {
        this.f353007d = j1Var;
        this.f353008e = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f353007d;
        if (j1Var.f353034i == null) {
            j1Var.f353034i = new com.tencent.mm.ui.tools.z3(this.f353008e);
            j1 j1Var2 = this.f353007d;
            com.tencent.mm.ui.tools.z3 z3Var = j1Var2.f353034i;
            if (z3Var != null) {
                z3Var.f197543b = new h1(j1Var2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f353007d.f353034i;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
