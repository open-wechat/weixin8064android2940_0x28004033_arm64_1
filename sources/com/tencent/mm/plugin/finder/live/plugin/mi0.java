package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class mi0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ni0 f107446d;

    public mi0(ni0 ni0Var) {
        this.f107446d = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh0.a aVarQ;
        ni0 ni0Var = this.f107446d;
        si0 si0Var = (si0) ni0Var.W0(si0.class);
        if (si0Var != null) {
            si0Var.s1();
        }
        h90 h90Var = (h90) ni0Var.W0(h90.class);
        xh0.w wVarY1 = h90Var != null ? h90Var.y1() : null;
        yh0.c cVar = wVarY1 instanceof yh0.c ? (yh0.c) wVarY1 : null;
        if (cVar == null || (aVarQ = cVar.Q()) == null) {
            return;
        }
        ((yh0.b) aVarQ).v(true);
    }
}
