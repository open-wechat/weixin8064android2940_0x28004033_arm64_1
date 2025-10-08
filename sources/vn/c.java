package vn;

/* loaded from: classes13.dex */
public class c {
    public int A;
    public int A0;
    public int B;
    public int B0;
    public int C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f384700J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f384702a0;

    /* renamed from: b, reason: collision with root package name */
    public int f384703b;

    /* renamed from: b0, reason: collision with root package name */
    public int f384704b0;

    /* renamed from: c, reason: collision with root package name */
    public int f384705c;

    /* renamed from: c0, reason: collision with root package name */
    public int f384706c0;

    /* renamed from: d, reason: collision with root package name */
    public int f384707d;

    /* renamed from: d0, reason: collision with root package name */
    public int f384708d0;

    /* renamed from: e, reason: collision with root package name */
    public int f384709e;

    /* renamed from: e0, reason: collision with root package name */
    public int f384710e0;

    /* renamed from: f, reason: collision with root package name */
    public int f384711f;

    /* renamed from: f0, reason: collision with root package name */
    public int f384712f0;

    /* renamed from: g, reason: collision with root package name */
    public int f384713g;

    /* renamed from: g0, reason: collision with root package name */
    public int f384714g0;

    /* renamed from: h, reason: collision with root package name */
    public int f384715h;

    /* renamed from: h0, reason: collision with root package name */
    public int f384716h0;

    /* renamed from: i, reason: collision with root package name */
    public int f384717i;

    /* renamed from: i0, reason: collision with root package name */
    public int f384718i0;

    /* renamed from: j, reason: collision with root package name */
    public int f384719j;

    /* renamed from: j0, reason: collision with root package name */
    public int f384720j0;

    /* renamed from: k, reason: collision with root package name */
    public int f384721k;

    /* renamed from: k0, reason: collision with root package name */
    public int f384722k0;

    /* renamed from: l, reason: collision with root package name */
    public int f384723l;

    /* renamed from: l0, reason: collision with root package name */
    public int f384724l0;

    /* renamed from: m, reason: collision with root package name */
    public int f384725m;

    /* renamed from: m0, reason: collision with root package name */
    public int f384726m0;

    /* renamed from: n, reason: collision with root package name */
    public int f384727n;

    /* renamed from: n0, reason: collision with root package name */
    public int f384728n0;

    /* renamed from: o, reason: collision with root package name */
    public int f384729o;

    /* renamed from: p, reason: collision with root package name */
    public int f384731p;

    /* renamed from: q, reason: collision with root package name */
    public int f384733q;

    /* renamed from: q0, reason: collision with root package name */
    public int f384734q0;

    /* renamed from: s0, reason: collision with root package name */
    public int f384738s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f384740t0;

    /* renamed from: u0, reason: collision with root package name */
    public int f384742u0;

    /* renamed from: v, reason: collision with root package name */
    public int f384743v;

    /* renamed from: v0, reason: collision with root package name */
    public int f384744v0;

    /* renamed from: w, reason: collision with root package name */
    public int f384745w;

    /* renamed from: w0, reason: collision with root package name */
    public int f384746w0;

    /* renamed from: x, reason: collision with root package name */
    public int f384747x;

    /* renamed from: x0, reason: collision with root package name */
    public int f384748x0;

    /* renamed from: y, reason: collision with root package name */
    public int f384749y;

    /* renamed from: y0, reason: collision with root package name */
    public int f384750y0;

    /* renamed from: z, reason: collision with root package name */
    public int f384751z;

    /* renamed from: z0, reason: collision with root package name */
    public int f384752z0;

    /* renamed from: a, reason: collision with root package name */
    public boolean f384701a = false;

    /* renamed from: r, reason: collision with root package name */
    public int f384735r = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f384737s = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f384739t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f384741u = -1;

    /* renamed from: o0, reason: collision with root package name */
    public final short[] f384730o0 = new short[15];

    /* renamed from: p0, reason: collision with root package name */
    public final short[] f384732p0 = new short[2];

    /* renamed from: r0, reason: collision with root package name */
    public boolean f384736r0 = false;

    public c() {
        f();
    }

    public boolean a() {
        return this.f384711f >= 0;
    }

    public boolean b() {
        int i16 = this.f384705c;
        if (i16 < 0 || this.f384707d >= 0) {
            return (i16 < 0 && this.f384707d >= 0) || this.f384709e > 0;
        }
        return true;
    }

    public void c() {
        short[] sArr = this.f384732p0;
        short s16 = sArr[0];
        short s17 = sArr[1];
    }

    public int d() {
        int i16;
        if (!a() || (i16 = (this.f384711f & 14) >> 1) == 7) {
            return -1;
        }
        return i16;
    }

    public int e() {
        int i16;
        if (!a() || (i16 = (this.f384711f & 224) >> 5) == 7) {
            return -1;
        }
        return i16;
    }

    public void f() {
        this.f384701a = false;
        this.f384703b = -1;
        this.f384705c = -1;
        this.f384707d = -1;
        this.f384709e = -1;
        this.f384711f = -1;
        this.f384713g = -1;
        this.f384715h = -1;
        this.f384719j = -1;
        this.f384717i = -1;
        this.O = -1;
        this.f384721k = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = false;
        this.H = -1;
        this.I = -1;
        this.f384700J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.f384702a0 = -1;
        this.f384704b0 = -1;
        this.f384706c0 = -1;
        this.f384708d0 = -1;
        this.f384710e0 = -1;
        this.f384712f0 = -1;
        this.f384714g0 = -1;
        this.f384716h0 = -1;
        this.f384718i0 = -1;
        this.f384720j0 = -1;
        this.f384722k0 = -1;
        this.f384723l = -1;
        this.f384725m = -1;
        this.f384727n = -1;
        this.f384729o = -1;
        this.f384743v = -1;
        this.f384745w = -1;
        this.f384747x = -1;
        this.f384749y = -1;
        this.f384724l0 = 0;
        this.f384726m0 = 0;
        this.f384728n0 = -1;
        this.f384733q = -1;
        this.f384731p = -1;
        short[] sArr = this.f384732p0;
        sArr[0] = -1;
        sArr[1] = -1;
        this.f384734q0 = -1;
        this.f384750y0 = -1;
        this.f384752z0 = -1;
        this.A0 = -1;
        this.B0 = -1;
        this.f384751z = -1;
    }
}
