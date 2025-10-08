package com.tencent.mm.hardcoder;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: n, reason: collision with root package name */
    public String f64251n;

    /* renamed from: a, reason: collision with root package name */
    public long f64238a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f64239b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f64240c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f64241d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f64242e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f64243f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int[] f64244g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f64245h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f64246i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f64247j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f64248k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f64249l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f64250m = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f64252o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f64253p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f64254q = 0;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f64255r = new int[4];

    /* renamed from: s, reason: collision with root package name */
    public final int[] f64256s = new int[4];

    /* renamed from: t, reason: collision with root package name */
    public int[] f64257t = null;

    /* renamed from: u, reason: collision with root package name */
    public long f64258u = 0;

    public String a() {
        if (!b()) {
            return "[ ]";
        }
        StringBuilder sb6 = new StringBuilder("[");
        for (int i16 : this.f64244g) {
            sb6.append("" + i16 + " ");
        }
        sb6.append("]");
        return sb6.toString();
    }

    public boolean b() {
        int[] iArr = this.f64244g;
        return iArr != null && iArr.length > 0 && (iArr.length != 1 || iArr[0] > 0);
    }

    public String c(long j16) {
        return String.format("hashCode:%x time:[init:%d, start:%d, stop:%d][delay:%d, timeout:%d][scene:%d, action:%d, callerTid:%d][cpu:%d, io:%d, gpu:%d] bindTids:%s [TAG:%s]", Integer.valueOf(hashCode()), Long.valueOf(this.f64248k - j16), Long.valueOf(this.f64247j - j16), Long.valueOf(this.f64249l - j16), Integer.valueOf(this.f64239b), Integer.valueOf(this.f64240c), Integer.valueOf(this.f64245h), Long.valueOf(this.f64246i), Integer.valueOf(this.f64250m), Integer.valueOf(this.f64241d), Integer.valueOf(this.f64243f), Integer.valueOf(this.f64242e), a(), this.f64251n);
    }
}
