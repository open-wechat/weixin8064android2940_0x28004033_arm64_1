package db5;

/* loaded from: classes14.dex */
public final class l implements n {
    @Override // db5.n
    public long a(long j16, long j17) {
        if (wa5.t.b(j16) <= wa5.t.b(j17) && wa5.t.a(j16) <= wa5.t.a(j17)) {
            return wa5.s.a(1.0f, 1.0f);
        }
        float fMin = Math.min(wa5.t.b(j17) / wa5.t.b(j16), wa5.t.a(j17) / wa5.t.a(j16));
        return wa5.s.a(fMin, fMin);
    }
}
