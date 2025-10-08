package f1;

/* loaded from: classes12.dex */
public final class h3 implements l3 {

    /* renamed from: a */
    public long f225054a;

    /* renamed from: b */
    public long f225055b;

    /* renamed from: c */
    public final /* synthetic */ j3 f225056c;

    public h3(j3 j3Var, g1.i0 i0Var) {
        this.f225056c = j3Var;
        int i16 = z1.e.f441010e;
        long j16 = z1.e.f441007b;
        this.f225054a = j16;
        this.f225055b = j16;
    }

    @Override // f1.l3
    public void a(long j16) {
    }

    @Override // f1.l3
    public void b(long j16) {
        j3 j3Var = this.f225056c;
        o2.z zVar = j3Var.f225122d.f225031d;
        if (zVar != null && ((q2.c1) zVar).m0() && g1.k0.a(null, j3Var.f225122d.f225029b)) {
            long jF = z1.e.f(this.f225055b, j16);
            this.f225055b = jF;
            if (j3.b(j3Var, this.f225054a, z1.e.f(this.f225054a, jF))) {
                return;
            }
            int i16 = g1.v.f234886a;
            throw null;
        }
    }

    @Override // f1.l3
    public void c(long j16) {
        j3 j3Var = this.f225056c;
        f5 f5Var = j3Var.f225122d;
        o2.z zVar = f5Var.f225031d;
        if (zVar == null) {
            if (g1.k0.a(null, f5Var.f225029b)) {
                int i16 = z1.e.f441010e;
                this.f225055b = z1.e.f441007b;
                return;
            }
            return;
        }
        if (((q2.c1) zVar).m0()) {
            if (j3.b(j3Var, j16, j16)) {
                long j17 = j3Var.f225122d.f225029b;
                throw null;
            }
            int i17 = g1.v.f234886a;
            throw null;
        }
    }

    @Override // f1.l3
    public void d() {
    }

    @Override // f1.l3
    public void onCancel() {
        if (g1.k0.a(null, this.f225056c.f225122d.f225029b)) {
            throw null;
        }
    }

    @Override // f1.l3
    public void onStop() {
        if (g1.k0.a(null, this.f225056c.f225122d.f225029b)) {
            throw null;
        }
    }
}
