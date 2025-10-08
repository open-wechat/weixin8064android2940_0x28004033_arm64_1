package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class b6 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f199519d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f199520e;

    /* renamed from: f, reason: collision with root package name */
    public final long f199521f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public final int f199522g;

    /* renamed from: h, reason: collision with root package name */
    public long f199523h;

    /* renamed from: i, reason: collision with root package name */
    public int f199524i;

    /* renamed from: m, reason: collision with root package name */
    public int f199525m;

    /* renamed from: n, reason: collision with root package name */
    public long f199526n;

    /* renamed from: o, reason: collision with root package name */
    public int f199527o;

    /* renamed from: p, reason: collision with root package name */
    public long f199528p;

    /* renamed from: q, reason: collision with root package name */
    public int f199529q;

    public b6(String str, boolean z16) {
        this.f199519d = str;
        this.f199520e = z16;
        this.f199522g = StatisticsFileSystem.c(str);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f199519d.compareTo((String) obj);
    }
}
