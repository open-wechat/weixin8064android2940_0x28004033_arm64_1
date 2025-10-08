package h1;

/* loaded from: classes12.dex */
public final class z2 {

    /* renamed from: a */
    public static final z2 f257948a = new z2();

    public final y2 a(long j16, long j17, float f16, long j18, long j19, float f17, long j26, long j27, long j28, long j29, j1.o oVar, int i16, int i17, int i18) {
        long j36;
        long jD;
        long j37;
        long jD2;
        long j38;
        long jD3;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(-1032127534);
        long jH = (i18 & 1) != 0 ? ((i) y0Var.i(k.f257533a)).h() : j16;
        long j39 = (i18 & 2) != 0 ? jH : j17;
        float f18 = (i18 & 4) != 0 ? 0.54f : f16;
        long jI = (i18 & 8) != 0 ? ((i) y0Var.i(k.f257533a)).i() : j18;
        long jF = (i18 & 16) != 0 ? ((i) y0Var.i(k.f257533a)).f() : j19;
        float f19 = (i18 & 32) != 0 ? 0.38f : f17;
        int i19 = i18 & 64;
        l lVar = l.f257563a;
        if (i19 != 0) {
            j36 = jH;
            jD = a2.a0.d(a2.y.b(jH, lVar.b(y0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), ((i) y0Var.i(k.f257533a)).i());
        } else {
            j36 = jH;
            jD = j26;
        }
        if ((i18 & 128) != 0) {
            j37 = jD;
            jD2 = a2.a0.d(a2.y.b(j39, lVar.b(y0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), ((i) y0Var.i(k.f257533a)).i());
        } else {
            j37 = jD;
            jD2 = j27;
        }
        if ((i18 & 256) != 0) {
            j38 = jI;
            jD3 = a2.a0.d(a2.y.b(jI, lVar.b(y0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), ((i) y0Var.i(k.f257533a)).i());
        } else {
            j38 = jI;
            jD3 = j28;
        }
        x xVar = new x(j36, a2.y.b(j39, f18, 0.0f, 0.0f, 0.0f, 14, null), j38, a2.y.b(jF, f19, 0.0f, 0.0f, 0.0f, 14, null), j37, a2.y.b(jD2, f18, 0.0f, 0.0f, 0.0f, 14, null), jD3, a2.y.b((i18 & 512) != 0 ? a2.a0.d(a2.y.b(jF, lVar.b(y0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), ((i) y0Var.i(k.f257533a)).i()) : j29, f19, 0.0f, 0.0f, 0.0f, 14, null), null);
        y0Var.o(false);
        return xVar;
    }
}
