package h1;

/* loaded from: classes12.dex */
public abstract class d4 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f257398a = 4;

    /* JADX WARN: Removed duplicated region for block: B:76:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(v1.t r32, di5.p r33, di5.p r34, di5.q r35, di5.p r36, di5.p r37, boolean r38, float r39, z0.d2 r40, j1.o r41, int r42) {
        /*
            Method dump skipped, instructions count: 1425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.d4.a(v1.t, di5.p, di5.p, di5.q, di5.p, di5.p, boolean, float, z0.d2, j1.o, int):void");
    }

    public static final int b(int i16, boolean z16, int i17, int i18, int i19, int i26, long j16, float f16, z0.d2 d2Var) {
        float f17 = f257398a * f16;
        z0.e2 e2Var = (z0.e2) d2Var;
        float f18 = e2Var.f440772b * f16;
        float f19 = e2Var.f440774d * f16;
        int iMax = Math.max(i16, i26);
        return Math.max(fi5.d.b(z16 ? i17 + f17 + iMax + f19 : f18 + iMax + f19), Math.max(Math.max(i18, i19), i3.c.i(j16)));
    }
}
