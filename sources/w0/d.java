package w0;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ float f387858d;

    /* renamed from: e */
    public final /* synthetic */ a2.a1 f387859e;

    /* renamed from: f */
    public final /* synthetic */ q2.y1 f387860f;

    /* renamed from: g */
    public final /* synthetic */ a2.r f387861g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(float f16, a2.a1 a1Var, q2.y1 y1Var, a2.r rVar) {
        super(1);
        this.f387858d = f16;
        this.f387859e = a1Var;
        this.f387860f = y1Var;
        this.f387861g = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2.i iVar;
        x1.c drawWithCache = (x1.c) obj;
        kotlin.jvm.internal.o.g(drawWithCache, "$this$drawWithCache");
        float density = drawWithCache.getDensity();
        float f16 = this.f387858d;
        if (!(density * f16 >= 0.0f && z1.k.c(drawWithCache.a()) > 0.0f)) {
            return drawWithCache.b(f.f387876d);
        }
        float f17 = 2;
        float fMin = Math.min(i3.h.a(f16, 0.0f) ? 1.0f : (float) Math.ceil(f16 * drawWithCache.getDensity()), (float) Math.ceil(z1.k.c(drawWithCache.a()) / f17));
        float f18 = fMin / f17;
        long jA = z1.f.a(f18, f18);
        long jA2 = z1.l.a(z1.k.d(drawWithCache.a()) - fMin, z1.k.b(drawWithCache.a()) - fMin);
        boolean z16 = f17 * fMin > z1.k.c(drawWithCache.a());
        a2.m0 m0VarA = this.f387859e.a(drawWithCache.a(), drawWithCache.f419335d.getLayoutDirection(), drawWithCache);
        if (!(m0VarA instanceof a2.l0)) {
            if (!(m0VarA instanceof a2.k0)) {
                throw new oh5.j();
            }
            a2.r rVar = this.f387861g;
            if (z16) {
                jA = z1.e.f441007b;
            }
            if (z16) {
                jA2 = drawWithCache.a();
            }
            return drawWithCache.b(new g(rVar, jA, jA2, z16 ? c2.m.f19080a : new c2.n(fMin, 0.0f, 0, 0, null, 30, null)));
        }
        a2.r rVar2 = this.f387861g;
        a2.l0 l0Var = (a2.l0) m0VarA;
        boolean zB = z1.j.b(l0Var.f736a);
        z1.i iVar2 = l0Var.f736a;
        if (zB) {
            return drawWithCache.b(new h(z16, rVar2, iVar2.f441021e, f18, fMin, jA, jA2, new c2.n(fMin, 0.0f, 0, 0, null, 30, null)));
        }
        q2.y1 y1Var = this.f387860f;
        c cVar = (c) y1Var.f332523a;
        if (cVar == null) {
            cVar = new c(null, null, null, null, 15, null);
            y1Var.f332523a = cVar;
        }
        a2.p0 p0VarA = cVar.f387841d;
        if (p0VarA == null) {
            p0VarA = a2.k.a();
            cVar.f387841d = p0VarA;
        }
        a2.i iVar3 = (a2.i) p0VarA;
        iVar3.c();
        iVar3.a(iVar2);
        if (z16) {
            iVar = iVar3;
        } else {
            a2.p0 p0VarA2 = a2.k.a();
            float f19 = (iVar2.f441019c - iVar2.f441017a) - fMin;
            float f26 = (iVar2.f441020d - iVar2.f441018b) - fMin;
            long jC = j.c(iVar2.f441021e, fMin);
            long jC2 = j.c(iVar2.f441022f, fMin);
            long jC3 = j.c(iVar2.f441024h, fMin);
            long jC4 = j.c(iVar2.f441023g, fMin);
            a2.i iVar4 = iVar3;
            ((a2.i) p0VarA2).a(new z1.i(fMin, fMin, f19, f26, jC, jC2, jC4, jC3, null));
            iVar4.b(iVar4, p0VarA2, 0);
            iVar = iVar4;
        }
        return drawWithCache.b(new i(iVar, rVar2));
    }
}
