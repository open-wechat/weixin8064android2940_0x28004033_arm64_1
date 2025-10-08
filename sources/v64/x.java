package v64;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import y64.f0;

/* loaded from: classes14.dex */
public final class x extends a {

    /* renamed from: k, reason: collision with root package name */
    public final String f379507k = "MicroMsg.MultiMediaVideoPlayer@" + hashCode();

    /* renamed from: l, reason: collision with root package name */
    public final y64.v f379508l;

    /* renamed from: m, reason: collision with root package name */
    public long f379509m;

    /* renamed from: n, reason: collision with root package name */
    public long f379510n;

    /* renamed from: o, reason: collision with root package name */
    public int f379511o;

    /* renamed from: p, reason: collision with root package name */
    public int f379512p;

    /* renamed from: q, reason: collision with root package name */
    public int f379513q;

    /* renamed from: r, reason: collision with root package name */
    public long f379514r;

    /* renamed from: s, reason: collision with root package name */
    public volatile boolean f379515s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f379516t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f379517u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f379518v;

    /* renamed from: w, reason: collision with root package name */
    public long f379519w;

    public x() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y64.v vVar = new y64.v(context);
        this.f379508l = vVar;
        this.f379519w = -1L;
        vVar.I(new p(this), 33L);
        vVar.f432478u = new q(this);
        vVar.F(new t(this));
    }

    public static final void p(x xVar) {
        synchronized (xVar) {
            if (!xVar.f379515s) {
                m2.j(xVar.f379507k, "invokeOnPlayFinished", null);
                ah0.v.V(new u(xVar));
                xVar.f379515s = true;
            }
        }
    }

    public static final void q(x xVar) {
        synchronized (xVar) {
            if (!xVar.f379516t && xVar.f379511o > 0 && xVar.f379512p > 0) {
                ah0.v.V(new v(xVar));
                xVar.f379516t = true;
            }
        }
    }

    public static final void r(x xVar) {
        y64.c cVar = xVar.f379508l.f432460c;
        if (cVar == null) {
            return;
        }
        f0 f0Var = (f0) cVar;
        int propertyLong = (int) f0Var.getPropertyLong(205);
        xVar.f379513q = propertyLong;
        boolean z16 = propertyLong == 90 || propertyLong == 270;
        xVar.f379511o = z16 ? f0Var.getVideoHeight() : f0Var.getVideoWidth();
        xVar.f379512p = z16 ? f0Var.getVideoWidth() : f0Var.getVideoHeight();
        long propertyLong2 = f0Var.getPropertyLong(206);
        if (f0Var.getDurationMs() > 0) {
            xVar.f379514r = f0Var.getDurationMs();
        }
        m2.j(xVar.f379507k, "updateVideoSize, video size:[" + xVar.f379511o + ", " + xVar.f379512p + "], rotate:" + xVar.f379513q + ", videoFps:" + propertyLong2 + ", duration:" + xVar.f379514r, null);
    }

    @Override // v64.a
    public boolean a() {
        return this.f379508l.s();
    }

    @Override // v64.a
    public boolean b() {
        return this.f379516t;
    }

    @Override // v64.a
    public boolean c() {
        return this.f379517u;
    }

    @Override // v64.a
    public b d() {
        return b.f379456f;
    }

    @Override // v64.a
    public void e() {
        m2.j(this.f379507k, "pause", null);
        y64.b.h(this.f379508l, false, false, 3, null);
        this.f379517u = false;
    }

    @Override // v64.a
    public void f() {
        m2.j(this.f379507k, "preloadMedia", null);
        y64.v vVar = this.f379508l;
        vVar.f432468k = false;
        vVar.O();
    }

    @Override // v64.a
    public void g() {
        m2.j(this.f379507k, "release", null);
        y64.v vVar = this.f379508l;
        vVar.F(null);
        vVar.R();
        y64.b.i(vVar, null, 1, null);
        vVar.P();
        vVar.recycle();
    }

    @Override // v64.a
    public void h() {
        y64.v vVar = this.f379508l;
        vVar.f432468k = true;
        vVar.O();
        this.f379517u = true;
    }

    @Override // v64.a
    public void i(long j16, di5.a aVar) {
        m2.j(this.f379507k, "seek:" + j16, null);
        if (!this.f379516t) {
            this.f379519w = j16;
        }
        this.f379508l.z((int) j16, true, new w(this, j16, aVar));
    }

    @Override // v64.a
    public void j(boolean z16) {
        m2.j(this.f379507k, "setLoop:" + z16, null);
        this.f379518v = z16;
        this.f379508l.A(z16);
    }

    @Override // v64.a
    public void k(boolean z16) {
        this.f379508l.C(z16);
    }

    @Override // v64.a
    public void l(long j16, long j17) {
        m2.j(this.f379507k, "setPlayRange:[" + j16 + ',' + j17 + ']', null);
        this.f379509m = j16;
        this.f379510n = j17;
    }

    @Override // v64.a
    public void n() {
        m2.j(this.f379507k, "start", null);
        y64.v vVar = this.f379508l;
        vVar.f432468k = true;
        vVar.O();
        this.f379515s = false;
        this.f379516t = false;
        this.f379517u = true;
    }

    @Override // v64.a
    public void o() {
        m2.j(this.f379507k, "stop", null);
        this.f379508l.stop();
        this.f379517u = false;
    }
}
