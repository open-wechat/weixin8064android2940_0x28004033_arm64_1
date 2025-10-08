package wd2;

import android.app.Activity;

/* loaded from: classes3.dex */
public final class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f390969d;

    public m6(o6 o6Var) {
        this.f390969d = o6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o6 o6Var = this.f390969d;
        if (o6Var.f391003m == null) {
            Activity context = o6Var.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            o6Var.f391003m = new com.tencent.mm.ui.tools.z3(context);
            o6 o6Var2 = this.f390969d;
            com.tencent.mm.ui.tools.z3 z3Var = o6Var2.f391003m;
            if (z3Var != null) {
                z3Var.f197543b = new l6(o6Var2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f390969d.f391003m;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
