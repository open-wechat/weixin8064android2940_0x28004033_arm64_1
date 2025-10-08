package h1;

/* loaded from: classes12.dex */
public final class l0 implements i1.y {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f257564a = new l0();

    @Override // i1.y
    public i1.j a(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(-1419762518);
        i1.j jVar = ((i) y0Var.i(k.f257533a)).j() ? ((double) a2.a0.g(((a2.y) y0Var.i(p.f257627a)).f779a)) > 0.5d ? i1.a0.f266075b : i1.a0.f266076c : i1.a0.f266077d;
        y0Var.o(false);
        return jVar;
    }

    @Override // i1.y
    public long b(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(550536719);
        long j16 = ((a2.y) y0Var.i(p.f257627a)).f779a;
        boolean zJ = ((i) y0Var.i(k.f257533a)).j();
        float fG = a2.a0.g(j16);
        if (!zJ && fG < 0.5d) {
            int i17 = a2.y.f778k;
            j16 = a2.y.f773f;
        }
        y0Var.o(false);
        return j16;
    }
}
