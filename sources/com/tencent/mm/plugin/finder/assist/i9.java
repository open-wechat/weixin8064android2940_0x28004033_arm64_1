package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes.dex */
public final class i9 extends qp2.f {

    /* renamed from: f, reason: collision with root package name */
    public static final f9 f96777f = new f9(null);

    /* renamed from: e, reason: collision with root package name */
    public int f96778e;

    @Override // qp2.f
    public synchronized void a() {
        this.f96778e++;
        com.tencent.mm.sdk.platformtools.m2.j("MultiDelayLoadingComponent", "begin() loadingCount:" + this.f96778e, null);
        if (this.f96778e > 1) {
            return;
        }
        de5.c cVar = this.f338741a;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        g9 g9Var = new g9(this);
        long j16 = this.f338743c;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f338741a = t0Var.z(g9Var, j16, false);
    }

    @Override // qp2.f
    public synchronized void b() {
        this.f96778e--;
        com.tencent.mm.sdk.platformtools.m2.j("MultiDelayLoadingComponent", "end() loadingCount:" + this.f96778e, null);
        if (this.f96778e > 0) {
            return;
        }
        de5.c cVar = this.f338741a;
        if (cVar != null) {
            cVar.cancel(false);
        }
        ah0.v.V(new h9(this));
    }
}
