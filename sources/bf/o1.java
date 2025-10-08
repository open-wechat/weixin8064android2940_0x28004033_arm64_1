package bf;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class o1 extends nb1.c implements f, j {

    /* renamed from: u */
    public static final /* synthetic */ ki5.v[] f14954u = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(o1.class, "_castState", "get_castState()Lcom/tencent/luggage/xweb_ext/extendplugin/component/cast/CastState;", 0))};

    /* renamed from: d */
    public final int f14955d;

    /* renamed from: e */
    public final ze.f f14956e;

    /* renamed from: f */
    public final d2 f14957f;

    /* renamed from: g */
    public final AppBrandRuntime f14958g;

    /* renamed from: h */
    public String f14959h;

    /* renamed from: i */
    public final gi5.d f14960i;

    /* renamed from: m */
    public boolean f14961m;

    /* renamed from: n */
    public final oh5.g f14962n;

    /* renamed from: o */
    public final h f14963o;

    /* renamed from: p */
    public final l f14964p;

    /* renamed from: q */
    public boolean f14965q;

    /* renamed from: r */
    public final l1 f14966r;

    /* renamed from: s */
    public final n1 f14967s;

    /* renamed from: t */
    public final f1 f14968t;

    public o1(int i16, ze.f invokeContext, d2 mediaType, g eventHandlerFactory, k reportHandlerFactory) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        kotlin.jvm.internal.o.g(eventHandlerFactory, "eventHandlerFactory");
        kotlin.jvm.internal.o.g(reportHandlerFactory, "reportHandlerFactory");
        this.f14955d = i16;
        this.f14956e = invokeContext;
        this.f14957f = mediaType;
        kotlin.jvm.internal.o.f(invokeContext.a().optString("data"), "optString(...)");
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = invokeContext.l();
        com.tencent.mm.plugin.appbrand.y yVar = lVarL instanceof com.tencent.mm.plugin.appbrand.y ? (com.tencent.mm.plugin.appbrand.y) lVarL : null;
        this.f14958g = yVar != null ? yVar.getRuntime() : null;
        this.f14959h = "";
        this.f14960i = new j1(b.f14854d, this);
        this.f14962n = oh5.h.a(new h1(this));
        this.f14963o = new n81.h(this, null);
        this.f14964p = reportHandlerFactory.a(this);
        this.f14966r = new l1(this);
        this.f14967s = new n1(this);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f14968t = new f1(context, null);
        m2.j("MicroMsg.MediaCastHandler", "<init>", null);
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL2 = invokeContext.l();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = lVarL2 instanceof com.tencent.mm.plugin.appbrand.jsapi.t ? (com.tencent.mm.plugin.appbrand.jsapi.t) lVarL2 : null;
        if (tVar != null) {
            tVar.A(new d1(this));
            tVar.x(new e1(this));
        }
    }

    @Override // bf.j
    public void a() {
        m2.j("MicroMsg.MediaCastHandler", "onError", null);
        ((n81.h) this.f14963o).a();
    }

    @Override // bf.j
    public void b() {
        m2.j("MicroMsg.MediaCastHandler", "onEnd", null);
        ((n81.h) this.f14963o).b();
    }

    @Override // bf.j
    public void c(int i16) {
        this.f14963o.getClass();
    }

    @Override // bf.j
    public void g() {
        m2.j("MicroMsg.MediaCastHandler", "onPlay", null);
        ((n81.h) this.f14963o).g();
    }

    @Override // bf.j
    public void h(boolean z16) {
        m2.j("MicroMsg.MediaCastHandler", "onCastStartResult, success: " + z16, null);
        ((n81.h) this.f14963o).h(z16);
    }

    @Override // bf.j
    public void i() {
        m2.j("MicroMsg.MediaCastHandler", "onCastInterruptUnexpectedly", null);
        ((n81.h) this.f14963o).i();
    }

    @Override // bf.j
    public void j(boolean z16) {
        m2.j("MicroMsg.MediaCastHandler", "onCastDeviceSelectResult, success: " + z16, null);
        ((n81.h) this.f14963o).j(z16);
        if (z16) {
            s(b.f14856f);
        }
    }

    @Override // bf.j
    public void l(int i16, int i17) {
        this.f14963o.getClass();
    }

    @Override // bf.j
    public void m() {
        m2.j("MicroMsg.MediaCastHandler", "onWaiting", null);
        ((n81.h) this.f14963o).m();
    }

    @Override // nb1.c
    public void o() {
        m2.j("MicroMsg.MediaCastHandler", "onEnterFullscreen", null);
        this.f14961m = true;
    }

    @Override // bf.j
    public void onPause() {
        m2.j("MicroMsg.MediaCastHandler", "onPause", null);
        ((n81.h) this.f14963o).onPause();
    }

    @Override // nb1.c
    public void p() {
        m2.j("MicroMsg.MediaCastHandler", "onExitFullscreen", null);
        this.f14961m = false;
    }

    public final o0 q() {
        return (o0) ((oh5.n) this.f14962n).getValue();
    }

    public final b r() {
        return (b) ((gi5.b) this.f14960i).a(this, f14954u[0]);
    }

    public final void s(b bVar) {
        ((gi5.b) this.f14960i).d(this, f14954u[0], bVar);
    }
}
