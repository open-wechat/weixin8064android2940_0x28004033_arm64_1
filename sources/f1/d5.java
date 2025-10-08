package f1;

/* loaded from: classes12.dex */
public final class d5 {

    /* renamed from: a, reason: collision with root package name */
    public final w2.k1 f225005a;

    /* renamed from: b, reason: collision with root package name */
    public o2.z f225006b;

    /* renamed from: c, reason: collision with root package name */
    public o2.z f225007c;

    public d5(w2.k1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f225005a = value;
    }

    public final long a(long j16) {
        z1.g gVarA;
        o2.z zVar = this.f225006b;
        z1.g gVar = z1.g.f441012e;
        if (zVar != null) {
            if (((q2.c1) zVar).m0()) {
                o2.z zVar2 = this.f225007c;
                gVarA = null;
                if (zVar2 != null) {
                    gVarA = o2.y.a(zVar2, zVar, false, 2, null);
                }
            } else {
                gVarA = gVar;
            }
            if (gVarA != null) {
                gVar = gVarA;
            }
        }
        float fC = z1.e.c(j16);
        float fC2 = gVar.f441013a;
        if (fC >= fC2) {
            float fC3 = z1.e.c(j16);
            fC2 = gVar.f441015c;
            if (fC3 <= fC2) {
                fC2 = z1.e.c(j16);
            }
        }
        float fD = z1.e.d(j16);
        float fD2 = gVar.f441014b;
        if (fD >= fD2) {
            float fD3 = z1.e.d(j16);
            fD2 = gVar.f441016d;
            if (fD3 <= fD2) {
                fD2 = z1.e.d(j16);
            }
        }
        return z1.f.a(fC2, fD2);
    }

    public final int b(long j16, boolean z16) {
        if (z16) {
            j16 = a(j16);
        }
        return this.f225005a.l(c(j16));
    }

    public final long c(long j16) {
        z1.e eVar;
        o2.z zVar = this.f225006b;
        if (zVar == null) {
            return j16;
        }
        o2.z zVar2 = this.f225007c;
        if (zVar2 != null) {
            q2.c1 c1Var = (q2.c1) zVar;
            eVar = new z1.e((c1Var.m0() && ((q2.c1) zVar2).m0()) ? c1Var.p0(zVar2, j16) : j16);
        } else {
            eVar = null;
        }
        return eVar != null ? eVar.f441011a : j16;
    }
}
