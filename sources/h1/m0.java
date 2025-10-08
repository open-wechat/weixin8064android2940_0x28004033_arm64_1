package h1;

/* loaded from: classes12.dex */
public abstract class m0 {
    public static final float a(long j16, float f16, long j17, long j18) {
        long jD = a2.a0.d(a2.y.b(j16, f16, 0.0f, 0.0f, 0.0f, 14, null), j18);
        float fG = a2.a0.g(a2.a0.d(j17, jD)) + 0.05f;
        float fG2 = a2.a0.g(jD) + 0.05f;
        return Math.max(fG, fG2) / Math.min(fG, fG2);
    }
}
