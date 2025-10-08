package u0;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s f368657d = new s();

    public s() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((a2.y) obj).f779a;
        long jA = a2.y.a(j16, b2.h.f11173r);
        float fH = a2.y.h(jA);
        float fG = a2.y.g(jA);
        float fE = a2.y.e(jA);
        float[] fArr = u.f368660a;
        double d16 = 0.33333334f;
        return new v0.u(a2.y.d(j16), (float) Math.pow(u.a(0, fH, fG, fE, fArr), d16), (float) Math.pow(u.a(1, fH, fG, fE, fArr), d16), (float) Math.pow(u.a(2, fH, fG, fE, fArr), d16));
    }
}
