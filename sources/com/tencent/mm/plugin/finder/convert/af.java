package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class af implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f97371d;

    /* renamed from: e */
    public final /* synthetic */ pf f97372e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97373f;

    public af(boolean z16, pf pfVar, c75.s0 s0Var) {
        this.f97371d = z16;
        this.f97372e = pfVar;
        this.f97373f = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f97371d;
        c75.s0 s0Var = this.f97373f;
        pf pfVar = this.f97372e;
        if (z16) {
            pfVar.r(s0Var, false, true);
        } else {
            pfVar.r(s0Var, true, true);
        }
    }
}
