package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mapsdk.internal.v;

/* loaded from: classes11.dex */
public final class qj implements fb {

    /* renamed from: i, reason: collision with root package name */
    private static final int f32389i = 8;

    /* renamed from: j, reason: collision with root package name */
    private static final float f32390j = 10.0f;

    /* renamed from: a, reason: collision with root package name */
    boolean f32391a;

    /* renamed from: b, reason: collision with root package name */
    public qm f32392b;

    /* renamed from: d, reason: collision with root package name */
    public az f32394d;

    /* renamed from: g, reason: collision with root package name */
    private float f32397g;

    /* renamed from: h, reason: collision with root package name */
    private float f32398h;

    /* renamed from: k, reason: collision with root package name */
    private bd f32399k;

    /* renamed from: l, reason: collision with root package name */
    private float f32400l;

    /* renamed from: m, reason: collision with root package name */
    private float f32401m;

    /* renamed from: n, reason: collision with root package name */
    private final float f32402n;

    /* renamed from: e, reason: collision with root package name */
    private final long f32395e = 250;

    /* renamed from: f, reason: collision with root package name */
    private final long f32396f = 1200;

    /* renamed from: c, reason: collision with root package name */
    public boolean f32393c = false;

    /* renamed from: com.tencent.mapsdk.internal.qj$4, reason: invalid class name */
    public class AnonymousClass4 extends jm {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f32409a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f32410b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ PointF f32411c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(double[] dArr, long j16, long j17, PointF pointF) {
            super(3, dArr);
            this.f32409a = j16;
            this.f32410b = j17;
            this.f32411c = pointF;
        }

        @Override // com.tencent.mapsdk.internal.jm
        public final boolean a() {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f32409a;
            long j16 = this.f32410b;
            if (jElapsedRealtime > j16) {
                qj.this.f32391a = false;
                return true;
            }
            float f16 = this.f32411c.x;
            if (f16 != 0.0f) {
                this.A[0] = jj.a(jElapsedRealtime, f16, -f16, j16);
            }
            float f17 = this.f32411c.y;
            if (f17 != 0.0f) {
                this.A[1] = jj.a(jElapsedRealtime, f17, -f17, this.f32410b);
            }
            return false;
        }

        @Override // com.tencent.mapsdk.internal.jm
        public final void b() {
            qj.this.f32391a = false;
        }
    }

