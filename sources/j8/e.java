package j8;

import j9.d0;

/* loaded from: classes15.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    public final long f278484a;

    /* renamed from: b, reason: collision with root package name */
    public final long f278485b;

    /* renamed from: c, reason: collision with root package name */
    public final long f278486c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f278487d;

    /* renamed from: e, reason: collision with root package name */
    public final long f278488e;

    /* renamed from: f, reason: collision with root package name */
    public final int f278489f;

    public e(long j16, long j17, long j18, long[] jArr, long j19, int i16) {
        this.f278484a = j16;
        this.f278485b = j17;
        this.f278486c = j18;
        this.f278487d = jArr;
        this.f278488e = j19;
        this.f278489f = i16;
    }

    @Override // g8.m
    public boolean b() {
        return this.f278487d != null;
    }

    @Override // g8.m
    public long c(long j16) {
        boolean zB = b();
        long j17 = this.f278484a;
        if (!zB) {
            return j17;
        }
        float f16 = (j16 * 100.0f) / this.f278485b;
        if (f16 > 0.0f) {
            if (f16 >= 100.0f) {
                f = 256.0f;
            } else {
                int i16 = (int) f16;
                long[] jArr = this.f278487d;
                f = i16 != 0 ? jArr[i16 - 1] : 0.0f;
                f += ((i16 < 99 ? jArr[i16] : 256.0f) - f) * (f16 - i16);
            }
        }
        long j18 = this.f278488e;
        long jRound = Math.round(f * 0.00390625d * j18) + j17;
        long j19 = this.f278486c;
        return Math.min(jRound, j19 != -1 ? j19 - 1 : ((j17 - this.f278489f) + j18) - 1);
    }

    @Override // j8.b
    public long f(long j16) {
        if (!b()) {
            return 0L;
        }
        if (j16 < this.f278484a) {
            return 0L;
        }
        double d16 = ((j16 - r4) * 256.0d) / this.f278488e;
        long[] jArr = this.f278487d;
        int iC = d0.c(jArr, (long) d16, true, false) + 1;
        long j17 = (iC * this.f278485b) / 100;
        long j18 = iC == 0 ? 0L : jArr[iC - 1];
        return j17 + ((iC == 99 ? 256L : jArr[iC]) == j18 ? 0L : (long) (((((r11 * (iC + 1)) / 100) - j17) * (d16 - j18)) / (r15 - j18)));
    }

    @Override // g8.m
    public long g() {
        return this.f278485b;
    }
}
