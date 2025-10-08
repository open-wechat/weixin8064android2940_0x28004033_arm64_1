package com.tencent.luggage.sdk.jsapi.component.service;

import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.eclipsesource.mmv8.V8;
import com.tencent.luggage.sdk.jsapi.component.webaudio.WxAudioNativeInstallHelper;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.ff;
import com.tencent.mm.plugin.appbrand.nc;
import com.tencent.mm.plugin.appbrand.page.o5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.xd;
import com.tencent.mm.plugin.appbrand.ui.zc;
import com.tencent.mm.plugin.appbrand.utils.d3;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.plugin.appbrand.utils.i3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.chromium.base.BaseSwitches;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr6;

/* loaded from: classes8.dex */
public class n extends z implements com.tencent.mm.plugin.appbrand.debugger.v0 {
    public CronetLogic.CronetTaskNetworkStateCallback A;
    public final nc B;
    public final Map C;

    /* renamed from: r, reason: collision with root package name */
    public final k1 f28986r;

    /* renamed from: s, reason: collision with root package name */
    public volatile boolean f28987s;

    /* renamed from: t, reason: collision with root package name */
    public xd.m0 f28988t;

    /* renamed from: u, reason: collision with root package name */
    public xd.g0 f28989u;

    /* renamed from: v, reason: collision with root package name */
    public xd.x0 f28990v;

    /* renamed from: w, reason: collision with root package name */
    public xd.g f28991w;

    /* renamed from: x, reason: collision with root package name */
    public WxAudioNativeInstallHelper f28992x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.debugger.g1 f28993y;

    /* renamed from: z, reason: collision with root package name */
    public m1 f28994z;

    public n(x xVar) {
        super(xVar);
        this.f28987s = false;
        this.f28993y = null;
        this.A = null;
        this.B = new nc() { // from class: com.tencent.luggage.sdk.jsapi.component.service.n$$a
            @Override // com.tencent.mm.plugin.appbrand.nc
            public final void f(AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
                n.u0(this.f28995a, appBrandRuntime, appBrandInitConfig);
            }
        };
        this.C = new HashMap();
        this.f28986r = new k1(this);
        G(com.tencent.mm.plugin.appbrand.debugger.v0.class, this);
    }

