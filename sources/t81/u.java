package t81;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class u {

    /* renamed from: a */
    public final ze.f f362325a;

    /* renamed from: b */
    public final x0 f362326b;

    /* renamed from: c */
    public final u81.g f362327c;

    /* renamed from: d */
    public final gi5.d f362328d;

    /* renamed from: e */
    public String f362329e;

    /* renamed from: f */
    public boolean f362330f;

    /* renamed from: g */
    public boolean f362331g;

    /* renamed from: h */
    public final gi5.d f362332h;

    /* renamed from: i */
    public final r f362333i;

    /* renamed from: j */
    public final t f362334j;

    /* renamed from: k */
    public final oh5.g f362335k;

    /* renamed from: m */
    public static final /* synthetic */ ki5.v[] f362324m = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(u.class, "isForeground", "isForeground()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(u.class, "isCastMediaPresent", "isCastMediaPresent()Z", 0))};

    /* renamed from: l */
    public static final j f362323l = new j(null);

    public u(kf.a eventHandler, ze.f invokeContext) {
        p5 pageView;
        kotlin.jvm.internal.o.g(eventHandler, "eventHandler");
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        this.f362325a = invokeContext;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = invokeContext.l();
        kotlin.jvm.internal.o.f(lVarL, "getComponent(...)");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE1 = null;
        this.f362326b = new x0(context, null);
        oh5.h.a(k.f362302d);
        u81.g gVar = (u81.g) bv4.n0.c(u81.g.class);
        this.f362327c = gVar;
        this.f362328d = new m(Boolean.TRUE, this);
        AppBrandRuntime appBrandRuntimeA = u81.h.a(invokeContext);
        if (gVar != null) {
            String str = appBrandRuntimeA.f70470m;
            kotlin.jvm.internal.o.f(str, "getAppId(...)");
            com.tencent.mm.plugin.appbrand.report.g1 g1Var = (com.tencent.mm.plugin.appbrand.report.g1) gVar;
            g1Var.f82779f = str;
            g3 g3VarD0 = appBrandRuntimeA.d0();
            if (g3VarD0 != null && (pageView = g3VarD0.getPageView()) != null) {
                strE1 = pageView.e1();
            }
            g1Var.f82780g = strE1 == null ? "" : strE1;
        }
        if (lVarL instanceof com.tencent.mm.plugin.appbrand.jsapi.t) {
            com.tencent.mm.plugin.appbrand.jsapi.t tVar = (com.tencent.mm.plugin.appbrand.jsapi.t) lVarL;
            tVar.A(new h(this));
            tVar.x(new i(this));
        }
        this.f362329e = "";
        this.f362332h = new n(Boolean.FALSE, this);
        this.f362333i = new r(this);
        this.f362334j = new t(this);
        this.f362335k = oh5.h.a(new p(this, eventHandler));
    }

    public final AppBrandRuntime a() {
        ze.f fVar = this.f362325a;
        if (!(fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).l();
        if (lVarL == null) {
            return null;
        }
        if (lVarL instanceof com.tencent.mm.plugin.appbrand.y) {
            return ((com.tencent.mm.plugin.appbrand.y) lVarL).getRuntime();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final u81.c1 b() {
        return (u81.c1) this.f362335k.getValue();
    }

    public final void c(boolean z16) {
        ((gi5.b) this.f362332h).d(this, f362324m[1], Boolean.valueOf(z16));
    }
}
