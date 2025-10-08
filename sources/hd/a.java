package hd;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import bv4.n0;
import com.eclipsesource.mmv8.V8;
import com.tencent.luggage.sdk.jsapi.component.service.m1;
import com.tencent.luggage.sdk.jsapi.component.service.r1;
import com.tencent.luggage.sdk.jsapi.component.service.s1;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.luggage.sdk.jsapi.component.service.z;
import com.tencent.luggage.sdk.jsapi.component.webaudio.WxAudioNativeInstallHelper;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.debugger.g1;
import com.tencent.mm.plugin.appbrand.ff;
import com.tencent.mm.plugin.appbrand.jsapi.w1;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.j0;
import com.tencent.mm.plugin.appbrand.jsruntime.w;
import com.tencent.mm.plugin.appbrand.jsruntime.y;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.zc;
import com.tencent.mm.plugin.appbrand.utils.d3;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.plugin.appbrand.utils.i3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import eo.d0;
import fk.k1;
import fk.q0;
import fk.z0;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.chromium.base.BaseSwitches;
import org.chromium.net.impl.CronetLibraryLoader;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr6;
import xd.a0;
import xd.g0;
import xd.m0;
import xd.v;
import xd.x0;

/* loaded from: classes8.dex */
public class a extends z implements p {
    public xd.g A;
    public WxAudioNativeInstallHelper B;
    public final ConcurrentHashMap C;
    public fd.t D;
    public CronetLogic.CronetTaskNetworkStateCallback E;
    public int F;

    /* renamed from: r */
    public volatile boolean f260562r;

    /* renamed from: s */
    public boolean f260563s;

    /* renamed from: t */
    public g1 f260564t;

    /* renamed from: u */
    public m1 f260565u;

    /* renamed from: v */
    public bd.b f260566v;

    /* renamed from: w */
    public m0 f260567w;

    /* renamed from: x */
    public g0 f260568x;

    /* renamed from: y */
    public xd.z f260569y;

    /* renamed from: z */
    public x0 f260570z;

    public a(x xVar) {
        super(xVar);
        this.f260562r = false;
        this.f260563s = false;
        this.f260564t = null;
        this.f260566v = null;
        this.C = new ConcurrentHashMap();
        this.D = null;
        this.E = null;
        this.F = 0;
        G(p.class, this);
        J0();
    }

    public String A0() {
        return null;
    }

    public String B0() {
        return zc1.h.e("wxa_library/android.js") + zc1.h.e("wxa_library/shared_buffer.js") + zc1.h.e("wxa_library/lazy_load.js") + zc1.h.e("wxa_library/puppet_wrapper.js") + zc1.h.e("wxa_library/NativeGlobal-WAGame.js");
    }

    public fd.t C0() {
        if (this.D == null) {
            synchronized (this) {
                if (this.D == null) {
                    this.D = new fd.t();
                }
            }
        }
        return this.D;
    }

    public u D0(x xVar, j0 j0Var) {
        return new u(xVar, j0Var);
    }

    public int E0() {
        return 0;
    }

    public boolean F0() {
        return true;
    }

    public void G0(boolean z16, String str, k1 k1Var) {
    }

    public void H0(String str, String str2) {
    }