    private void H0() {
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        try {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            if (f139120e == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
                return;
            }
            ge.n nVarQ = Q();
            int i16 = nVarQ == null ? false : nVarQ.w1() ? -4 : -2;
            m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "setJSThreadHighPriority, priority: %d", Integer.valueOf(i16));
            f0Var.E(i16);
        } catch (Throwable th6) {
            m2.n("Luggage.AppBrandMiniProgramServiceLogicImp", th6, "[CAPTURED CRASH]", new Object[0]);
        }
    }

    public static void u0(n nVar, AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
        nVar.getClass();
        m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "onRuntimeInitConfigUpdated", null);
        if (appBrandRuntime == null || !appBrandRuntime.U) {
            return;
        }
        nVar.H0();
    }

    public final com.tencent.mm.plugin.appbrand.jsruntime.t A0() {
        return ((x) F()).getF139120e();
    }

    public final boolean B0(final String str) {
        Boolean bool = (Boolean) ((HashMap) this.C).get(str);
        if (bool != null && bool.booleanValue()) {
            m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "guardedCheckLoadModule appId:%s, name:%s, module already injected", M(), str);
            return false;
        }
        ((HashMap) this.C).put(str, Boolean.TRUE);
        m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "guardedCheckLoadModule appId:%s, name:%s, before injection", M(), str);
        k1 k1Var = this.f28986r;
        Runnable runnable = new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.service.n$$f
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                n nVar = this.f29005d;
                nVar.getClass();
                try {
                    u0 u0Var = new u0(str2);
                    x xVar = (x) nVar.F();
                    Objects.requireNonNull(xVar);
                    u0Var.a(xVar);
                } catch (Exception unused) {
                    m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "loadModule using isolate context, notify but get exception %s", null);
                }
            }
        };
        synchronized (k1Var.f28974d) {
            if (k1Var.f28975e) {
                runnable.run();
                return true;
            }
            k1Var.f28974d.addLast(runnable);
            return true;
        }
    }

    public boolean C0() {
        return true;
    }

    public f D0(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsruntime.j0 j0Var) {
        return new l1((x) F(), j0Var);
    }

    public void E0(boolean z16, String str, fk.k1 k1Var) {
    }

    public void F0(String str, String str2) {
    }

    public boolean G0() {
        return true;
    }

    public boolean I0() {
        return false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void J() {
        nc ncVar;
        super.J();
        if (Q() != null && Q().N1()) {
            e3.f(((x) F()).getF139120e());
        }
        ge.n nVarQ = Q();
        if (nVarQ != null && (ncVar = this.B) != null) {
            nVarQ.H.remove(ncVar);
        }
        xd.m0 m0Var = this.f28988t;
        if (m0Var != null) {
            m0Var.b(((x) F()).getF139120e());
        }
        xd.g0 g0Var = this.f28989u;
        if (g0Var != null) {
            g0Var.b(((x) F()).getF139120e());
        }
        xd.x0 x0Var = this.f28990v;
        if (x0Var != null) {
            x0Var.b(((x) F()).getF139120e());
        }
        xd.g gVar = this.f28991w;
        if (gVar != null) {
            com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime = ((x) F()).getF139120e();
            kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
            com.tencent.mm.plugin.appbrand.jsruntime.u uVarR0 = jsRuntime.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class);
            kotlin.jvm.internal.o.f(uVarR0, "getAddon(...)");
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) uVarR0).j0(new xd.d(gVar));
        }
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = this.f28992x;
        if (wxAudioNativeInstallHelper != null) {
            wxAudioNativeInstallHelper.destroyWxAudioBinding(((x) F()).getF139120e());
        }
        CronetLogic.CronetTaskNetworkStateCallback cronetTaskNetworkStateCallback = this.A;
        if (cronetTaskNetworkStateCallback != null) {
            CronetLogic.removeCronetTaskNetworkStateCallback(cronetTaskNetworkStateCallback);
        }
        if (Q() == null || !Q().y1()) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
        final com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) F();
        List<com.tencent.mm.plugin.appbrand.jsruntime.r> listI0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) ((com.tencent.mm.plugin.appbrand.jsruntime.j0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.j0.class))).I0(true);
        LinkedList linkedList = (LinkedList) listI0;
        m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "post report coverage task for appId:%s, contexts.size:%d", M(), Integer.valueOf(linkedList.size()));
        final CountDownLatch countDownLatch = new CountDownLatch(linkedList.size());
        for (final com.tencent.mm.plugin.appbrand.jsruntime.r rVar : listI0) {
            try {
                ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVar).evaluateJavascript("\n        ;(function() {\n            let data = (globalThis || {}).__coverage__ || new Function(\"return this\")().__coverage__;\n            if (typeof data === 'string' || typeof data === 'undefined') {\n                return data;\n            } else {\n                return JSON.stringify(data);\n            }\n        })();\n    ", new ValueCallback() { // from class: com.tencent.luggage.sdk.jsapi.component.service.n$$b
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        com.tencent.mm.plugin.appbrand.jsapi.w1.a(yVar, rVar, (String) obj);
                        countDownLatch.countDown();
                    }
                });
            } catch (Exception e16) {
                m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "post report coverage task for appId:%s latch await failed:%s", M(), e16);
            } finally {
                m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "post report coverage task for appId:%s latch await end", M());
            }
        }
        countDownLatch.await(3L, TimeUnit.SECONDS);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        return new com.tencent.mm.plugin.appbrand.jsruntime.g(null, null);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public String P(String str) {
        return "";
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void U() {
        if (((x) F()).I0() == null || !((x) F()).I0().N1()) {
            return;
        }
        if (com.tencent.mm.plugin.appbrand.debugger.y1.f(((x) F()).I0().a0().F).f73209g == 1) {
            m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "initRemoteDebug", null);
            x3.h(new s(this));
            V8.setBreakOnStart(Boolean.FALSE);
            com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) ((x) F()).getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
            if (wVar != null) {
                fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0();
                q0VarX0.getClass();
                ((fk.a) q0VarX0.f230072b).h(new fk.z0(q0VarX0, "xdebug", true), false);
            }
            if (((x) F()).A) {
                m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "debugBreakForPreload", null);
                com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
                ((x) F()).getClass();
                e3.e(f139120e, "https://usr/");
            }
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final boolean a0() {
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean b0(String str, JSONObject jSONObject) {
        if (ym5.l.d("WXAUDIO", str)) {
            WxAudioNativeInstallHelper wxAudioNativeInstallHelper = new WxAudioNativeInstallHelper();
            this.f28992x = wxAudioNativeInstallHelper;
            wxAudioNativeInstallHelper.createWxAudioBinding(A0(), F());
            this.f28992x.initConfigWXAudio(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
            if (Q() != null) {
                this.f28992x.listenLifeCycle(F());
            }
            return true;
        }
        if (ym5.l.d("TCP", str)) {
            xd.g0 g0Var = new xd.g0();
            this.f28989u = g0Var;
            g0Var.a(A0(), F());
            return true;
        }
        if (ym5.l.d("UDP", str)) {
            xd.m0 m0Var = new xd.m0();
            this.f28988t = m0Var;
            m0Var.a(A0(), F());
            return true;
        }
        if (!ym5.l.d("WSS", str)) {
            return super.b0(str, jSONObject);
        }
        m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "WSS LazyLoad is not supported! appId:%s", M());
        return false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void e0() {
        jc1.l.e(O(), "public:prepare", "\u6ce8\u5165WXConfig");
        if (!this.f28987s) {
            ((x) F()).getF139120e().evaluateJavascript(zc1.h.e("wxa_library/android.js"), null);
        }
        ((x) F()).u0();
        jc1.l.g(O());
        jc1.l.e(O(), "public:prepare", "\u57fa\u7840\u5e93\u6ce8\u5165");
        w0(false);
        jc1.l.g(O());
        jc1.l.e(O(), "public:prepare", "\u4ee3\u7801\u6ce8\u5165(\u5982\u6709\u5fc5\u8981)");
        this.f28986r.f28973c.b();
        jc1.l.g(O());
        ((x) F()).f0();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void g0() {
        ((x) F()).M();
        w0(true);
        d0(new n$$c());
    }

    @Override // da1.r
    public final boolean h(String str) {
        boolean zB0;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (this.C) {
            zB0 = B0(str);
        }
        return zB0;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void h0() {
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        super.h0();
        try {
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
            if (f139120e == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
                return;
            }
            f0Var.E(10);
        } catch (Throwable th6) {
            m2.n("Luggage.AppBrandMiniProgramServiceLogicImp", th6, "[CAPTURED CRASH]", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public void i(String str) {
        kr6 kr6Var = new kr6();
        kr6Var.f403401e = ((com.tencent.mm.plugin.appbrand.service.c0) ((x) F())).l0().getComponentId();
        kr6Var.f403400d = str;
        com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = this.f28993y;
        if (g1Var != null) {
            g1Var.Z(kr6Var, "domEvent");
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void i0() {
        super.i0();
        H0();
        com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = this.f28993y;
        if (g1Var != null) {
            g1Var.f73331m.bringToFront();
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void l0() {
        super.l0();
        com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = this.f28993y;
        if (g1Var != null) {
            g1Var.destroy();
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void m0() {
        f fVarD0;
        super.m0();
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
        com.tencent.mm.plugin.appbrand.jsruntime.j0 j0Var = (com.tencent.mm.plugin.appbrand.jsruntime.j0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.j0.class);
        if (j0Var != null && (fVarD0 = D0(f139120e, j0Var)) != null) {
            f139120e.addJavascriptInterface(fVarD0, "WeixinJSContext");
            f139120e.evaluateJavascript("(function(global) {\n    let loadJsFilesWithOptions = global.WeixinJSContext.loadJsFilesWithOptions\n    global.WeixinJSContext.loadJsFiles = function(contextId, paths, options) {\n        if (!options) {\n            options = '{}'\n        } else if (typeof options !== 'string') {\n            options = JSON.stringify(options)\n        }\n        loadJsFilesWithOptions(contextId, paths, options)\n    }\n})(this);", null);
            fVarD0.u();
        }
        if (Q() != null && Q().N1()) {
            m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "run in debug mode, add MPRemoteDebugJSContextInterface", null);
            m1 m1Var = new m1((x) F());
            this.f28994z = m1Var;
            f139120e.addJavascriptInterface(m1Var, "DebuggerConnection");
            com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = this.f28993y;
            if (g1Var != null) {
                this.f28994z.f28985a = g1Var;
            }
        }
        f139120e.setJsExceptionHandler(new o(this, f139120e));
        if (!C0()) {
            xd.x0 x0Var = new xd.x0();
            this.f28990v = x0Var;
            x0Var.a(((x) F()).getF139120e(), F(), 0);
        } else {
            xd.g gVar = new xd.g();
            this.f28991w = gVar;
            com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime = ((x) F()).getF139120e();
            kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
            jd1.b.a(a3.f181960a);
            ((com.tencent.mm.plugin.appbrand.jsruntime.f0) jsRuntime.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)).v0(new xd.e(jsRuntime, gVar));
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void n0(JSONObject jSONObject) {
        Objects.requireNonNull((x) F());
        Objects.requireNonNull(((x) F()).I0());
        ((x) F()).b0(jSONObject, "isLazyLoad", Boolean.valueOf(((o5) ((x) F()).I0().b(o5.class)).a()));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void o0(AppBrandRuntime appBrandRuntime) {
        nc ncVar;
        super.o0(appBrandRuntime);
        Objects.requireNonNull((x) F());
        xd.x0 x0Var = this.f28990v;
        if (x0Var != null) {
            x0Var.c(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        }
        xd.g gVar = this.f28991w;
        if (gVar != null) {
            gVar.a(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        }
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = this.f28992x;
        if (wxAudioNativeInstallHelper != null) {
            wxAudioNativeInstallHelper.initConfigWXAudio(((x) F()).getF139120e(), (com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        }
        H0();
        ge.n nVarQ = Q();
        if (nVarQ != null && (ncVar = this.B) != null) {
            nVarQ.H.add(ncVar);
        }
        appBrandRuntime.W0(zc.class, new xd(appBrandRuntime));
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper2 = this.f28992x;
        if (wxAudioNativeInstallHelper2 != null) {
            wxAudioNativeInstallHelper2.listenLifeCycle(F());
        }
        p pVar = new p(this);
        this.A = pVar;
        CronetLogic.addCronetTaskNetworkStateCallback(pVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public String v() throws JSONException {
        JSONObject jSONObjectK0 = ((x) F()).k0();
        return String.format("var __wxConfig = %s;\nvar __wxIndexPage = \"%s\"", jSONObjectK0.toString(), ((x) F()).I0().P().I);
    }

    public void v0(com.tencent.mm.plugin.appbrand.profile.b bVar) {
    }

    public final void w0(final boolean z16) {
        String str;
        if (this.f28987s) {
            return;
        }
        ((x) F()).Y();
        t8 t8Var = (t8) F();
        Object[] objArr = new Object[3];
        objArr[0] = M();
        objArr[1] = Integer.valueOf(t8Var != null ? t8Var.hashCode() : 0);
        objArr[2] = Boolean.valueOf(z16);
        m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "execInternalInitScript, appId:%s, id:%d, preload:%b", objArr);
        ff.b((com.tencent.mm.plugin.appbrand.y) F(), ((x) F()).getF139120e());
        String strY0 = y0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
        q qVar = new q(this, jCurrentTimeMillis, z16);
        String str2 = null;
        d3.b(f139120e, null, strY0, qVar);
        final t tVarX0 = x0();
        final String str3 = tVarX0.f29036a;
        AssetFileDescriptor assetFileDescriptor = tVarX0.f29037b;
        String str4 = (!tVarX0.f29039d && TextUtils.isEmpty(null)) ? str3 : null;
        if (!tVarX0.f29039d && TextUtils.isEmpty(null)) {
            str2 = BaseSwitches.V + ((x) F()).z().i();
        }
        final String str5 = str2;
        final String str6 = str4;
        Runnable runnable = new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.service.n$$d
            @Override // java.lang.Runnable
            public final void run() {
                String str7 = str3;
                String str8 = str6;
                String str9 = str5;
                boolean z17 = z16;
                n nVar = this.f28999d;
                nVar.getClass();
                t tVar = tVarX0;
                String strN = !TextUtils.isEmpty(tVar.f29038c) ? tVar.f29038c : ((x) nVar.F()).z().n(str7);
                e3.h((t8) nVar.F(), ((x) nVar.F()).getF139120e(), str7, str8, str9, nVar.z0(), strN, i3.LIB, new u(str7, strN, (x) nVar.F(), nVar, z17, (o) null));
            }
        };
        ge.n nVarI0 = ((x) F()).I0();
        i3 i3Var = i3.LIB;
        if (nVarI0 != null && ((x) F()).I0().N1()) {
            String strN = assetFileDescriptor == null ? ((x) F()).z().n(str3) : zc1.h.f(assetFileDescriptor);
            String strN2 = ((x) F()).z().n("WAServiceRemoteDebug.js");
            if (TextUtils.isEmpty(strN2)) {
                str = "";
            } else {
                str = strN2 + ";";
            }
            e3.i((t8) F(), ((x) F()).getF139120e(), str3, str + strN, i3Var, new u(str3, strN, (x) F(), this, z16, (o) null));
        } else if (assetFileDescriptor == null) {
            m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "execInternalInitScript, bootstrap fd is null for name:%s", str3);
            runnable.run();
        } else {
            e3.j((t8) F(), ((x) F()).getF139120e(), str3, str4, str5, z0(), assetFileDescriptor, i3Var, new r(this, str3, assetFileDescriptor, (x) F(), this, z16, runnable));
        }
        this.f28987s = true;
        this.f28986r.a();
        d0(new n$$e());
    }

    public t x0() {
        String[] strArr = {"WAServiceMainContext.js"};
        String str = strArr[0];
        AssetFileDescriptor assetFileDescriptorK0 = G0() ? ((x) F()).z().K0(str) : null;
        if (assetFileDescriptorK0 != null) {
            t tVar = new t();
            tVar.f29036a = str;
            tVar.f29037b = assetFileDescriptorK0;
            return tVar;
        }
        String strN = ((x) F()).z().n(str);
        if (TextUtils.isEmpty(strN)) {
            throw new IllegalStateException(String.format(Locale.US, "boostrap(%s) scripts not found", ym5.a.c(strArr, "{}")));
        }
        t tVar2 = new t();
        tVar2.f29036a = str;
        tVar2.f29038c = strN;
        return tVar2;
    }

    public String y0() {
        String str = "" + zc1.h.e("wxa_library/android.js");
        m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "getEnvBootstrapScript, android.js.length=%d", Integer.valueOf(str.length()));
        String str2 = (str.concat("\n;(function(global){ delete global.NativeGlobal.invokeHandler; })(this);\n") + zc1.h.e("wxa_library/shared_buffer.js")) + zc1.h.e("wxa_library/lazy_load.js");
        LinkedList linkedList = new LinkedList();
        linkedList.add("WXAUDIO");
        linkedList.add("TCP");
        linkedList.add("UDP");
        if (!linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                str2 = str2 + zc1.h.e("wxa_library/wx_global_ctor_module_lazy_load.js").replaceFirst(Pattern.quote("${__module__}"), (String) it.next());
            }
        }
        return str2;
    }

    public int z0() {
        return 0;
    }
}