    public qj(bd bdVar) {
        this.f32397g = ViewConfiguration.getMinimumFlingVelocity();
        this.f32398h = ViewConfiguration.getMaximumFlingVelocity();
        this.f32399k = bdVar;
        az azVar = (az) bdVar.d();
        this.f32394d = azVar;
        if (azVar != null) {
            azVar.a(this);
            Context contextI = this.f32394d.I();
            if (contextI != null) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(contextI);
                this.f32397g = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f32398h = viewConfiguration.getScaledMaximumFlingVelocity();
            }
        }
        this.f32392b = new qm();
        this.f32402n = bdVar.k() * 2.5f;
    }

    private void k(float f16, float f17) {
        this.f32393c = true;
        if (this.f32391a) {
            return;
        }
        float f18 = f16 / 64.0f;
        float f19 = f17 / 64.0f;
        if (Math.abs(f18) >= this.f32402n || Math.abs(f19) >= this.f32402n) {
            float fMax = Math.max(Math.abs(f16), Math.abs(f17));
            float f26 = this.f32397g;
            long j16 = ((long) (((fMax - f26) / (this.f32398h - f26)) * 950.0f)) + 250;
            PointF pointF = new PointF(f18, f19);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f32391a = true;
            this.f32399k.c().a(new AnonymousClass4(new double[]{0.0d, 0.0d}, jElapsedRealtime, j16, pointF));
        }
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final void a() {
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean b(float f16) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean c(float f16, float f17) {
        if (!this.f32392b.b() || !this.f32392b.c()) {
            return false;
        }
        this.f32393c = true;
        if (this.f32391a) {
            return false;
        }
        float f18 = f16 / 64.0f;
        float f19 = f17 / 64.0f;
        if (Math.abs(f18) < this.f32402n && Math.abs(f19) < this.f32402n) {
            return false;
        }
        float fMax = Math.max(Math.abs(f16), Math.abs(f17));
        float f26 = this.f32397g;
        long j16 = ((long) (((fMax - f26) / (this.f32398h - f26)) * 950.0f)) + 250;
        PointF pointF = new PointF(f18, f19);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f32391a = true;
        this.f32399k.c().a(new AnonymousClass4(new double[]{0.0d, 0.0d}, jElapsedRealtime, j16, pointF));
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean d() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean e(float f16, float f17) {
        if (!this.f32392b.f()) {
            return false;
        }
        this.f32400l = this.f32399k.c().A.f33825b.f33859l;
        this.f32401m = f17;
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean f(float f16, float f17) throws SecurityException {
        lb.a(Float.valueOf(f16), Float.valueOf(f17));
        if (this.f32392b.f()) {
            this.f32399k.c().c(Math.pow(2.0d, ((this.f32401m - f17) * f32390j) / this.f32399k.j().height()) * this.f32400l);
            this.f32399k.c().a(true);
        }
        return true;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean g(float f16, float f17) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean h(float f16, float f17) {
        this.f32399k.c().f30256o.e();
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean i(float f16, float f17) {
        this.f32399k.c().a(false);
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean j(float f16, float f17) {
        return false;
    }

    private static /* synthetic */ boolean a(qj qjVar) {
        qjVar.f32391a = false;
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean b(float f16, float f17) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean d(float f16, float f17) {
        return false;
    }

    private void a(qm qmVar) {
        this.f32392b = qmVar;
        boolean zA = qmVar.a();
        az azVar = this.f32394d;
        if (azVar == null) {
            return;
        }
        if (zA) {
            azVar.b(this);
        } else {
            azVar.a(this);
        }
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean b() throws SecurityException {
        lb.a(new Object[0]);
        if (this.f32392b.i()) {
            final ad adVarC = this.f32399k.c();
            adVarC.b(new Runnable() { // from class: com.tencent.mapsdk.internal.qj.2
                @Override // java.lang.Runnable
                public final void run() {
                    adVarC.p();
                }
            });
        }
        return false;
    }

    private boolean e() {
        boolean z16 = this.f32393c;
        this.f32393c = false;
        return z16;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(float f16, float f17) {
        if (!this.f32392b.f()) {
            return false;
        }
        final ad adVarC = this.f32399k.c();
        Runnable runnable = new Runnable() { // from class: com.tencent.mapsdk.internal.qj.1
            @Override // java.lang.Runnable
            public final void run() {
                adVarC.p();
            }
        };
        if (adVarC.L) {
            v.d dVar = adVarC.A.f33841r;
            if (dVar != null) {
                float fWidth = adVarC.f30267z.j().width() * (dVar.f33864a + 0.5f);
                f17 = (dVar.f33865b + 0.5f) * adVarC.f30267z.j().height();
                f16 = fWidth;
            } else {
                adVarC.a(runnable);
                return false;
            }
        }
        if (!adVarC.l()) {
            return false;
        }
        Rect rect = adVarC.A.f33837n;
        int iHeight = rect.height();
        float fT = adVarC.f30267z.i().t();
        if (f17 >= rect.top && f17 < (r2 + iHeight) - fT) {
            f17 = (r2 + iHeight) - fT;
        }
        adVarC.f30267z.i().c(f16, f17);
        runnable.run();
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean c() {
        if (this.f32391a) {
            this.f32399k.c().f30256o.e();
            this.f32391a = false;
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(MotionEvent motionEvent, float f16, float f17) {
        ad adVarC;
        bd bdVar;
        tk tkVarI;
        if (!this.f32392b.b() || (bdVar = (adVarC = this.f32399k.c()).f30267z) == null || (tkVarI = bdVar.i()) == null) {
            return false;
        }
        tkVarI.b(f16, f17);
        adVarC.c();
        adVarC.a(true);
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(float f16) {
        if (!this.f32392b.d()) {
            return false;
        }
        double d16 = (f16 / 8.0f) * 2.0f;
        ad adVarC = this.f32399k.c();
        adVarC.f30256o.e();
        adVarC.b(new jm(102, new double[]{0.0d, d16}));
        this.f32399k.c().a(true);
        return true;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(PointF pointF, PointF pointF2, float f16) {
        if (!this.f32392b.e()) {
            return false;
        }
        this.f32399k.c().a(true);
        ad adVarC = this.f32399k.c();
        double d16 = f16;
        double d17 = pointF.x;
        double d18 = pointF.y;
        double d19 = pointF2.x;
        double d26 = pointF2.y;
        adVarC.f30256o.e();
        float fWidth = adVarC.f30267z.j().width() / 2.0f;
        float fHeight = adVarC.f30267z.j().height() / 2.0f;
        v.d dVar = adVarC.A.f33841r;
        if (adVarC.M) {
            if (dVar != null) {
                d17 = fWidth + (dVar.f33864a * fWidth * 2.0f);
                d18 = fHeight + (dVar.f33865b * fHeight * 2.0f);
            } else {
                d17 = fWidth;
                d18 = fHeight;
            }
            d19 = d17;
            d26 = d18;
        }
        adVarC.c(new jm(103, new double[]{d16, d17, d18, d19, d26}));
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(PointF pointF, PointF pointF2, double d16, double d17) {
        if (!this.f32392b.j()) {
            return false;
        }
        final ad adVarC = this.f32399k.c();
        adVarC.a(true);
        adVarC.a(d17 / d16, pointF.x, pointF.y, pointF2.x, pointF2.y, true, new Runnable() { // from class: com.tencent.mapsdk.internal.qj.3
            @Override // java.lang.Runnable
            public final void run() {
                adVarC.p();
            }
        });
        return false;
    }
}
