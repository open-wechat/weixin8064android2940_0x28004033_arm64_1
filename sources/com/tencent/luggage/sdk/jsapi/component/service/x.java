package com.tencent.luggage.sdk.jsapi.component.service;

import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.AbsReader;
import com.tencent.mm.plugin.appbrand.c9;
import com.tencent.mm.plugin.appbrand.e9;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.k2;
import com.tencent.mm.plugin.appbrand.page.l2;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.y8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class x extends t8 implements da1.r, com.tencent.luggage.sdk.jsapi.component.o {
    public static final String[] Q = {l2.NAME, k2.NAME, "onSkylineGlobalReady", "onSkylineWindowReady", "requireRenderContext", com.tencent.mm.plugin.appbrand.menu.x0.NAME, "onAppRoute", "onAppRouteDone"};
    public final z L;
    public u1 N;
    public com.tencent.mm.plugin.appbrand.report.quality.m0 M = com.tencent.mm.plugin.appbrand.report.quality.m0.CreateOnRuntimeInit;
    public final LinkedList P = new LinkedList();

    public x(Class cls) {
        z zVar = (z) new hn5.b(cls, cls).d(this).f263458b;
        this.L = zVar;
        zVar.getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public final void A0() {
        new w(this).x(getRuntime());
        this.L.h0();
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public void B0(AppBrandRuntime appBrandRuntime) {
        super.B0(appBrandRuntime);
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this;
        this.f76747h = new ib1.a(c0Var.I0(), c0Var);
        this.L.o0(appBrandRuntime);
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public final void C0(boolean z16) {
        super.C0(z16);
        this.L.i0();
    }

    @Override // com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.m
    public final void F() {
        c41.a aVar;
        int iIndexOfKey;
        com.tencent.mm.plugin.appbrand.jsapi.audio.d dVar = com.tencent.mm.plugin.appbrand.jsapi.audio.d.INSTANCE;
        String appId = getAppId();
        dVar.getClass();
        if (TextUtils.isEmpty(appId)) {
            aVar = null;
        } else {
            int iHashCode = appId.hashCode();
            synchronized (dVar.f74714d) {
                int iIndexOfKey2 = dVar.f74714d.indexOfKey(iHashCode);
                if (iIndexOfKey2 < 0) {
                    aVar = null;
                } else {
                    aVar = (c41.a) dVar.f74714d.valueAt(iIndexOfKey2);
                    dVar.f74714d.removeAt(iIndexOfKey2);
                }
            }
        }
        if (aVar != null) {
            aVar.f19486a.clear();
        }
        this.L.J();
        super.F();
        this.L.l0();
        e9 e9Var = c9.f72617a;
        e9Var.getClass();
        int iHashCode2 = hashCode();
        synchronized (e9Var) {
            iIndexOfKey = e9Var.f73584a.indexOfKey(iHashCode2);
            if (iIndexOfKey >= 0) {
                e9Var.f73584a.removeAt(iIndexOfKey);
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(iHashCode2);
        objArr[1] = Boolean.valueOf(iIndexOfKey < 0);
        m2.j("MicroMsg.AppBrandServiceOnRuntimeReadyListenerMgr", "removeAllListeners, service:%d, already removed:%b", objArr);
        G0(null);
        this.f76751o.c(la1.g.class);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public void G(Map map) {
        for (com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var : map.values()) {
            if (j0Var instanceof u51.b) {
                ((u51.b) j0Var).f369994g.f19486a.clear();
            }
        }
        map.clear();
    }

    public final Object H0(Class cls) {
        if (cls.isInstance(this)) {
            return cls.cast(this);
        }
        z zVar = this.L;
        return cls.isInstance(zVar) ? cls.cast(zVar) : cls.cast(zVar.s(cls));
    }

    @Override // com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.m
    public final Map I() {
        return this.L.p();
    }

    /* renamed from: I0 */
    public abstract ge.n getRuntime();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public boolean J() {
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = this.M;
        return m0Var == com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit || m0Var == com.tencent.mm.plugin.appbrand.report.quality.m0.CreateOnRuntimeInit;
    }

    public abstract void J0();

    @Override // com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.m
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarK = this.L.K();
        return tVarK == null ? super.K() : tVarK;
    }

    public final void K0(com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var) {
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        this.M = m0Var;
        N();
        v0();
        JSONObject jSONObjectJ0 = j0();
        getF139120e().evaluateJavascript("var __wxConfig = " + jSONObjectJ0, null);
        this.A = true;
        J0();
        if (getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.g0.class) != null) {
            s.e.a(getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.g0.class));
            throw null;
        }
        com.tencent.mm.plugin.appbrand.jsapi.e0 e0Var = this.f76012v;
        e0Var.getClass();
        e0Var.f76026a = System.currentTimeMillis();
        if (getF139120e() == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
            return;
        }
        f0Var.post(new v(this));
    }

    public abstract void L0(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public final void V() {
        this.L.m0();
        while (true) {
            LinkedList linkedList = this.P;
            if (linkedList.isEmpty()) {
                return;
            } else {
                ((Runnable) linkedList.poll()).run();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.d0
    public void W(JSONObject jSONObject) throws JSONException {
        super.W(jSONObject);
        z zVar = this.L;
        zVar.I(jSONObject);
        b0(jSONObject, "isIsolateContext", Boolean.valueOf(zVar.a0()));
        b0(jSONObject, ProviderConstants.API_COLNAME_FEATURE_VERSION, com.tencent.mm.sdk.platformtools.a0.a(null, com.tencent.mm.sdk.platformtools.z.f182623h));
        b0(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, com.tencent.mm.sdk.platformtools.k2.f(getF139119d()));
        if (z() instanceof AbsReader) {
            wd.e eVarM1 = ((AbsReader) z()).M1();
            eVarM1.getClass();
            HashMap map = eVarM1.f390558a;
            if (!map.isEmpty()) {
                try {
                    jSONObject.put("expt", new JSONObject(map));
                } catch (JSONException e16) {
                    m2.e("Luggage.ExptMapping", "applyToWxConfig get exception:" + e16, e16);
                }
            }
        }
        b0(jSONObject, "supportInvokeWithAppId", Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m, com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        if (this.L.r0(i16, str)) {
            return;
        }
        E(i16, str, null);
    }

    @Override // da1.r
    public boolean h(String str) {
        return this.L.h(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public final void i0(String str, String str2, int i16, int i17) throws Throwable {
        g3 g3VarD0;
        boolean zB = ym5.a.b(Q, str);
        if (i16 != 0 && hashCode() != i16) {
            try {
                ge.n runtime = getRuntime();
                p5 p5VarR = (runtime == null || (g3VarD0 = runtime.d0()) == null) ? null : g3VarD0.r(i16, false);
                if (p5VarR != null && p5VarR.P1()) {
                    int iM0 = p5VarR.M0();
                    if (i16 != iM0 && zB) {
                        m2.j("MicroMsg.AppBrand.AppBrandServiceLU", "dispatch %s, serviceId:%d, replace src(%d) with pageId(%d)", str, Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(iM0));
                    }
                    i16 = iM0;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.AppBrandServiceLU", "dispatch %s, serviceId:%d, try replace src with pageId, get exception:%s", str, Integer.valueOf(hashCode()), e16);
            }
        }
        if (zB) {
            AppBrandInitConfigLU appBrandInitConfigLUA0 = getRuntime() != null ? getRuntime().a0() : null;
            if (appBrandInitConfigLUA0 != null) {
                m2.j("MicroMsg.AppBrand.AppBrandServiceLU", "dispatch %s, serviceId:%d, src:%d, appId:%s, instanceId:%s, sessionId:%s, data:%s", str, Integer.valueOf(hashCode()), Integer.valueOf(i16), getAppId(), appBrandInitConfigLUA0.f28808w, appBrandInitConfigLUA0.f28806v, str2);
            } else {
                m2.j("MicroMsg.AppBrand.AppBrandServiceLU", "dispatch %s, serviceId:%d, src:%d, data:%s", str, Integer.valueOf(hashCode()), Integer.valueOf(i16), str2);
            }
        }
        if (this.L.s0(str, str2, i16, i17)) {
            return;
        }
        super.i0(str, str2, i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public JSONObject j0() {
        JSONObject jSONObjectJ0 = super.j0();
        b0(jSONObjectJ0, "envPreloadType", Integer.valueOf(this.M.ordinal()));
        return jSONObjectJ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02e4 A[Catch: Exception -> 0x02fb, TRY_LEAVE, TryCatch #1 {Exception -> 0x02fb, blocks: (B:197:0x02dc, B:199:0x02e4), top: B:262:0x02dc }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x034a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.appbrand.t8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject k0() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.luggage.sdk.jsapi.component.service.x.k0():org.json.JSONObject");
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public String n0() {
        return "https://lib/";
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public String q0(String str) {
        String strP = this.L.P(str);
        return x8.K0(strP) ? "" : strP;
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public String r0() {
        return "https://usr/";
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public final void u0() throws JSONException {
        super.u0();
        this.L.U();
        m2.j("MicroMsg.AppBrandService", "notifyWxConfigReadyIfNeed, hash=%d", Integer.valueOf(hashCode()));
        String str = String.format(Locale.US, ";(function(){ if(__wxConfig.preload) { %s; return true; } else { return false; }})();", se.c("onWxConfigReady", "", 0, 0));
        if (getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class) != null) {
            ((com.tencent.mm.plugin.appbrand.jsruntime.l0) getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class)).p0(null, null, null, 0, str, new com.tencent.mm.plugin.appbrand.x8(this));
        } else {
            getF139120e().evaluateJavascript(str, new y8(this, System.currentTimeMillis()));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public boolean x0() {
        z zVar = this.L;
        return zVar != null && zVar.Y();
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public boolean y0() {
        return !(this.L instanceof n1);
    }
}