    public void I0(int i16) {
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void J() {
        super.J();
        if (Q() != null && Q().N1()) {
            e3.f(((x) F()).getF139120e());
        }
        bd.b bVar = this.f260566v;
        if (bVar != null) {
            m2.j("MicroMsg.MagicBrush", "destroy", null);
            ((y) bVar.f14189b.r0(y.class)).r(bVar.f14192e);
        }
        m0 m0Var = this.f260567w;
        if (m0Var != null) {
            m0Var.b(((x) F()).getF139120e());
        }
        g0 g0Var = this.f260568x;
        if (g0Var != null) {
            g0Var.b(((x) F()).getF139120e());
        }
        xd.z zVar = this.f260569y;
        if (zVar != null) {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            m2.j("Luggage.LockStepNativeInstallHelper", "destroyLockStepBinding", null);
            if (f139120e == null) {
                m2.e("Luggage.LockStepNativeInstallHelper", "destroyLockStepBinding jsruntime is null", null);
            } else {
                ((y) f139120e.r0(y.class)).r(zVar.f422600d);
            }
        }
        x0 x0Var = this.f260570z;
        if (x0Var != null) {
            x0Var.b(((x) F()).getF139120e());
        }
        xd.g gVar = this.A;
        if (gVar != null) {
            com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime = ((x) F()).getF139120e();
            kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
            com.tencent.mm.plugin.appbrand.jsruntime.u uVarR0 = jsRuntime.r0(y.class);
            kotlin.jvm.internal.o.f(uVarR0, "getAddon(...)");
            ((y) uVarR0).j0(new xd.d(gVar));
        }
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = this.B;
        if (wxAudioNativeInstallHelper != null) {
            wxAudioNativeInstallHelper.destroyWxAudioBinding(((x) F()).getF139120e());
        }
        CronetLogic.CronetTaskNetworkStateCallback cronetTaskNetworkStateCallback = this.E;
        if (cronetTaskNetworkStateCallback != null) {
            CronetLogic.removeCronetTaskNetworkStateCallback(cronetTaskNetworkStateCallback);
        }
        if (Q() == null || !Q().y1()) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e2 = ((x) F()).getF139120e();
        final com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) F();
        List<com.tencent.mm.plugin.appbrand.jsruntime.r> listI0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) ((j0) f139120e2.r0(j0.class))).I0(true);
        LinkedList linkedList = (LinkedList) listI0;
        m2.j("Luggage.AppBrandGameServiceLogicImp", "post report coverage task for appId:%s, contexts.size:%d", M(), Integer.valueOf(linkedList.size()));
        final CountDownLatch countDownLatch = new CountDownLatch(linkedList.size());
        for (final com.tencent.mm.plugin.appbrand.jsruntime.r rVar : listI0) {
            try {
                ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVar).evaluateJavascript("\n        ;(function() {\n            let data = (globalThis || {}).__coverage__ || new Function(\"return this\")().__coverage__;\n            if (typeof data === 'string' || typeof data === 'undefined') {\n                return data;\n            } else {\n                return JSON.stringify(data);\n            }\n        })();\n    ", new ValueCallback() { // from class: hd.a$$a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        w1.a(yVar, rVar, (String) obj);
                        countDownLatch.countDown();
                    }
                });
            } catch (Exception e16) {
                m2.e("Luggage.AppBrandGameServiceLogicImp", "post report coverage task for appId:%s latch await failed:%s", M(), e16);
            } finally {
                m2.j("Luggage.AppBrandGameServiceLogicImp", "post report coverage task for appId:%s latch await end", M());
            }
        }
        countDownLatch.await(3L, TimeUnit.SECONDS);
    }

    public void J0() {
        new dd.k().b();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "createJsRuntime", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarV0 = v0(A0(), null);
        u uVarD0 = D0((x) F(), (j0) tVarV0.r0(j0.class));
        tVarV0.setJsExceptionHandler(new b(this));
        uVarD0.getClass();
        tVarV0.addJavascriptInterface(uVarD0, "WeixinJSContext");
        d3.b(tVarV0, null, "(function(global) {\n    let loadJsFilesWithOptions = global.WeixinJSContext.loadJsFilesWithOptions\n    global.WeixinJSContext.loadJsFiles = function(contextId, paths, options) {\n        if (!options) {\n            options = '{}'\n        } else if (typeof options !== 'string') {\n            options = JSON.stringify(options)\n        }\n        loadJsFilesWithOptions(contextId, paths, options)\n    }\n})(this);", new s(uVarD0));
        d3.b(tVarV0, null, String.format(";(function(){let interface = %s;let alloc = interface.alloc;let allocNativeGlobal = interface.allocNativeGlobal;interface.alloc = function(injectNativeGlobal) {if(injectNativeGlobal){return allocNativeGlobal();}else{return alloc();}}})();", "WeixinJSContext"), new t(uVarD0));
        uVarD0.u();
        m2.j("Luggage.AppBrandGameServiceLogicImp", "[damonlei] createJsRuntime cost [%d]ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return tVarV0;
    }

    public final void K0() {
        f0 f0Var;
        try {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            if (f139120e == null || (f0Var = (f0) f139120e.r0(f0.class)) == null) {
                return;
            }
            f0Var.E(-8);
        } catch (Throwable th6) {
            m2.n("Luggage.AppBrandGameServiceLogicImp", th6, "[CAPTURED CRASH]", new Object[0]);
        }
    }

    public boolean L0() {
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void U() {
        if (((x) F()).getRuntime() == null || !((x) F()).getRuntime().N1()) {
            return;
        }
        x3.h(new k(this));
        V8.setBreakOnStart(Boolean.FALSE);
        w wVar = (w) ((x) F()).getF139120e().r0(w.class);
        if (wVar != null) {
            q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0();
            q0VarX0.getClass();
            ((fk.a) q0VarX0.f230072b).h(new z0(q0VarX0, "xdebug", true), false);
        }
        if (((x) F()).A) {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            ((x) F()).getClass();
            e3.e(f139120e, "https://usr/");
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean a0() {
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean b0(String str, JSONObject jSONObject) {
        if ("Image".equals(str) || "OffscreenCanvas".equals(str) || "MediaToolKit".equals(str) || "Profiler".equals(str)) {
            return true;
        }
        boolean zEquals = "Box2D".equals(str);
        r1 r1Var = s1.f29035a;
        if (zEquals) {
            if (!(kotlin.jvm.internal.o.b("FLAVOR_RED", com.tencent.mm.sdk.platformtools.z.f182636u.a("FEATURE_ID")) || r1Var.b("libmmbox2d_v8_13_2", 10000L, "ilinkres_ae0cf48a"))) {
                m2.e("Luggage.AppBrandGameServiceLogicImp", "libmmbox2d.so download fail", null);
                return false;
            }
            MagicBrush magicBrushY = y();
            int i16 = MagicBrush.f30025p;
            magicBrushY.t("mmbox2d");
            return true;
        }
        if (!"Phys3D".equals(str)) {
            return super.b0(str, jSONObject);
        }
        if (!(kotlin.jvm.internal.o.b("FLAVOR_RED", com.tencent.mm.sdk.platformtools.z.f182636u.a("FEATURE_ID")) || r1Var.b("libmmphysx_v8_13_2", 10000L, "ilinkres_ae0cf48a"))) {
            m2.e("Luggage.AppBrandGameServiceLogicImp", "libmmphysx.so download fail", null);
            return false;
        }
        MagicBrush magicBrushY2 = y();
        int i17 = MagicBrush.f30025p;
        magicBrushY2.t("mmphysx");
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void e0() throws JSONException {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "WAGameAppServiceWC.init", null);
        this.f260562r = true;
        m2.j("Luggage.AppBrandGameServiceLogicImp", "WAGameAppServiceWC.initImpl mServiceReady = [%b], isRunning[%b]", Boolean.valueOf(this.f260562r), Boolean.valueOf(((x) F()).isRunning()));
        if (this.f260562r && ((x) F()).isRunning()) {
            try {
                m2.j("Luggage.AppBrandGameServiceLogicImp", "WAGameAppServiceWC.initImpl start", null);
                if (!this.f260563s) {
                    ((x) F()).getF139120e().evaluateJavascript(zc1.h.e("wxa_library/android.js"), null);
                }
                ((x) F()).u0();
                y0();
                ((x) F()).p(new i(this));
            } catch (NullPointerException e16) {
                if (((x) F()).isRunning()) {
                    throw e16;
                }
            }
        }
    }

    @Override // hd.q
    public int g() {
        return this.F;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void g0() {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "start preload", null);
        w0();
        ((x) F()).M();
        y0();
        m2.j("Luggage.AppBrandGameServiceLogicImp", "WAGameAppService preloaded.", null);
    }

    @Override // da1.r
    public final boolean h(String str) {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "hy: do nothing in game service when called from modularizing helper", null);
        return false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void h0() {
        f0 f0Var;
        super.h0();
        try {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            if (f139120e == null || (f0Var = (f0) f139120e.r0(f0.class)) == null) {
                return;
            }
            f0Var.E(10);
        } catch (Throwable th6) {
            m2.n("Luggage.AppBrandGameServiceLogicImp", th6, "[CAPTURED CRASH]", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public void i(String str) {
        kr6 kr6Var = new kr6();
        kr6Var.f403401e = ((c0) ((x) F())).l0().getComponentId();
        kr6Var.f403400d = str;
        this.f260564t.Z(kr6Var, "domEvent");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void i0() {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "onRuntimeResume", null);
        super.i0();
        K0();
        g1 g1Var = this.f260564t;
        if (g1Var != null) {
            g1Var.f73331m.bringToFront();
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void j0(int i16, long j16, long j17, long j18) {
        super.j0(i16, j16, j17, j18);
        ConcurrentHashMap concurrentHashMap = this.C;
        if (concurrentHashMap.containsKey(Integer.valueOf(i16))) {
            throw new RuntimeException("workerId already exists");
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarT = T(i16);
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = new WxAudioNativeInstallHelper(true);
        wxAudioNativeInstallHelper.createWxAudioBinding(tVarT, F());
        wxAudioNativeInstallHelper.initConfigWXAudio(tVarT, (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        wxAudioNativeInstallHelper.listenLifeCycle(F());
        concurrentHashMap.put(Integer.valueOf(i16), wxAudioNativeInstallHelper);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void k0(int i16) {
        ConcurrentHashMap concurrentHashMap = this.C;
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = (WxAudioNativeInstallHelper) concurrentHashMap.get(Integer.valueOf(i16));
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarT = T(i16);
        if (wxAudioNativeInstallHelper != null) {
            wxAudioNativeInstallHelper.destroyWxAudioBinding(tVarT);
        }
        concurrentHashMap.remove(Integer.valueOf(i16));
        super.k0(i16);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void l0() {
        super.l0();
        bd.b bVar = this.f260566v;
        if (bVar != null) {
            bVar.getClass();
            m2.j("MicroMsg.MagicBrush", "awaitDestroyDone", null);
            if (!bVar.f14192e.a(5000L)) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
        }
        g1 g1Var = this.f260564t;
        if (g1Var != null) {
            g1Var.destroy();
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void m0() {
        super.m0();
        m0 m0Var = new m0();
        this.f260567w = m0Var;
        m0Var.a(((x) F()).getF139120e(), F());
        g0 g0Var = new g0();
        this.f260568x = g0Var;
        g0Var.a(((x) F()).getF139120e(), F());
        xd.z zVar = new xd.z();
        this.f260569y = zVar;
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
        F();
        m2.j("Luggage.LockStepNativeInstallHelper", "createLockStepBinding", null);
        if (f139120e == null) {
            m2.e("Luggage.LockStepNativeInstallHelper", "createLockStepBinding jsruntime is null", null);
        } else {
            zVar.f422598b = String.valueOf(1004);
            sd0.c.f354813a.loadLibrary("mmlockstep");
            f0 f0Var = (f0) f139120e.r0(f0.class);
            if (f0Var == null) {
                m2.e("Luggage.LockStepNativeInstallHelper", "createLockStepBinding jsThreadHandler is null", null);
            } else {
                a0 a0Var = (a0) n0.c(a0.class);
                if (a0Var != null) {
                    boolean zAa = ((u51.g0) a0Var).aa();
                    zVar.f422599c = zAa;
                    m2.j("Luggage.LockStepNativeInstallHelper", "createLockStepBinding xLibUVSwitch:%b ", Boolean.valueOf(zAa));
                }
                f0Var.post(new v(zVar, f139120e, new xd.t(zVar, new WeakReference(f0Var)), new xd.u(zVar)));
            }
        }
        if (F0()) {
            xd.g gVar = new xd.g();
            this.A = gVar;
            com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime = ((x) F()).getF139120e();
            kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
            jd1.b.a(a3.f181960a);
            ((f0) jsRuntime.r0(f0.class)).v0(new xd.e(jsRuntime, gVar));
        } else {
            x0 x0Var = new x0();
            this.f260570z = x0Var;
            x0Var.a(((x) F()).getF139120e(), F(), 1);
        }
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = new WxAudioNativeInstallHelper(true);
        this.B = wxAudioNativeInstallHelper;
        wxAudioNativeInstallHelper.createWxAudioBinding(((x) F()).getF139120e(), F());
        if (Q() == null || !Q().N1()) {
            return;
        }
        m2.j("Luggage.AppBrandGameServiceLogicImp", "add MPRemoteDebugJSContextInterface", null);
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e2 = ((x) F()).getF139120e();
        m1 m1Var = new m1((x) F());
        this.f260565u = m1Var;
        f139120e2.addJavascriptInterface(m1Var, "DebuggerConnection");
        g1 g1Var = this.f260564t;
        if (g1Var != null) {
            this.f260565u.f28985a = g1Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(org.json.JSONObject r14) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hd.a.n0(org.json.JSONObject):void");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void o0(AppBrandRuntime runtime) {
        super.o0(runtime);
        w0();
        bd.b bVar = this.f260566v;
        if (bVar != null) {
            bVar.getClass();
            kotlin.jvm.internal.o.g(runtime, "runtime");
            bVar.b(runtime);
            int i16 = MBRuntime.f30016i;
        }
        x0 x0Var = this.f260570z;
        if (x0Var != null) {
            x0Var.c(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        }
        xd.g gVar = this.A;
        if (gVar != null) {
            gVar.a(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        }
        xd.z zVar = this.f260569y;
        if (zVar != null) {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            com.tencent.mm.plugin.appbrand.jsapi.l lVarF = F();
            zVar.getClass();
            m2.j("Luggage.LockStepNativeInstallHelper", "initConfigLockStep", null);
            if (f139120e == null) {
                m2.e("Luggage.LockStepNativeInstallHelper", "initConfigLockStep jsruntime is null", null);
            } else {
                f0 f0Var = (f0) f139120e.r0(f0.class);
                if (f0Var == null) {
                    m2.e("Luggage.LockStepNativeInstallHelper", "initConfigLockStep jsThreadHandler is null", null);
                } else {
                    f0Var.post(new xd.w(zVar, lVarF));
                }
            }
        }
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = this.B;
        if (wxAudioNativeInstallHelper != null) {
            wxAudioNativeInstallHelper.initConfigWXAudio(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        }
        K0();
        runtime.W0(zc.class, new nd.a(runtime));
        MagicBrush magicBrushY = y();
        magicBrushY.f30029m.addSurfaceListenerForAllViews(new d(this));
        this.B.listenLifeCycle(F());
        this.E = new e(this);
        d0.o(CronetLibraryLoader.libraryName());
        CronetLogic.addCronetTaskNetworkStateCallback(this.E);
        CronetLogic.setGoodNetNotifyInterval(qy1.d.g().i("clicfg_android_cronet_weak_net_notify_interval", 5000, true, true));
    }

    @Override // hd.q
    public void t(int i16) {
        this.F = i16;
    }

    public void u0(com.tencent.mm.plugin.appbrand.profile.b bVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public String v() throws JSONException {
        JSONObject jSONObjectK0 = ((x) F()).k0();
        return String.format("var __wxConfig = %s;\nvar __wxIndexPage = \"%s\"", jSONObjectK0.toString(), ((x) F()).getRuntime().P().I);
    }

    public com.tencent.mm.plugin.appbrand.jsruntime.t v0(String str, byte[] bArr) {
        IJSRuntime$Config iJSRuntime$Config = new IJSRuntime$Config(str, bArr);
        iJSRuntime$Config.f51296g = true;
        iJSRuntime$Config.f51295f = "1";
        iJSRuntime$Config.f51298i = true;
        iJSRuntime$Config.f51303n = new WeakReference((com.tencent.mm.plugin.appbrand.jsapi.m) F());
        return new com.tencent.mm.plugin.appbrand.jsruntime.f(iJSRuntime$Config);
    }

    public final void w0() {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f260566v != null);
        m2.j("Luggage.AppBrandGameServiceLogicImp", "setup magicbrush. loaded?[%b]", objArr);
        if (this.f260566v != null) {
            return;
        }
        ((x) F()).N();
        bd.b bVarX0 = x0(L0());
        this.f260566v = bVarX0;
        bVarX0.a();
        m mVar = new m(this, null);
        MagicBrush magicBrush = this.f260566v.f14190c;
        kotlin.jvm.internal.o.d(magicBrush);
        magicBrush.f30028l.a(mVar);
        MagicBrush magicBrush2 = this.f260566v.f14190c;
        kotlin.jvm.internal.o.d(magicBrush2);
        magicBrush2.f30027k.a(mVar);
        MagicBrush magicBrush3 = this.f260566v.f14190c;
        kotlin.jvm.internal.o.d(magicBrush3);
        magicBrush3.f30029m.addListener(new g(this));
        h hVar = new h(this);
        hg.d.f261298b = hVar;
        w7.c.f389485a = new hg.b(hVar);
    }

    public bd.b x0(boolean z16) {
        return new f(this, ((x) F()).getF139119d(), ((x) F()).getF139120e(), z16);
    }

    @Override // hd.q
    public MagicBrush y() {
        MagicBrush magicBrush = this.f260566v.f14190c;
        kotlin.jvm.internal.o.d(magicBrush);
        return magicBrush;
    }

    public final void y0() {
        String str;
        if (this.f260563s) {
            return;
        }
        this.f260563s = true;
        m2.j("Luggage.AppBrandGameServiceLogicImp", "Inject WAGame to MainContext", null);
        d3.b(((x) F()).getF139120e(), null, B0(), new j(this));
        l lVarZ0 = z0();
        ff.b((com.tencent.mm.plugin.appbrand.y) F(), ((x) F()).getF139120e());
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(778L, 13L, 1L, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zA0 = ((x) F()).a0();
        String str2 = lVarZ0.f260590b;
        int length = str2 == null ? 0 : str2.length();
        ge.n runtime = ((x) F()).getRuntime();
        i3 i3Var = i3.LIB;
        if (runtime == null || !((x) F()).getRuntime().N1()) {
            t8 t8Var = (t8) F();
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            String str3 = lVarZ0.f260589a;
            String str4 = lVarZ0.f260591c;
            String str5 = lVarZ0.f260592d;
            int iE0 = E0();
            String str6 = lVarZ0.f260590b;
            e3.h(t8Var, f139120e, str3, str4, str5, iE0, str6, i3Var, new c(this, lVarZ0.f260589a, str6, jCurrentTimeMillis, length, zA0));
            return;
        }
        String strN = ((x) F()).z().n("WAServiceRemoteDebug.js");
        if (TextUtils.isEmpty(strN)) {
            str = "";
        } else {
            str = strN + ";";
        }
        lVarZ0.f260590b = str + ";(function(global) { var protectedConsole = global.console; Object.defineProperty(global, 'console', { get() { return protectedConsole; }, set() { } }); })(this);" + lVarZ0.f260590b;
        t8 t8Var2 = (t8) F();
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e2 = ((x) F()).getF139120e();
        String str7 = lVarZ0.f260589a;
        String str8 = lVarZ0.f260590b;
        e3.i(t8Var2, f139120e2, str7, str8, i3Var, new c(this, str7, str8, jCurrentTimeMillis, length, zA0));
    }

    public l z0() {
        l lVar = new l();
        lVar.f260589a = "WAGame.js";
        lVar.f260590b = ((x) F()).z().n("WAGame.js");
        lVar.f260591c = "WAGame.js";
        lVar.f260592d = BaseSwitches.V + ((x) F()).z().i();
        return lVar;
    }
}
