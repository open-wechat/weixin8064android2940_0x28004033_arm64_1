package com.tencent.luggage.sdk.jsapi.component.service;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.tencent.gameaccelerate.GameAccelerateRuntime;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.magicar.MagicAR;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJniParams;
import com.tencent.mm.libmmwebrtc.MMWebRTCBinding;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.utils.j3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.wemedia.WeMediaBinding;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.net.X509Util;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class z extends com.tencent.luggage.sdk.jsapi.component.a implements da1.r {

    /* renamed from: f */
    public final e f29066f;

    /* renamed from: g */
    public final b f29067g;

    /* renamed from: h */
    public MMWebRTCBinding f29068h;

    /* renamed from: i */
    public WeMediaBinding f29069i;

    /* renamed from: m */
    public MagicAR f29070m;

    /* renamed from: n */
    public GameAccelerateRuntime f29071n;

    /* renamed from: o */
    public s0 f29072o;

    /* renamed from: p */
    public com.tencent.mm.plugin.appbrand.profile.o f29073p;

    /* renamed from: q */
    public final ConcurrentHashMap f29074q;

    public z(x xVar) {
        super(xVar);
        this.f29070m = null;
        this.f29071n = null;
        this.f29074q = new ConcurrentHashMap();
        if (V()) {
            h0 h0Var = new h0(this, (com.tencent.mm.plugin.appbrand.jsapi.m) F());
            this.f29067g = h0Var;
            this.f29066f = new e(h0Var);
        } else {
            this.f29066f = null;
            this.f29067g = null;
        }
        if (Z()) {
            this.f29072o = new s0();
        } else {
            this.f29072o = null;
        }
    }

    public static com.tencent.mm.plugin.appbrand.jsruntime.f0 H(z zVar) {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) zVar.F()).getF139120e();
        if (f139120e != null) {
            return (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        }
        m2.e("Luggage.BaseAppBrandServiceLogic", "hy: js runtime not installed", null);
        return null;
    }

    public void I(JSONObject jSONObject) {
    }

    public void J() {
        if (F() == null || ((x) F()).getF139120e() == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "hy: js runtime released when destroy", null);
            return;
        }
        d0(new z$$b());
        com.tencent.mm.plugin.appbrand.jsruntime.y yVar = (com.tencent.mm.plugin.appbrand.jsruntime.y) L(com.tencent.mm.plugin.appbrand.jsruntime.y.class);
        if (yVar == null) {
            m2.s("Luggage.BaseAppBrandServiceLogic", "hy: no AppBrandJsRuntimeAddonDestroyListener", null);
        } else {
            yVar.l0(new e0(this), true);
            yVar.j0(new com.tencent.mm.plugin.appbrand.jsruntime.x() { // from class: com.tencent.luggage.sdk.jsapi.component.service.z$$c
                @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
                public final void onDestroy() {
                    z zVar = this.f29076d;
                    if (zVar.f29072o != null) {
                        m2.j("Luggage.BaseAppBrandServiceLogic", "start destroy cronet", null);
                        s0 s0Var = zVar.f29072o;
                        nh5.a.e(0, Long.valueOf(s0Var.f29031a));
                        s0Var.f29034d.destroy(s0Var.f29031a);
                        s0Var.f29031a = 0L;
                    }
                }
            });
        }
    }

    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        return null;
    }

    public final com.tencent.mm.plugin.appbrand.jsruntime.u L(Class cls) {
        if (F() != null && ((x) F()).getF139120e() != null) {
            return ((x) F()).getF139120e().r0(cls);
        }
        m2.s("Luggage.BaseAppBrandServiceLogic", "hy: js runtime not ready", null);
        return null;
    }

    public String M() {
        return ((x) F()).getAppId();
    }

    public e N() {
        if (!V()) {
            return null;
        }
        e eVar = this.f29066f;
        Objects.requireNonNull(eVar);
        return eVar;
    }

    public String O() {
        return ((x) F()).hashCode() + "";
    }

    public String P(String str) {
        return null;
    }

    public ge.n Q() {
        if (F() == null) {
            return null;
        }
        return ((x) F()).I0();
    }

    public String R() {
        return "";
    }

    public int S() {
        return -2;
    }

    public com.tencent.mm.plugin.appbrand.jsruntime.t T(int i16) {
        return (com.tencent.mm.plugin.appbrand.jsruntime.t) this.f29074q.get(Integer.valueOf(i16));
    }

    public void U() {
    }

    public boolean V() {
        return true;
    }

    public boolean W() {
        return false;
    }

    public boolean X() {
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) L(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
        return !(fk.q0.f230070k != null) && (wVar == null || ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0().f230079i);
    }

    public boolean Y() {
        return false;
    }

    public boolean Z() {
        return true;
    }

    public abstract boolean a0();

    public boolean b0(String str, JSONObject jSONObject) {
        if ("WebRTC".equals(str)) {
            return t0();
        }
        if ("WeMedia".equals(str)) {
            synchronized (this) {
                m2.j("Luggage.BaseAppBrandServiceLogic", "triggerBindingWeMedia", null);
                if (this.f29069i == null) {
                    if (F() == null) {
                        m2.e("Luggage.BaseAppBrandServiceLogic", "triggerBindingWeMedia, getComponent lost", null);
                        return false;
                    }
                    com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
                    if (f139120e == null) {
                        m2.e("Luggage.BaseAppBrandServiceLogic", "triggerBindingWeMedia, js runtime lost", null);
                        return false;
                    }
                    com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
                    if (l0Var == null) {
                        m2.e("Luggage.BaseAppBrandServiceLogic", "triggerBindingWeMedia, v8 addon lost", null);
                        return false;
                    }
                    m2.j("Luggage.BaseAppBrandServiceLogic", "triggerBindingWeMedia", null);
                    ha5.c.f260380b = new k0(this);
                    ha5.g.f260381a = new l0(this);
                    WeMediaBinding weMediaBinding = new WeMediaBinding(a3.f181960a);
                    this.f29069i = weMediaBinding;
                    weMediaBinding.init(l0Var.Q(), l0Var.L(), l0Var.B(), vj0.b.D() + "/appbrand/", new m0(this));
                    this.f29069i.onForeground();
                    if (((x) F()).I0() != null) {
                        ((x) F()).I0().M.a(new r11.f() { // from class: com.tencent.luggage.sdk.jsapi.component.service.z$$a
                            @Override // r11.f
                            public final void a(String str2, r11.b bVar) {
                                z zVar = this.f29075d;
                                zVar.getClass();
                                int iOrdinal = bVar.ordinal();
                                if (iOrdinal == 0) {
                                    zVar.f29069i.onForeground();
                                } else if (iOrdinal == 1) {
                                    zVar.f29069i.onBackground();
                                } else {
                                    if (iOrdinal != 2) {
                                        return;
                                    }
                                    zVar.f29069i.onSuspend();
                                }
                            }
                        });
                    } else {
                        m2.e("Luggage.BaseAppBrandServiceLogic", "runtime not created!! will not trigger runtime lifecycle listening", null);
                    }
                    m2.j("Luggage.BaseAppBrandServiceLogic", "triggerBindingWeMedia done", null);
                }
                return true;
            }
        }
        if (!"ARSession".equals(str)) {
            if (!"Puppet".equals(str) && !"GameAccelerator".equals(str)) {
                return false;
            }
            if (this.f29071n == null) {
                if (F() == null) {
                    m2.e("Luggage.BaseAppBrandServiceLogic", "lazyLoadGameAccelerate, getComponent lost", null);
                } else {
                    com.tencent.mm.plugin.appbrand.jsruntime.t f139120e2 = ((x) F()).getF139120e();
                    if (f139120e2 == null) {
                        m2.e("Luggage.BaseAppBrandServiceLogic", "lazyLoadGameAccelerate, js runtime lost", null);
                    } else {
                        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var2 = (com.tencent.mm.plugin.appbrand.jsruntime.l0) f139120e2.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
                        if (l0Var2 == null) {
                            m2.e("Luggage.BaseAppBrandServiceLogic", "lazyLoadGameAccelerate, v8 addon lost", null);
                        } else {
                            m2.j("Luggage.BaseAppBrandServiceLogic", "lazyLoadGameAccelerate", null);
                            fc.c.f227698a = new z$$d();
                            GameAccelerateRuntime gameAccelerateRuntime = new GameAccelerateRuntime();
                            this.f29071n = gameAccelerateRuntime;
                            gameAccelerateRuntime.a(l0Var2.Q(), l0Var2.L());
                        }
                    }
                }
            }
            return true;
        }
        if (this.f29070m == null) {
            if (F() == null) {
                m2.e("Luggage.BaseAppBrandServiceLogic", "lazyLoadMagicARSync, getComponent lost", null);
            } else {
                com.tencent.mm.plugin.appbrand.jsruntime.t f139120e3 = ((x) F()).getF139120e();
                if (f139120e3 == null) {
                    m2.e("Luggage.BaseAppBrandServiceLogic", "lazyLoadMagicARSync, js runtime lost", null);
                } else {
                    com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var3 = (com.tencent.mm.plugin.appbrand.jsruntime.l0) f139120e3.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
                    if (l0Var3 == null) {
                        m2.e("Luggage.BaseAppBrandServiceLogic", "lazyLoadMagicARSync, v8 addon lost", null);
                    } else {
                        r1 r1Var = s1.f29035a;
                        if (r1Var.b("magicar", 10000L, "ilinkres_d7d2cdfe")) {
                            WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_d7d2cdfe", "magicar");
                            String path = wxUdrResourceMa != null ? wxUdrResourceMa.getPath() : null;
                            if (path == null) {
                                m2.e("Luggage.BaseAppBrandServiceLogic", "libmagciar.so path is null", null);
                            } else if (r1Var.b("weslam", 10000L, "ilinkres_d7d2cdfe")) {
                                WxUdrResource wxUdrResourceMa2 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_d7d2cdfe", "weslam");
                                String path2 = wxUdrResourceMa2 != null ? wxUdrResourceMa2.getPath() : null;
                                if (path2 == null) {
                                    m2.e("Luggage.BaseAppBrandServiceLogic", "libweslam.so path is null", null);
                                } else {
                                    eg.f.f221182a = new n0(this, path, path2);
                                    m2.j("Luggage.BaseAppBrandServiceLogic", "triggerBindingMagicAR", null);
                                    MagicAR magicAR = new MagicAR(a3.f181960a);
                                    this.f29070m = magicAR;
                                    magicAR.bindTo(l0Var3.Q(), l0Var3.L(), l0Var3.B());
                                    this.f29070m.setMagicARCallback(new o0(this));
                                    m2.j("Luggage.BaseAppBrandServiceLogic", "lazyLoadMagicARSync, lazy load magic-ar ok", null);
                                }
                            } else {
                                m2.e("Luggage.BaseAppBrandServiceLogic", "libweslam.so download fail", null);
                            }
                        } else {
                            m2.e("Luggage.BaseAppBrandServiceLogic", "libmagciar.so download fail", null);
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void c0() {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var;
        x xVar = (x) F();
        if (xVar == null || (f139120e = xVar.getF139120e()) == null || (l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class)) == null) {
            return;
        }
        l0Var.w();
    }

    public void d0(ValueCallback valueCallback) {
        for (Object obj : E()) {
            if (obj instanceof y) {
                valueCallback.onReceiveValue((y) obj);
            }
        }
    }

    public abstract void e0();

    public void f0(int i16, String str) {
    }

    public abstract void g0();

    public void h0() {
        if (V()) {
            q0(new f0(this));
        }
    }

    public void i0() {
        if (V()) {
            q0(new g0(this));
        }
    }

    public void j0(int i16, long j16, long j17, long j18) {
        ConcurrentHashMap concurrentHashMap = this.f29074q;
        if (concurrentHashMap.containsKey(Integer.valueOf(i16))) {
            throw new RuntimeException("workerId already exists");
        }
        concurrentHashMap.put(Integer.valueOf(i16), new be.h(N().f28912a, i16, j16, j17, j18));
    }

    public void k0(int i16) {
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarT = T(i16);
        if (tVarT != null) {
            tVarT.destroy();
            this.f29074q.remove(Integer.valueOf(i16));
        } else {
            throw new RuntimeException("workerId " + i16 + " not valid");
        }
    }

    public void l0() {
        synchronized (this.f28861e) {
            ((HashMap) this.f28861e).clear();
        }
        synchronized (this) {
            this.f28860d = null;
        }
        b bVar = this.f29067g;
        if (bVar != null) {
            bVar.f28896e.set(true);
            bVar.f28897f = "fail invalid running state : 4";
        }
        d0(new z$$e());
    }

    public void m0() {
        m2.j("Luggage.BaseAppBrandServiceLogic", "hy: base service js runtime post created", null);
        if (V()) {
            e eVar = this.f29066f;
            Objects.requireNonNull(eVar);
            eVar.f28912a.notifyCreate(p0());
            q0(new q0(this));
        }
        d0(new ValueCallback() { // from class: com.tencent.luggage.sdk.jsapi.component.service.z$$g
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                x xVar = (x) this.f29078a.F();
                Objects.requireNonNull(xVar);
                ((AppServiceSkylineExtensionImpl) ((y) obj)).getClass();
                if (ne.j0.f310591a.a(xVar.z())) {
                    xVar.getF139120e().addJavascriptInterface(new ne.s(), "SkylineGlobal");
                }
            }
        });
    }

    public void n0(JSONObject jSONObject) {
    }

    public void o0(final AppBrandRuntime appBrandRuntime) {
        if (V()) {
            q0(new a0(this, appBrandRuntime));
            appBrandRuntime.M.a(new c0(this));
        }
        q0(new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.service.z$$h
            @Override // java.lang.Runnable
            public final void run() {
                s0 s0Var = this.f29079d.f29072o;
                if (s0Var != null) {
                    nh5.a.e(0, Long.valueOf(s0Var.f29031a));
                    AppBrandRuntime appBrandRuntime2 = appBrandRuntime;
                    ia1.a aVar = (ia1.a) appBrandRuntime2.b(ia1.a.class);
                    s0Var.f29032b = aVar;
                    if (aVar.H) {
                        yb.e eVar = yb.e.f433499a;
                        byte[][] userAddedRoots = X509Util.getUserAddedRoots();
                        kotlin.jvm.internal.o.f(userAddedRoots, "getUserAddedRoots(...)");
                        for (byte[] bArr : userAddedRoots) {
                            eVar.a(bArr);
                        }
                    }
                    s0Var.f29033c = appBrandRuntime2;
                    ia1.a aVar2 = s0Var.f29032b;
                    s0Var.f29034d.setupConfig(s0Var.f29031a, aVar2.B, w6.i("wcf://WxaCronetRequestCache/", true), 524288000L, ia1.j0.n(aVar2, 0), ia1.j0.n(s0Var.f29032b, 3), ia1.j0.n(s0Var.f29032b, 2), com.tencent.mm.app.z.f51272c, s0Var.f29032b.F);
                }
            }
        });
        d0(new ValueCallback() { // from class: com.tencent.luggage.sdk.jsapi.component.service.z$$i
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                z zVar = this.f29081a;
                zVar.getClass();
                Objects.requireNonNull((x) zVar.F());
                ((y) obj).getClass();
            }
        });
    }

    public Map p() {
        return null;
    }

    public AppBrandCommonBindingJniParams p0() {
        if (((com.tencent.mm.plugin.appbrand.jsruntime.l0) L(com.tencent.mm.plugin.appbrand.jsruntime.l0.class)) == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "add on v8 not ready!", null);
            return null;
        }
        AppBrandCommonBindingJniParams appBrandCommonBindingJniParams = new AppBrandCommonBindingJniParams();
        String strR = R();
        appBrandCommonBindingJniParams.wasmCachePath = strR;
        if (!TextUtils.isEmpty(strR)) {
            appBrandCommonBindingJniParams.wasmCachePath = w6.i(appBrandCommonBindingJniParams.wasmCachePath, true);
        }
        appBrandCommonBindingJniParams.wasmOptState = S();
        return appBrandCommonBindingJniParams;
    }

    public void q0(Runnable runnable) {
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) L(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        if (f0Var == null) {
            m2.s("Luggage.BaseAppBrandServiceLogic", "hy: no js thread addon. may be remote debug env", null);
            return;
        }
        ge.n nVarI0 = F() != null ? ((x) F()).I0() : null;
        if (nVarI0 != null) {
            runnable = j3.a(nVarI0, runnable);
        }
        f0Var.post(runnable);
    }

    public boolean r0(int i16, String str) {
        return false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.a
    public Object s(Class cls) {
        return ICommLibReader.class.equals(cls) ? cls.cast(((x) F()).z()) : cls.isInstance(this) ? cls.cast(this) : super.s(cls);
    }

    public boolean s0(String str, String str2, int i16, int i17) {
        return false;
    }

    public synchronized boolean t0() {
        m2.j("Luggage.BaseAppBrandServiceLogic", "hy: test trigger binding webrtc", null);
        if (this.f29068h != null) {
            return true;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((x) F()).getF139120e();
        if (f139120e == null) {
            m2.j("Luggage.BaseAppBrandServiceLogic", "hy: js runtime lost", null);
            return false;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (l0Var == null) {
            m2.j("Luggage.BaseAppBrandServiceLogic", "hy: v8 addon lost", null);
            return false;
        }
        if (!(kotlin.jvm.internal.o.b("FLAVOR_RED", com.tencent.mm.sdk.platformtools.z.f182636u.a("FEATURE_ID")) || s1.f29035a.b("libmmwebrtc_v8_13_2", 10000L, "ilinkres_ae0cf48a"))) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "libmmwebrtc.so download fail", null);
            return false;
        }
        String strA = s1.a("libmmwebrtc_v8_13_2");
        if (strA == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "libmmwebrtc.so path is null", null);
            return false;
        }
        jh0.f.f279911a = new i0(this, strA);
        MMWebRTCBinding mMWebRTCBinding = new MMWebRTCBinding(a3.f181960a);
        this.f29068h = mMWebRTCBinding;
        jh0.i.f279912a = new j0(this);
        mMWebRTCBinding.create(l0Var.Q(), l0Var.L(), l0Var.B());
        this.f29068h.enterForeground();
        if (((x) F()).I0() != null) {
            ((x) F()).I0().M.a(new r11.f() { // from class: com.tencent.luggage.sdk.jsapi.component.service.z$$f
                @Override // r11.f
                public final void a(String str, r11.b bVar) {
                    z zVar = this.f29077d;
                    zVar.getClass();
                    int iOrdinal = bVar.ordinal();
                    if (iOrdinal == 0) {
                        zVar.f29068h.enterForeground();
                    } else if (iOrdinal == 1) {
                        zVar.f29068h.enterBackground();
                    } else {
                        if (iOrdinal != 2) {
                            return;
                        }
                        zVar.f29068h.enterSuspend();
                    }
                }
            });
        } else {
            m2.e("Luggage.BaseAppBrandServiceLogic", "hy: runtime not created!! will not trigger runtime lifecycle listening", null);
        }
        return true;
    }
}
