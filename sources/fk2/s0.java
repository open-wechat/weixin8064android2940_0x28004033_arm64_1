package fk2;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class s0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f230600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f230601b;

    public s0(int i16, boolean z16) {
        this.f230600a = i16;
        this.f230601b = z16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        int i16 = this.f230600a;
        boolean z17 = this.f230601b;
        if (z16) {
            t0 t0Var = t0.f230628a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onLoadingExposed] tabType:" + i16 + " isTop:" + z17, null);
            r0 r0VarC = t0Var.c(i16);
            r0VarC.f230580d = true;
            r0VarC.f230581e = z17;
            t0Var.h(i16, 9, false);
            t0Var.g(context, i16, new oh5.l(9, 0), false);
            return;
        }
        t0 t0Var2 = t0.f230628a;
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onLoadingDisposed] tabType:" + i16 + " isTop:" + z17, null);
        r0 r0VarC2 = t0Var2.c(i16);
        r0VarC2.f230580d = false;
        r0VarC2.f230581e = z17;
        t0Var2.h(i16, 10, false);
        long jG = t0Var2.g(context2, i16, new oh5.l(10, 9), false);
        l1 l1Var = (l1) p1.f230549g.get(Integer.valueOf(i16));
        if (l1Var != null) {
            l1Var.f230438l0 = jG;
        }
    }
}
