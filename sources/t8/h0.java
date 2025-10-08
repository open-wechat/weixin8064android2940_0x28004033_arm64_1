package t8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public final class h0 {

    /* renamed from: i, reason: collision with root package name */
    public int f362153i;

    /* renamed from: j, reason: collision with root package name */
    public int f362154j;

    /* renamed from: k, reason: collision with root package name */
    public int f362155k;

    /* renamed from: l, reason: collision with root package name */
    public int f362156l;

    /* renamed from: q, reason: collision with root package name */
    public Format f362161q;

    /* renamed from: r, reason: collision with root package name */
    public int f362162r;

    /* renamed from: a, reason: collision with root package name */
    public int f362145a = 1000;

    /* renamed from: b, reason: collision with root package name */
    public int[] f362146b = new int[1000];

    /* renamed from: c, reason: collision with root package name */
    public long[] f362147c = new long[1000];

    /* renamed from: f, reason: collision with root package name */
    public long[] f362150f = new long[1000];

    /* renamed from: e, reason: collision with root package name */
    public int[] f362149e = new int[1000];

    /* renamed from: d, reason: collision with root package name */
    public int[] f362148d = new int[1000];

    /* renamed from: g, reason: collision with root package name */
    public g8.n[] f362151g = new g8.n[1000];

    /* renamed from: h, reason: collision with root package name */
    public Format[] f362152h = new Format[1000];

    /* renamed from: m, reason: collision with root package name */
    public long f362157m = Long.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public long f362158n = Long.MIN_VALUE;

    /* renamed from: p, reason: collision with root package name */
    public boolean f362160p = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f362159o = true;

    public final long a(int i16) {
        this.f362157m = Math.max(this.f362157m, d(i16));
        int i17 = this.f362153i - i16;
        this.f362153i = i17;
        this.f362154j += i16;
        int i18 = this.f362155k + i16;
        this.f362155k = i18;
        int i19 = this.f362145a;
        if (i18 >= i19) {
            this.f362155k = i18 - i19;
        }
        int i26 = this.f362156l - i16;
        this.f362156l = i26;
        if (i26 < 0) {
            this.f362156l = 0;
        }
        if (i17 != 0) {
            return this.f362147c[this.f362155k];
        }
        int i27 = this.f362155k;
        if (i27 != 0) {
            i19 = i27;
        }
        return this.f362147c[i19 - 1] + this.f362148d[r2];
    }

    public long b(int i16) {
        int i17 = this.f362154j;
        int i18 = this.f362153i;
        int i19 = (i17 + i18) - i16;
        j9.a.a(i19 >= 0 && i19 <= i18 - this.f362156l);
        int i26 = this.f362153i - i19;
        this.f362153i = i26;
        this.f362158n = Math.max(this.f362157m, d(i26));
        int i27 = this.f362153i;
        if (i27 == 0) {
            return 0L;
        }
        return this.f362147c[e(i27 - 1)] + this.f362148d[r6];
    }

    public final int c(int i16, int i17, long j16, boolean z16) {
        int i18 = -1;
        for (int i19 = 0; i19 < i17 && this.f362150f[i16] <= j16; i19++) {
            if (!z16 || (this.f362149e[i16] & 1) != 0) {
                i18 = i19;
            }
            i16++;
            if (i16 == this.f362145a) {
                i16 = 0;
            }
        }
        return i18;
    }

    public final long d(int i16) {
        long jMax = Long.MIN_VALUE;
        if (i16 == 0) {
            return Long.MIN_VALUE;
        }
        int iE = e(i16 - 1);
        for (int i17 = 0; i17 < i16; i17++) {
            jMax = Math.max(jMax, this.f362150f[iE]);
            if ((this.f362149e[iE] & 1) != 0) {
                break;
            }
            iE--;
            if (iE == -1) {
                iE = this.f362145a - 1;
            }
        }
        return jMax;
    }

    public final int e(int i16) {
        int i17 = this.f362155k + i16;
        int i18 = this.f362145a;
        return i17 < i18 ? i17 : i17 - i18;
    }

    public synchronized boolean f() {
        return this.f362156l != this.f362153i;
    }
}
