package j8;

import j9.d0;

/* loaded from: classes14.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final long f278463a;

    /* renamed from: b, reason: collision with root package name */
    public final int f278464b;

    /* renamed from: c, reason: collision with root package name */
    public final long f278465c;

    public a(long j16, int i16, long j17) {
        this.f278463a = j16;
        this.f278464b = i16;
        this.f278465c = j17 == -1 ? -9223372036854775807L : f(j17);
    }

    @Override // g8.m
    public boolean b() {
        return this.f278465c != -9223372036854775807L;
    }

    @Override // g8.m
    public long c(long j16) {
        long j17 = this.f278465c;
        if (j17 == -9223372036854775807L) {
            return 0L;
        }
        int i16 = d0.f278579a;
        return this.f278463a + ((Math.max(0L, Math.min(j16, j17)) * this.f278464b) / 8000000);
    }

    @Override // j8.b
    public long f(long j16) {
        return ((Math.max(0L, j16 - this.f278463a) * 1000000) * 8) / this.f278464b;
    }

    @Override // g8.m
    public long g() {
        return this.f278465c;
    }
}
