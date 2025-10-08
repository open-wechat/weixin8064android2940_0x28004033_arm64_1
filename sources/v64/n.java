package v64;

import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.xeffect.InputAnimation;
import com.tencent.mm.xeffect.LayoutInfo;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import o65.b0;

/* loaded from: classes13.dex */
public final class n extends a {
    public volatile boolean A;
    public volatile boolean B;
    public final x0 C;
    public q2 D;
    public final Runnable E;
    public long F;

    /* renamed from: l, reason: collision with root package name */
    public long f379479l;

    /* renamed from: m, reason: collision with root package name */
    public r64.a f379480m;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f379485r;

    /* renamed from: t, reason: collision with root package name */
    public q3 f379487t;

    /* renamed from: u, reason: collision with root package name */
    public HandlerThread f379488u;

    /* renamed from: v, reason: collision with root package name */
    public volatile long f379489v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f379490w;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f379491x;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f379492y;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f379493z;

    /* renamed from: k, reason: collision with root package name */
    public final String f379478k = "MicroMsg.MultiMediaImagePlayer@" + hashCode();

    /* renamed from: n, reason: collision with root package name */
    public String f379481n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f379482o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f379483p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f379484q = "";

    /* renamed from: s, reason: collision with root package name */
    public final b0 f379486s = new b0(new LayoutInfo(), new LayoutInfo(), new InputAnimation());

    public n() {
        o0 o0Var = p1.f293214a;
        this.C = y0.a(kotlinx.coroutines.internal.b0.f293133a);
        this.E = new m(this);
    }

    public static final void p(n nVar) {
        if (nVar.f379488u == null) {
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("MvMediaImagePlayer_FakePlayThread", -4);
            nVar.f379488u = handlerThreadA;
            handlerThreadA.start();
            HandlerThread handlerThread = nVar.f379488u;
            nVar.f379487t = new q3(handlerThread != null ? handlerThread.getLooper() : null);
        }
        boolean z16 = x8.f182599a;
        nVar.F = SystemClock.elapsedRealtime();
        q3 q3Var = nVar.f379487t;
        Runnable runnable = nVar.E;
        if (q3Var != null) {
            q3Var.removeCallbacks(runnable);
        }
        q3 q3Var2 = nVar.f379487t;
        if (q3Var2 != null) {
            q3Var2.postDelayed(runnable, 33L);
        }
    }

    @Override // v64.a
    public boolean a() {
        return this.f379491x;
    }

    @Override // v64.a
    public boolean b() {
        return this.f379485r != null;
    }

    @Override // v64.a
    public boolean c() {
        return this.f379492y;
    }

    @Override // v64.a
    public b d() {
        return b.f379455e;
    }

    @Override // v64.a
    public void e() {
        m2.j(this.f379478k, "pause", null);
        this.F = 0L;
        this.f379491x = false;
        q3 q3Var = this.f379487t;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        this.f379492y = false;
    }

    @Override // v64.a
    public void f() {
        m2.j(this.f379478k, "preloadMedia", null);
        q(null);
    }

    @Override // v64.a
    public void g() {
        m2.j(this.f379478k, "release", null);
        o();
        this.f379485r = null;
        this.f379493z = true;
    }

    @Override // v64.a
    public void h() {
        m2.j(this.f379478k, "resume, isPlaying:" + this.f379491x + ", isStarted:" + this.f379492y, null);
        if (this.f379491x) {
            return;
        }
        d dVar = new d(this, new j(this));
        if (this.f379485r == null) {
            q(new c(dVar));
        } else {
            dVar.invoke();
        }
    }

