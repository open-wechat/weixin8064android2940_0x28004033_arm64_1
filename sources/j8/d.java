package j8;

import j9.d0;

/* loaded from: classes15.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f278481a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f278482b;

    /* renamed from: c, reason: collision with root package name */
    public final long f278483c;

    public d(long[] jArr, long[] jArr2, long j16) {
        this.f278481a = jArr;
        this.f278482b = jArr2;
        this.f278483c = j16;
    }

    @Override // g8.m
    public boolean b() {
        return true;
    }

    @Override // g8.m
    public long c(long j16) {
        return this.f278482b[d0.c(this.f278481a, j16, true, true)];
    }

    @Override // j8.b
    public long f(long j16) {
        return this.f278481a[d0.c(this.f278482b, j16, true, true)];
    }

    @Override // g8.m
    public long g() {
        return this.f278483c;
    }
}
