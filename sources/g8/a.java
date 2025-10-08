package g8;

import j9.d0;

/* loaded from: classes15.dex */
public final class a implements m {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f236647a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f236648b;

    /* renamed from: c, reason: collision with root package name */
    public final long f236649c;

    public a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f236647a = jArr;
        this.f236648b = jArr3;
        int length = iArr.length;
        if (length <= 0) {
            this.f236649c = 0L;
        } else {
            int i16 = length - 1;
            this.f236649c = jArr2[i16] + jArr3[i16];
        }
    }

    @Override // g8.m
    public boolean b() {
        return true;
    }

    @Override // g8.m
    public long c(long j16) {
        return this.f236647a[d0.c(this.f236648b, j16, true, true)];
    }

    @Override // g8.m
    public long g() {
        return this.f236649c;
    }
}
