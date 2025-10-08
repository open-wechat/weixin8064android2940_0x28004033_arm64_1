package vb1;

import android.util.Log;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.WAMagicBrushFrameLaunchParams;
import com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.g0;
import com.tencent.mm.plugin.appbrand.page.o5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes8.dex */
public final class y extends ub1.f {

    /* renamed from: c */
    public final WAMagicBrushFrameLaunchParams f380783c;

    /* renamed from: d */
    public final String f380784d;

    /* renamed from: e */
    public final String f380785e;

    /* renamed from: f */
    public final String f380786f;

    /* renamed from: g */
    public final int f380787g;

    /* renamed from: h */
    public AppBrandSysConfigWC f380788h;

    /* renamed from: i */
    public ub1.c f380789i;

    /* renamed from: j */
    public h f380790j;

    /* renamed from: k */
    public b0 f380791k;

    /* renamed from: l */
    public t f380792l;

    /* renamed from: m */
    public o5 f380793m;

    /* renamed from: n */
    public final oh5.g f380794n;

    /* renamed from: o */
    public final oh5.g f380795o;

    /* renamed from: p */
    public final x0 f380796p;

    public y(WAMagicBrushFrameLaunchParams launchParams) {
        kotlin.jvm.internal.o.g(launchParams, "launchParams");
        this.f380783c = launchParams;
        String str = "MicroMsg.WAMagicBrushFrameRuntime(" + launchParams.f79381i + ':' + hashCode() + ')';
        this.f380784d = str;
        this.f380787g = launchParams.f79371f;
        this.f380794n = oh5.h.a(new u(this));
        this.f380795o = oh5.h.a(new x(this));
        String str2 = launchParams.f79369d;
        if (!(str2 == null || str2.length() == 0)) {
            String username = launchParams.f79369d;
            kotlin.jvm.internal.o.f(username, "username");
            this.f380785e = username;
        }
        String str3 = launchParams.f79370e;
        if (!(str3 == null || str3.length() == 0)) {
            String appId = launchParams.f79370e;
            kotlin.jvm.internal.o.f(appId, "appId");
            this.f380786f = appId;
        }
        m2.j(str, "<init>", null);
        this.f380796p = y0.b();
    }

    public static final void a(y yVar, ub1.g to5) {
        yVar.getClass();
        kotlin.jvm.internal.o.g(to5, "to");
        if (yVar.f371807a == to5) {
            return;
        }
        ub1.g gVar = yVar.f371807a;
        gVar.getClass();
        ub1.g gVar2 = ub1.g.DESTROYED;
        if (!((gVar2 == gVar || ub1.g.CREATED == to5 || (to5.ordinal() < gVar.ordinal() && (ub1.g.PAUSED != gVar || ub1.g.RESUMED != to5))) ? false : true)) {
            throw new IllegalStateException(yVar.f371807a + " can't transit to " + to5);
        }
        ub1.g from = yVar.f371807a;
        yVar.f371807a = to5;
        Iterator it = yVar.f371808b.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            ub1.d dVar = (ub1.d) it.next();
            ub1.g ev5 = yVar.f371807a;
            g0 g0Var = (g0) dVar;
            g0Var.getClass();
            kotlin.jvm.internal.o.g(ev5, "ev");
            if (ev5 == ub1.g.INITIALIZED) {
                g0Var.f79411a.invoke();
                y yVar2 = g0Var.f79412b;
                yVar2.getClass();
                yVar2.f371808b.remove(g0Var);
            }
        }
        kotlin.jvm.internal.o.g(from, "from");
        m2.j(yVar.f380784d, "handleLifecycleEventChanged " + from + " -> " + to5, null);
        if (gVar2 == to5) {
            t tVar = yVar.f380792l;
            if (tVar != null) {
                if (tVar == null) {
                    kotlin.jvm.internal.o.o("pkgReader");
                    throw null;
                }
                tVar.f380778b.close();
            }
            if (yVar.f380790j != null) {
                ia1.t tVar2 = ia1.s.f268854a;
                h hVarD = yVar.d();
                ia1.z zVar = (ia1.z) tVar2.f268857a;
                zVar.getClass();
                ia1.w wVar = (ia1.w) zVar.f268900b.remove(ia1.a0.a(hVarD));
                if (wVar != null) {
                    wVar.release();
                }
            }
        }
        if (gVar2 == yVar.f371807a) {
            yVar.f371808b.clear();
        }
    }

    public void b() {
        m2.j(this.f380784d, "finish " + Log.getStackTraceString(new Throwable()), null);
        ah0.v.V(new v(this));
        y0.e(this.f380796p, null, 1, null);
    }

    public String c() {
        String str = this.f380786f;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("appId");
        throw null;
    }

    public final h d() {
        h hVar = this.f380790j;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.o.o("jsapiInvokeComponent");
        throw null;
    }

    public final AppBrandSysConfigWC e() {
        AppBrandSysConfigWC appBrandSysConfigWC = this.f380788h;
        if (appBrandSysConfigWC != null) {
            return appBrandSysConfigWC;
        }
        kotlin.jvm.internal.o.o("sysConfig");
        throw null;
    }
}
