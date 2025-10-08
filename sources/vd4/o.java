package vd4;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f381060a;

    /* renamed from: b, reason: collision with root package name */
    public final int f381061b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.p f381062c;

    /* renamed from: d, reason: collision with root package name */
    public final String f381063d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f381064e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f381065f;

    /* renamed from: g, reason: collision with root package name */
    public q f381066g;

    /* renamed from: h, reason: collision with root package name */
    public q f381067h;

    /* renamed from: i, reason: collision with root package name */
    public q f381068i;

    /* renamed from: j, reason: collision with root package name */
    public q f381069j;

    /* renamed from: k, reason: collision with root package name */
    public um0.h f381070k;

    /* renamed from: l, reason: collision with root package name */
    public r1 f381071l;

    /* renamed from: m, reason: collision with root package name */
    public lm0.c f381072m;

    /* renamed from: n, reason: collision with root package name */
    public int f381073n;

    /* renamed from: o, reason: collision with root package name */
    public int f381074o;

    /* renamed from: p, reason: collision with root package name */
    public SurfaceTexture f381075p;

    /* renamed from: q, reason: collision with root package name */
    public Surface f381076q;

    /* renamed from: r, reason: collision with root package name */
    public final int f381077r;

    /* renamed from: s, reason: collision with root package name */
    public di5.q f381078s;

    public o(boolean z16, int i16, di5.p queueScope) {
        kotlin.jvm.internal.o.g(queueScope, "queueScope");
        this.f381060a = z16;
        this.f381061b = i16;
        this.f381062c = queueScope;
        this.f381063d = "MicroMsg.WindowSurfaceRenderer@" + hashCode();
        this.f381065f = new AtomicBoolean(false);
        this.f381064e = false;
        this.f381077r = !z16 ? 1 : 0;
    }

    public static /* synthetic */ void c(o oVar, di5.l lVar, c0 c0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkInit");
        }
        if ((i16 & 1) != 0) {
            lVar = null;
        }
        if ((i16 & 2) != 0) {
            c0Var = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        oVar.b(lVar, c0Var, z16);
    }

    public static void k(o oVar, q qVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopRender");
        }
        if ((i16 & 1) != 0) {
            qVar = null;
        }
        oVar.getClass();
        m2.o(oVar.f381063d, "stopRender, surface:" + qVar, new Object[0]);
        if (kotlin.jvm.internal.o.b(qVar, oVar.f381066g) || kotlin.jvm.internal.o.b(qVar, oVar.f381067h) || qVar == null) {
            oVar.d(new n(oVar));
        }
    }

    public final void a(q qVar, int i16) {
        String str = this.f381063d;
        if (qVar == null) {
            m2.e(str, "add a null surface", null);
            return;
        }
        m2.o(str, "add render surface renderSide " + i16 + " and :" + qVar, new Object[0]);
        if (i16 == 0) {
            this.f381066g = qVar;
        } else {
            this.f381067h = qVar;
        }
    }

    public abstract void b(di5.l lVar, c0 c0Var, boolean z16);

    public abstract void d(di5.a aVar);

    public void e() {
        String str = this.f381063d;
        m2.j(str, "onSurfaceTextureDestroyed", null);
        if (!this.f381065f.compareAndSet(false, true)) {
            m2.e(str, "release already release", null);
            return;
        }
        m2.j(str, "continue release " + this.f381061b, null);
        d(new j(this));
    }

    public void f() {
    }

    public final void g(q qVar, int i16) {
        m2.o(this.f381063d, "remove render surface :" + qVar, new Object[0]);
        this.f381062c.invoke(this.f381060a ? "CAMERA" : "DECODE", new k(new l(qVar, this, i16)));
    }

    public abstract void h();

    public final void i(lm0.c texture) {
        kotlin.jvm.internal.o.g(texture, "texture");
        if (this.f381064e) {
            r1 r1Var = this.f381071l;
            if (r1Var != null) {
                r1Var.D = texture;
                r1Var.C = texture.f298746e;
            }
            h();
        }
    }

    public final void j() {
        m2.o(this.f381063d, "startRender", new Object[0]);
        this.f381064e = true;
    }

    public void l(Size renderSize) {
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        this.f381073n = renderSize.getWidth();
        this.f381074o = renderSize.getHeight();
        r1 r1Var = this.f381071l;
        if (r1Var != null) {
            r1Var.w(renderSize.getWidth(), renderSize.getHeight());
        }
    }
}
