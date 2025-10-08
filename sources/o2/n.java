package o2;

/* loaded from: classes12.dex */
public final class n implements p {
    @Override // o2.p
    public long a(long j16, long j17) {
        if (z1.k.d(j16) <= z1.k.d(j17) && z1.k.b(j16) <= z1.k.b(j17)) {
            return w1.a(1.0f, 1.0f);
        }
        float fMin = Math.min(z1.k.d(j17) / z1.k.d(j16), z1.k.b(j17) / z1.k.b(j16));
        return w1.a(fMin, fMin);
    }
}
