package h1;

/* loaded from: classes12.dex */
public final class w implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final w f257791a = new w();

    public long a(long j16, float f16, j1.o oVar, int i16) {
        i iVar = (i) ((j1.y0) oVar).i(k.f257533a);
        if (Float.compare(f16, 0) <= 0 || iVar.j()) {
            return j16;
        }
        int i17 = (i16 & 112) | (i16 & 14);
        j1.g3 g3Var = f0.f257424a;
        return a2.a0.d(a2.y.b(k.b(j16, oVar, i17 & 14), ((((float) Math.log(f16 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), j16);
    }
}
