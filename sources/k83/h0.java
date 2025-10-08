package k83;

import android.view.View;

/* loaded from: classes12.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287418d;

    public h0(a1 a1Var) {
        this.f287418d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "controlBottomLayout height update", null);
        a1 a1Var = this.f287418d;
        a1.a(a1Var, (int) a1Var.c().getY());
        int iIntValue = ((Number) ((oh5.n) a1Var.f287280v).getValue()).intValue();
        View viewC = a1Var.c();
        kotlin.jvm.internal.o.f(viewC, "access$getControlBottomLayout(...)");
        a1Var.f287275q.invoke(Integer.valueOf(iIntValue - ah0.v.r(viewC)[1]));
    }
}
