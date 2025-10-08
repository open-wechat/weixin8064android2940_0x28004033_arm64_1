package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public final class th extends jm {

    /* renamed from: b, reason: collision with root package name */
    public static final long f33021b = 500;

    /* renamed from: c, reason: collision with root package name */
    public static final int f33022c = 10000;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f33023J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public boolean Q;
    public int R;
    public int S;
    public boolean T;
    int U;
    int V;
    int W;
    int X;
    int Y;
    int Z;

    /* renamed from: a, reason: collision with root package name */
    public a f33024a;

    /* renamed from: aa, reason: collision with root package name */
    public int f33025aa;

    /* renamed from: ab, reason: collision with root package name */
    public int f33026ab;

    /* renamed from: ac, reason: collision with root package name */
    public boolean f33027ac;

    /* renamed from: ad, reason: collision with root package name */
    float f33028ad;

    /* renamed from: ae, reason: collision with root package name */
    float f33029ae;

    /* renamed from: af, reason: collision with root package name */
    float f33030af;

    /* renamed from: ag, reason: collision with root package name */
    public float f33031ag;

    /* renamed from: ah, reason: collision with root package name */
    public boolean f33032ah;

    /* renamed from: ai, reason: collision with root package name */
    float f33033ai;

    /* renamed from: aj, reason: collision with root package name */
    float f33034aj;

    /* renamed from: ak, reason: collision with root package name */
    float f33035ak;

    /* renamed from: al, reason: collision with root package name */
    public float f33036al;

    /* renamed from: am, reason: collision with root package name */
    private final Runnable f33037am;

    /* renamed from: an, reason: collision with root package name */
    private final Runnable f33038an;

    /* renamed from: ao, reason: collision with root package name */
    private boolean f33039ao;

    /* renamed from: ap, reason: collision with root package name */
    private Interpolator f33040ap;

    /* renamed from: aq, reason: collision with root package name */
    private boolean f33041aq;

    /* renamed from: ar, reason: collision with root package name */
    private int f33042ar;

    /* renamed from: as, reason: collision with root package name */
    private int f33043as;

    /* renamed from: at, reason: collision with root package name */
    private boolean f33044at;

    /* renamed from: au, reason: collision with root package name */
    private float f33045au;

    /* renamed from: av, reason: collision with root package name */
    private float f33046av;

    /* renamed from: aw, reason: collision with root package name */
    private double f33047aw;

    /* renamed from: ax, reason: collision with root package name */
    private double f33048ax;

    /* renamed from: ay, reason: collision with root package name */
    private double f33049ay;

    /* renamed from: az, reason: collision with root package name */
    private double f33050az;

    /* renamed from: d, reason: collision with root package name */
    protected long f33051d;

    /* renamed from: e, reason: collision with root package name */
    protected long f33052e;

    /* renamed from: f, reason: collision with root package name */
    public TencentMap.CancelableCallback f33053f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f33054g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f33055h;

    public interface a {
        float a();

        void a(Runnable runnable);

        int b();

        GeoPoint c();

        float d();

        float e();

        float f();

        GeoPoint g();

        boolean h();
    }

    public th() {
        super(10000, null);
        this.f33037am = new Runnable() { // from class: com.tencent.mapsdk.internal.th.1
            @Override // java.lang.Runnable
            public final void run() {
                if (th.this.f33053f == null) {
                    return;
                }
                th.this.f33053f.onFinish();
            }
        };
        this.f33038an = new Runnable() { // from class: com.tencent.mapsdk.internal.th.2
            @Override // java.lang.Runnable
            public final void run() {
                if (th.this.f33053f == null) {
                    return;
                }
                th.this.f33053f.onCancel();
            }
        };
        this.f33024a = null;
        this.f33051d = 500L;
        this.f33039ao = false;
        this.f33052e = 0L;
        this.f33040ap = new LinearInterpolator();
        this.f33053f = null;
        this.f33054g = false;
        this.f33041aq = false;
        this.f33055h = false;
        this.I = 0;
        this.f33023J = 0;
        this.K = 0;
        this.f33042ar = 0;
        this.L = 0;
        this.f33043as = 0;
        this.M = false;
        this.N = false;
        this.O = false;
        this.f33044at = false;
        this.f33045au = 0.0f;
        this.f33046av = 0.0f;
        this.f33047aw = 0.0d;
        this.f33048ax = 0.0d;
        this.P = 0.0d;
        this.f33049ay = 0.0d;
        this.f33050az = 1.0d;
        this.Q = false;
        this.R = 0;
        this.S = 0;
        this.T = false;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f33025aa = 0;
        this.f33026ab = 0;
        this.f33027ac = false;
        this.f33028ad = 0.0f;
        this.f33029ae = 0.0f;
        this.f33030af = 0.0f;
        this.f33031ag = 0.0f;
        this.f33032ah = false;
        this.f33033ai = 0.0f;
        this.f33034aj = 0.0f;
        this.f33035ak = 0.0f;
        this.f33036al = 0.0f;
    }

    private static long c() {
        return SystemClock.uptimeMillis();
    }

    private boolean d() {
        return this.f33055h;
    }

    private static float e(float f16) {
        return ((f16 % 360.0f) + 360.0f) % 360.0f;
    }

    private static float f(float f16) {
        return ((f16 % 360.0f) + 360.0f) % 360.0f;
    }

    private boolean g() {
        return this.N || this.M || this.O;
    }

    private float h() {
        return (float) this.P;
    }

    private boolean i() {
        return this.Q;
    }

    private int j() {
        return this.R;
    }

    private int k() {
        return this.S;
    }

    private boolean l() {
        return this.T;
    }

    private int m() {
        return this.f33025aa;
    }

    private int n() {
        return this.f33026ab;
    }

    private float o() {
        return this.f33031ag;
    }

    private boolean p() {
        return this.f33027ac;
    }

    private boolean q() {
        return this.f33032ah;
    }

    private float r() {
        return this.f33036al;
    }

    private void s() {
        this.f33054g = true;
    }

    private boolean t() {
        return this.f33054g;
    }

    public final void b(float f16) {
        if (f16 == 0.0f) {
            return;
        }
        this.f33046av = f16;
        this.N = true;
    }

    private void a(a aVar) {
        this.f33024a = aVar;
    }

    private void c(int i16, int i17) {
        if (i16 == 0 && i17 == 0) {
            this.f33055h = false;
        }
        this.I = i16;
        this.f33023J = i17;
        this.f33055h = true;
    }

    private int e() {
        return this.K;
    }

    private int f() {
        return this.L;
    }

    public final void d(float f16) {
        this.f33033ai = f(f16);
        this.f33032ah = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    @Override // com.tencent.mapsdk.internal.jm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.th.a():boolean");
    }

    public final void b(int i16, int i17) {
        this.U = i16;
        this.V = i17;
        this.T = true;
    }

    @Override // com.tencent.mapsdk.internal.jm
    public final void b() {
        a aVar;
        super.b();
        this.f33041aq = true;
        if (this.f33053f == null || (aVar = this.f33024a) == null) {
            return;
        }
        aVar.a(this.f33038an);
    }

    public final void c(float f16) {
        this.f33028ad = e(f16);
        this.f33027ac = true;
    }

    public final void a(float f16) {
        if (f16 <= 0.0f) {
            return;
        }
        this.f33045au = f16;
        this.M = true;
    }

    private void a(double d16) {
        this.f33047aw = d16;
        this.O = true;
    }

    public final void a(int i16, int i17) {
        this.R = i16;
        this.S = i17;
        this.Q = true;
    }

    private void a(TencentMap.CancelableCallback cancelableCallback) {
        this.f33053f = cancelableCallback;
    }

    public final void a(long j16) {
        this.f33051d = j16;
    }
}
