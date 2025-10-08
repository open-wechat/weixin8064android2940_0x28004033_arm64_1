package t8;

import java.io.IOException;

/* loaded from: classes15.dex */
public final class t implements l0 {

    /* renamed from: a */
    public final int f362224a;

    /* renamed from: b */
    public final /* synthetic */ u f362225b;

    public t(u uVar, int i16) {
        this.f362225b = uVar;
        this.f362224a = i16;
    }

    @Override // t8.l0
    public int a(c8.s sVar, e8.g gVar, boolean z16) {
        u uVar = this.f362225b;
        if (uVar.C || uVar.t()) {
            return -3;
        }
        return uVar.f362244x[this.f362224a].k(sVar, gVar, z16, uVar.N, uVar.K);
    }

    @Override // t8.l0
    public void b() throws IOException {
        this.f362225b.f362236p.b();
    }

    @Override // t8.l0
    public void c(long j16) {
        long j17;
        u uVar = this.f362225b;
        k0 k0Var = uVar.f362244x[this.f362224a];
        if (uVar.N) {
            h0 h0Var = k0Var.f362176c;
            synchronized (h0Var) {
                j17 = h0Var.f362158n;
            }
            if (j16 > j17) {
                h0 h0Var2 = k0Var.f362176c;
                synchronized (h0Var2) {
                    if (h0Var2.f()) {
                        h0Var2.f362156l = h0Var2.f362153i;
                        return;
                    }
                    return;
                }
            }
        }
        k0Var.e(j16, true, true);
    }

    @Override // t8.l0
    public boolean isReady() {
        u uVar = this.f362225b;
        return uVar.N || (!uVar.t() && uVar.f362244x[this.f362224a].f362176c.f());
    }
}
