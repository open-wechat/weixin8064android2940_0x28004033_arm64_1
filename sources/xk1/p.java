package xk1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424393d;

    public p(d0 d0Var) {
        this.f424393d = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.f424393d;
        d0Var.B1();
        boolean z16 = d0Var.f424367c2;
        boolean z17 = d0Var.f424368d2;
        if (z16 || z17) {
            return;
        }
        tj4.a.a(92);
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.e0 e0Var = d0Var.M1;
        e0Var.f88882l0 = true;
        e0Var.f88884m0 = true;
        d0Var.J1();
        d0Var.J(-124);
        m2.e(d0Var.B1(), "check notifyPage timeout", null);
    }
}
