package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public class jm {
    public static final jm F = new jm(1, null);
    public static final jm G = new jm(2, null, true);
    public static final jm H = new jm(104, null);

    /* renamed from: i */
    public static final int f31460i = 1;

    /* renamed from: j */
    public static final int f31461j = 2;

    /* renamed from: k */
    public static final int f31462k = 3;

    /* renamed from: l */
    public static final int f31463l = 4;

    /* renamed from: m */
    public static final int f31464m = 5;

    /* renamed from: n */
    public static final int f31465n = 6;

    /* renamed from: o */
    public static final int f31466o = 100;

    /* renamed from: p */
    public static final int f31467p = 101;

    /* renamed from: q */
    public static final int f31468q = 102;

    /* renamed from: r */
    public static final int f31469r = 103;

    /* renamed from: s */
    public static final int f31470s = 104;

    /* renamed from: t */
    public static final int f31471t = 105;

    /* renamed from: u */
    public static final int f31472u = 10000;

    /* renamed from: v */
    public static final int f31473v = 108;

    /* renamed from: w */
    public static final int f31474w = 109;

    /* renamed from: x */
    public static final int f31475x = 110;

    /* renamed from: y */
    public static final int f31476y = 120;
    public double[] A;
    public long B;
    public boolean C;
    public boolean D;
    public Runnable E;

    /* renamed from: a */
    private iv f31477a;

    /* renamed from: z */
    public int f31478z;

    public jm() {
        this.B = -1L;
        this.C = false;
    }

    private long c() {
        long j16 = this.B;
        return j16 >= 0 ? j16 : this.f31478z >= 100 ? 20L : 0L;
    }

    private static void d() {
    }

    public boolean a() {
        return true;
    }

    public void b() {
    }

    private void a(iv ivVar) {
        this.f31477a = ivVar;
    }

    public boolean a(jp jpVar) {
        boolean zA = a();
        jpVar.c(this);
        return zA;
    }

    public jm(int i16, double[] dArr) {
        this(i16, dArr, false);
    }

    public jm(int i16, double[] dArr, boolean z16) {
        this.B = -1L;
        this.C = false;
        this.f31478z = i16;
        this.A = dArr;
        this.D = z16;
    }

    public jm(Runnable runnable) {
        this.B = -1L;
        this.C = false;
        this.f31478z = 6;
        this.E = runnable;
    }
}