    @Override // v64.a
    public void i(long j16, di5.a aVar) {
        m2.j(this.f379478k, "seek:" + j16, null);
        e();
        this.f379489v = j16;
        n();
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // v64.a
    public void j(boolean z16) {
        m2.j(this.f379478k, "setLoop:" + z16, null);
        this.f379490w = z16;
    }

    @Override // v64.a
    public void l(long j16, long j17) {
        m2.j(this.f379478k, "setPlayRange:[" + j16 + ',' + j17 + ']', null);
        this.f379479l = j17 - j16;
    }

    @Override // v64.a
    public void m(int i16, int i17) {
        this.f379444a = i16;
        this.f379445b = i17;
        r();
    }

    @Override // v64.a
    public void n() {
        m2.j(this.f379478k, "start, isPlaying:" + this.f379491x + ", isStarted:" + this.f379492y, null);
        if (this.f379492y || this.f379491x) {
            return;
        }
        d dVar = new d(this, new k(this));
        if (this.f379485r == null) {
            q(new c(dVar));
        } else {
            dVar.invoke();
        }
        this.f379492y = true;
        this.A = false;
        this.B = false;
    }

    @Override // v64.a
    public void o() {
        m2.j(this.f379478k, "stop", null);
        this.f379491x = false;
        q3 q3Var = this.f379487t;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f379488u;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.f379488u = null;
        this.f379487t = null;
        this.f379492y = false;
        this.f379489v = 0L;
    }

    public final void q(di5.a aVar) {
        q2 q2Var = this.D;
        if (q2Var == null || !q2Var.a()) {
            this.D = kotlinx.coroutines.l.d(this.C, null, null, new i(this, aVar, null), 3, null);
            return;
        }
        m2.j(this.f379478k, "bitmap is loading, ignore this request", null);
        if (aVar != null) {
            kotlinx.coroutines.l.d(this.C, null, null, new g(q2Var, this, aVar, null), 3, null);
        }
    }

    public final void r() {
        b0 animation = this.f379486s;
        LayoutInfo layoutInfo = animation.f316899a;
        InputAnimation inputAnimation = animation.f316901c;
        layoutInfo.f201415b = this.f379444a / 2;
        layoutInfo.f201416c = this.f379445b / 2;
        layoutInfo.f201418e = 1;
        layoutInfo.f201417d = 1.0f;
        Bitmap bitmap = this.f379485r;
        r64.a aVar = this.f379480m;
        x64.f fVar = aVar instanceof x64.f ? (x64.f) aVar : null;
        if (bitmap == null || fVar == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = fVar.B;
        u64.c animationType = i16 < u64.c.values().length + (-1) ? u64.c.values()[i16] : u64.c.f370287d;
        inputAnimation.f201412b = this.f379446c;
        inputAnimation.f201413c = this.f379447d;
        int i17 = this.f379444a;
        int i18 = this.f379445b;
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(animationType, "animationType");
        int i19 = i17 / 2;
        LayoutInfo layoutInfo2 = animation.f316899a;
        layoutInfo2.f201415b = i19;
        int i26 = i18 / 2;
        layoutInfo2.f201416c = i26;
        layoutInfo2.f201418e = 1;
        layoutInfo2.f201417d = 1.0f;
        LayoutInfo layoutInfo3 = animation.f316900b;
        layoutInfo3.f201415b = i19;
        layoutInfo3.f201416c = i26;
        layoutInfo3.f201417d = 1.0f;
        float f16 = (i18 * 1.0f) / height;
        int i27 = width / 10;
        switch (animationType.ordinal()) {
            case 1:
                layoutInfo2.f201418e = 0;
                layoutInfo2.f201417d = f16;
                int i28 = width / 2;
                int i29 = i27 / 2;
                layoutInfo2.f201415b = i28 + i29;
                layoutInfo3.f201417d = f16;
                layoutInfo3.f201415b = i28 - i29;
                break;
            case 2:
                layoutInfo2.f201418e = 0;
                layoutInfo2.f201417d = f16;
                int i36 = width / 2;
                int i37 = i27 / 2;
                layoutInfo2.f201415b = i36 - i37;
                layoutInfo3.f201417d = f16;
                layoutInfo3.f201415b = i36 + i37;
                break;
            case 3:
                layoutInfo2.f201418e = 4;
                layoutInfo2.f201417d = 1.05f;
                layoutInfo3.f201417d = 1.0f;
                break;
            case 4:
                layoutInfo2.f201418e = 4;
                layoutInfo2.f201417d = 1.0f;
                layoutInfo3.f201417d = 1.05f;
                break;
            case 5:
                layoutInfo2.f201418e = 3;
                layoutInfo2.f201417d = 1.05f;
                layoutInfo3.f201417d = 1.0f;
                break;
            case 6:
                layoutInfo2.f201418e = 3;
                layoutInfo2.f201417d = 1.0f;
                layoutInfo3.f201417d = 1.05f;
                break;
        }
    }
}
