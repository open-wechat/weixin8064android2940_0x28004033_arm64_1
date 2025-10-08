package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedDeque;
import org.json.JSONException;
import org.json.JSONObject;
import qa1.a$$a;

/* loaded from: classes8.dex */
public class t8 extends y {
    public volatile AppBrandRuntime D;
    public volatile n9 F;

    /* renamed from: J */
    public z8 f83772J;
    public q21.d K;

    /* renamed from: y */
    public volatile boolean f83773y = false;

    /* renamed from: z */
    public volatile boolean f83774z = false;
    public volatile boolean A = false;
    public final boolean[] B = {false};
    public nb1.g C = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
    public final Object E = new byte[0];
    public final dc[] G = {new dc()};
    public final LinkedList H = new LinkedList();
    public final v55.n0 I = new v55.n0(new t8$$a());

    public void A0() {
        if (isRunning()) {
            new com.tencent.mm.plugin.appbrand.page.k2().x(this.D);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandService", "onRuntimePause but not running appId %s", getAppId());
        }
    }

    public void B0(AppBrandRuntime appBrandRuntime) {
        this.D = appBrandRuntime;
        G0(appBrandRuntime.k0());
        if (y0()) {
            v0();
            if (!x0()) {
                n9 n9VarS0 = s0();
                Objects.requireNonNull(n9VarS0);
                n9VarS0.f81078i.set(true);
                String appId = n9VarS0.f81070a.getAppId();
                n9VarS0.f81074e = appId;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWorkerContainer", "onRuntimeReady %s", appId);
                n9VarS0.f81072c.h();
                n9VarS0.h();
            }
        }
        e9 e9Var = c9.f72617a;
        e9Var.getClass();
        int iHashCode = hashCode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "notify service:%d", Integer.valueOf(iHashCode));
        synchronized (e9Var) {
            List list = (List) e9Var.f73584a.get(iHashCode);
            if (list == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "notify listenerList empty", null);
                e9Var.f73585b.put(iHashCode, 1);
            } else {
                for (int i16 = 0; i16 < list.size(); i16++) {
                    ((a$$a) ((d9) list.get(i16))).f334047a.d();
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public String C() {
        return "AppBrandService";
    }

    public void C0(boolean z16) {
        if (!isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandService", "onRuntimeResume but not running, appId %s, willRelaunch %b", getAppId(), Boolean.valueOf(z16));
            return;
        }
        com.tencent.mm.plugin.appbrand.page.l2 l2VarG0 = g0();
        AppBrandRuntime appBrandRuntime = this.D;
        l2VarG0.getClass();
        HashMap map = new HashMap();
        JSONObject jSONObjectC = appBrandRuntime.a0().c();
        if (jSONObjectC != null) {
            map.put("referrerInfo", jSONObjectC);
        }
        map.put("relaunch", Boolean.valueOf(z16));
        map.put("reLaunch", Boolean.valueOf(z16));
        String strX = z16 ? appBrandRuntime.X() : appBrandRuntime.d0().getCurrentUrl();
        map.put("rawPath", strX);
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, ue.a0.a(strX));
        map.put("query", ue.a0.c(strX));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOnAppEnterForegroundEvent", "path: %s, query: %s, relaunch: %s, url: %s", map.get(ConstantsKinda.INTENT_LITEAPP_PATH), map.get("query"), map.get("relaunch"), strX);
        ue.f.d(map);
        JSONObject jSONObject = new JSONObject(map);
        l2VarG0.y(appBrandRuntime, z16, jSONObject);
        l2VarG0.f76779f = jSONObject.toString();
        l2VarG0.u(appBrandRuntime.g0());
        l2VarG0.m();
        l2VarG0.x(appBrandRuntime, jSONObject);
    }

    public final void D0() {
        Object[] objArr = new Object[3];
        String appId = getAppId();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (appId == null) {
            appId = "";
        }
        objArr[0] = appId;
        objArr[1] = Integer.valueOf(hashCode());
        objArr[2] = Log.getStackTraceString(new Throwable());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "pauseJsThreads appId:%s, serviceId:%d, stack:%s", objArr);
        com.tencent.mm.sdk.platformtools.q3 q3Var = (com.tencent.mm.sdk.platformtools.q3) this.I.d();
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.plugin.appbrand.jsruntime.k0 k0Var = getF139120e() != null ? (com.tencent.mm.plugin.appbrand.jsruntime.k0) getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.k0.class) : null;
        if (k0Var != null) {
            k0Var.pause();
        }
        n9 n9VarS0 = s0();
        if (n9VarS0 != null) {
            Iterator it = n9VarS0.f81072c.f230034b.values().iterator();
            while (it.hasNext()) {
                fk.a aVar = (fk.a) ((fk.q0) it.next()).f230072b;
                aVar.f229917b.pause();
                fk.a.f229915z.b(aVar);
            }
        }
    }

    public void E0(String str, long j16, long j17, Object obj) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public void F() {
        this.f83774z = false;
        this.f83773y = true;
        synchronized (this.B) {
            this.B[0] = false;
        }
        this.D = null;
        super.F();
        synchronized (this.E) {
            if (this.F != null) {
                n9 n9Var = this.F;
                n9Var.f81079j.set(true);
                n9Var.f81072c.f();
                n9Var.f81070a = null;
                n9Var.f81076g.clear();
                this.F = null;
            }
        }
    }

    public final void F0() {
        Object[] objArr = new Object[3];
        String appId = getAppId();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (appId == null) {
            appId = "";
        }
        objArr[0] = appId;
        objArr[1] = Integer.valueOf(hashCode());
        objArr[2] = Log.getStackTraceString(new Throwable());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "resumeJsThreads appId:%s, serviceId:%d, stack:%s", objArr);
        com.tencent.mm.sdk.platformtools.q3 q3Var = (com.tencent.mm.sdk.platformtools.q3) this.I.d();
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.plugin.appbrand.jsruntime.k0 k0Var = getF139120e() != null ? (com.tencent.mm.plugin.appbrand.jsruntime.k0) getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.k0.class) : null;
        if (k0Var != null) {
            k0Var.resume();
        }
        n9 n9VarS0 = s0();
        if (n9VarS0 != null) {
            Iterator it = n9VarS0.f81072c.f230034b.values().iterator();
            while (it.hasNext()) {
                fk.a aVar = (fk.a) ((fk.q0) it.next()).f230072b;
                aVar.f229917b.resume();
                fk.a.f229915z.c(aVar);
            }
        }
    }

    public void G0(nb1.g gVar) {
        this.C = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public Map I() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        return new com.tencent.mm.plugin.appbrand.jsruntime.g(null, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.y, com.tencent.mm.plugin.appbrand.jsapi.m
    public com.tencent.mm.plugin.appbrand.jsapi.f0 T(Class cls) {
        boolean z16;
        synchronized (this.B) {
            z16 = this.B[0];
        }
        if (z16) {
            return super.T(cls);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public void W(JSONObject jSONObject) {
        super.W(jSONObject);
        if (getF139120e() != null) {
            b0(jSONObject, "nativeBufferEnabled", Boolean.valueOf(getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class) != null));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public void X(JSONObject jSONObject) {
        new com.tencent.mm.plugin.appbrand.jsapi.jf().a(jSONObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public final boolean Z() {
        return this.A;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public final boolean a0() {
        return getRuntime() == null && !this.f83773y;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void d(String str, String str2, int[] iArr) {
        if (isRunning()) {
            com.tencent.mm.plugin.appbrand.page.g3 g3VarD0 = this.D.d0();
            g3VarD0.getClass();
            g3VarD0.d0(new com.tencent.mm.plugin.appbrand.page.t3(g3VarD0, str, str2, iArr));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void e(String str, String str2, int i16) {
        i0(str, str2, i16, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.y
    public nb1.g e0() {
        return this.C;
    }

    public final void f0() {
        LinkedList linkedList;
        synchronized (this.G) {
            linkedList = this.G[0] != null ? new LinkedList(this.G[0]) : null;
            this.G[0] = null;
        }
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.appbrand.jsapi.m1 m1Var = (com.tencent.mm.plugin.appbrand.jsapi.m1) it.next();
                String str = m1Var.f76764a;
                String str2 = m1Var.f76765b;
                int i16 = m1Var.f76766c;
                int i17 = m1Var.f76767d;
                com.tencent.mm.plugin.appbrand.jsapi.i iVar = this.f76755s;
                if (iVar != null ? iVar.c(str, getF139120e()) : true) {
                    com.tencent.mm.plugin.appbrand.jsapi.se.a(getF139120e(), str, str2, i16, i17);
                }
            }
        }
    }

    public com.tencent.mm.plugin.appbrand.page.l2 g0() {
        return new com.tencent.mm.plugin.appbrand.page.l2();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final int getComponentId() {
        return hashCode();
    }

    public AppBrandRuntime getRuntime() {
        return this.D;
    }

    public n9 h0() {
        return new n9(this);
    }

    public void i0(String str, String str2, int i16, int i17) {
        if (ym5.l.e(str)) {
            return;
        }
        if (w0(str)) {
            com.tencent.mm.plugin.appbrand.jsapi.i iVar = this.f76755s;
            if (iVar != null ? iVar.c(str, getF139120e()) : true) {
                com.tencent.mm.plugin.appbrand.jsapi.se.a(getF139120e(), str, str2, i16, i17);
                return;
            }
            return;
        }
        dc[] dcVarArr = this.G;
        if (dcVarArr[0] != null) {
            synchronized (dcVarArr) {
                dc dcVar = this.G[0];
                if (dcVar != null) {
                    dcVar.add(new com.tencent.mm.plugin.appbrand.jsapi.m1(str, str2, i16, i17));
                    return;
                }
            }
        }
        com.tencent.mm.plugin.appbrand.jsapi.i iVar2 = this.f76755s;
        if (iVar2 != null ? iVar2.c(str, getF139120e()) : true) {
            com.tencent.mm.plugin.appbrand.jsapi.se.a(getF139120e(), str, str2, i16, i17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        if (!this.f83774z || this.f83773y) {
            return false;
        }
        AppBrandRuntime runtime = getRuntime();
        return runtime != null && !runtime.q0();
    }

    public JSONObject j0() {
        JSONObject jSONObject = new JSONObject();
        W(jSONObject);
        b0(jSONObject, "preload", Boolean.TRUE);
        return jSONObject;
    }

    public JSONObject k0() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        W(jSONObject2);
        h21.o0 o0VarI0 = this.D.i0();
        h21.r rVarP = this.D.P();
        if (o0VarI0 == null || rVarP == null) {
            return new JSONObject();
        }
        JSONObject jSONObject3 = (!rVarP.f258345d || (jSONObject = rVarP.D) == null || jSONObject.length() == 0) ? rVarP.C : rVarP.D;
        Iterator<String> itKeys = jSONObject3.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2.putOpt(next, jSONObject3.opt(next));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandService", e16.getMessage(), null);
            }
        }
        b0(jSONObject2, "env", new JSONObject());
        JSONObject jSONObject4 = new JSONObject();
        b0(jSONObject4, "zIndex", 1000);
        b0(jSONObject4, "viewId", 1);
        b0(jSONObject2, "menuButtonInfo", jSONObject4);
        try {
            b0(jSONObject2, "networkType", x61.z.E(com.tencent.mm.sdk.platformtools.a3.f181960a).f421008d);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandService", "generateWxConfig(%s) set networkType get exception:%s", getAppId(), e17);
        }
        return jSONObject2;
    }

    public com.tencent.mm.plugin.appbrand.page.p5 l0() {
        return m0(com.tencent.mm.plugin.appbrand.page.p5.class);
    }

    public com.tencent.mm.plugin.appbrand.page.p5 m0(Class cls) {
        if (this.D == null || this.D.d0() == null) {
            return null;
        }
        if (this.D.d0() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandService", "getCurrentPageView NULL PageContainer, appId=%s", getAppId());
            if (this.D.o1()) {
                return null;
            }
            throw new IllegalStateException("getCurrentPageView NULL PageContainer");
        }
        com.tencent.mm.plugin.appbrand.page.u2 currentPage = this.D.d0().getCurrentPage();
        if (currentPage == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandService", "getCurrentPageView NULL Page, appId=%s", getAppId());
            return null;
        }
        com.tencent.mm.plugin.appbrand.page.p5 currentPageView = currentPage.getCurrentPageView();
        if (cls.isInstance(currentPageView)) {
            return currentPageView;
        }
        return null;
    }

    public String n0() {
        return "";
    }

    public q21.d o0() {
        q21.d dVar = this.K;
        if (dVar != null) {
            return dVar;
        }
        this.K = new q21.d(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "[DirectGame] getOrCreateServiceDirectGameComponentView " + this.K.hashCode(), null);
        return this.K;
    }

    public final Activity p0() {
        Context f139119d = l0() == null ? getF139119d() : l0().getF139119d();
        if (Activity.class.isInstance(f139119d)) {
            return (Activity) f139119d;
        }
        return null;
    }

    public String q0(String str) {
        return "";
    }

    public String r0() {
        return "";
    }

    public final n9 s0() {
        n9 n9Var;
        if (!y0()) {
            return null;
        }
        synchronized (this.E) {
            n9Var = this.F;
        }
        return n9Var;
    }

    public final void t0() throws JSONException {
        N();
        M();
        v0();
        F0();
        this.f83774z = true;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.D.D;
        ConcurrentLinkedDeque concurrentLinkedDeque2 = this.f76749m;
        concurrentLinkedDeque2.clear();
        concurrentLinkedDeque2.addAll(concurrentLinkedDeque);
        z0();
    }

    public void u0() throws JSONException {
        JSONObject jSONObjectK0 = k0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "injectConfig(%s): %s", getAppId(), jSONObjectK0.toString());
        String str = this.D.P().I;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "injectConfig start, hash=%d", Integer.valueOf(hashCode()));
        if (getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.b0.class) != null) {
            String string = jSONObjectK0.toString();
            com.tencent.mm.plugin.appbrand.jsruntime.b0 b0Var = (com.tencent.mm.plugin.appbrand.jsruntime.b0) getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.b0.class);
            u8 u8Var = new u8(this, string);
            com.tencent.mm.plugin.appbrand.jsruntime.n nVar = (com.tencent.mm.plugin.appbrand.jsruntime.n) b0Var;
            ((fk.a) nVar.h0()).h(new com.tencent.mm.plugin.appbrand.jsruntime.m(nVar, u8Var, "__native_custom_event__wxConfig_inject", string, 0, ""), false);
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string2 = jSONObjectK0.toString();
        String str2 = String.format(Locale.ENGLISH, ";if(typeof __wxConfig==='undefined'){var __wxConfig={};};Object.assign(__wxConfig, %s);var __wxIndexPage = \"%s\";", string2, str);
        if (getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class) != null) {
            ((com.tencent.mm.plugin.appbrand.jsruntime.l0) getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class)).p0(null, null, null, 0, str2, new v8(this, string2));
        } else {
            getF139120e().evaluateJavascript(str2, new w8(this, jCurrentTimeMillis, string2));
        }
    }

    public final void v0() {
        if (y0()) {
            synchronized (this.E) {
                if (this.F == null) {
                    this.F = h0();
                }
                synchronized (this.H) {
                    LinkedList linkedList = new LinkedList(this.H);
                    this.H.clear();
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((o7) ((a9) it.next())).a(this.F);
                    }
                }
            }
        }
    }

    public boolean w0(String str) {
        return false;
    }

    public boolean x0() {
        return false;
    }

    public boolean y0() {
        return true;
    }

    public void z0() throws JSONException {
        u0();
        f0();
    }
}
