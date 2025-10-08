package com.tencent.mm.plugin.appbrand.service;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.app.q7;
import com.tencent.mm.plugin.appbrand.ff;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.n9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.skyline.SkylineRuntime;
import io.flutter.FlutterInjector;
import io.flutter.embedding.engine.loader.FlutterLoader;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.luggage.sdk.jsapi.component.service.x {
    public k6 R;
    public r5 S;
    public boolean T;
    public String U;
    public g11.r V;
    public JSONObject W;
    public final com.tencent.mm.plugin.appbrand.platform.window.activity.r0 X;

    public c0() {
        this(j.class);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8
    public void B0(AppBrandRuntime appBrandRuntime) {
        FlutterLoader flutterLoader;
        k6 k6Var = (k6) appBrandRuntime;
        this.R = k6Var;
        if (z() == null) {
            c0(k6Var.l2(false));
        }
        N();
        super.B0(appBrandRuntime);
        final AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) H0(AppServiceSkylineExtensionImpl.class);
        if (appServiceSkylineExtensionImpl != null) {
            appServiceSkylineExtensionImpl.b(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.service.c0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    c0 c0Var = this.f83477d;
                    AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl2 = appServiceSkylineExtensionImpl;
                    String str = c0Var.I0().f70470m;
                    SkylineRuntime skylineRuntime = appServiceSkylineExtensionImpl2.f29222d;
                    if (skylineRuntime == null) {
                        return;
                    }
                    if (str == null || TextUtils.isEmpty(str)) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandServiceWC", "appId is null", null);
                        return;
                    }
                    boolean z16 = ke.h.f288615f || ke.h.a();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWC", "enable chromium cronet=[%b] start", Boolean.valueOf(z16));
                    try {
                        ia1.a aVar = (ia1.a) c0Var.I0().b(ia1.a.class);
                        skylineRuntime.enableCronet(true, aVar.D, aVar.B);
                    } catch (Throwable th6) {
                        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandServiceWC", "enable cronet: %s", th6);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWC", "enable cronet=[%b] end", Boolean.valueOf(z16));
                }
            });
        }
        k6 k6Var2 = this.R;
        if (ne.d1.a(k6Var2, k6Var2.X()) && (flutterLoader = FlutterInjector.instance().flutterLoader()) != null && flutterLoader.initialized()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWC", "onRuntimeReady requireWARenderContext", null);
            Q0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001e  */
    @Override // com.tencent.mm.plugin.appbrand.t8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E0(java.lang.String r19, long r20, long r22, java.lang.Object r24) {
        /*
            r18 = this;
            r0 = r24
            boolean r1 = r18.isRunning()
            if (r1 != 0) goto L9
            return
        L9:
            boolean r1 = r0 instanceof fk.k1
            r2 = 0
            if (r1 == 0) goto L25
            fk.k1 r0 = (fk.k1) r0
            long r4 = r0.f230023a
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 <= 0) goto L1e
            long r6 = r0.f230024b
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 <= 0) goto L1e
            goto L22
        L1e:
            r4 = r20
            r6 = r22
        L22:
            long r2 = r0.flatJSCompileCost
            goto L29
        L25:
            r4 = r20
            r6 = r22
        L29:
            r16 = r2
            com.tencent.mm.plugin.appbrand.report.quality.h r8 = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a
            boolean r15 = r18.O0()
            r9 = r18
            r10 = r19
            r11 = r4
            r13 = r6
            r8.k(r9, r10, r11, r13, r15, r16)
            com.tencent.mm.plugin.appbrand.k6 r0 = r18.I0()
            java.lang.String r8 = r0.f70470m
            y81.a r9 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepInjectWxConfig
            java.lang.String r10 = "wxConfig"
            r11 = r4
            r13 = r6
            com.tencent.mm.plugin.appbrand.keylogger.w.f(r8, r9, r10, r11, r13)
            com.tencent.mm.plugin.appbrand.k6 r0 = r18.I0()
            java.lang.String r8 = r0.f70470m
            y81.a r9 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepInjectWxConfig_Game
            java.lang.String r10 = "wxConfig"
            r11 = r4
            r13 = r6
            com.tencent.mm.plugin.appbrand.keylogger.w.f(r8, r9, r10, r11, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.service.c0.E0(java.lang.String, long, long, java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public final void G0(nb1.g gVar) {
        if (gVar != null) {
            if (gVar.compareTo(this.C) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWC", "setWindowAndroid changed, old:%s, new:%s, appId:%s, stack:%s", this.C, gVar, getAppId(), Log.getStackTraceString(new Throwable()));
                this.C = gVar;
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandServiceWC", "setWindowAndroid, impl==null, appId:%s", getAppId());
        Application application = ((vg0.c) rg0.j1.p().a()).f381490c;
        com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0Var = this.X;
        r0Var.y(application);
        this.C = r0Var;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x
    public void J0() {
        String strT;
        Map map = g11.j.f235055a;
        g0 g0Var = new g0(this);
        com.tencent.luggage.sdk.jsapi.component.service.z zVar = this.L;
        if (zVar instanceof com.tencent.luggage.sdk.jsapi.component.service.n) {
            this.f76755s = new h0(this, (com.tencent.luggage.sdk.jsapi.component.service.n) zVar, g0Var);
        } else {
            this.f76755s = g0Var;
        }
        ke.h.f288610a.getClass();
        zVar.g0();
        ve1.b bVar = s0().f81075f;
        if (bVar.f381223b == null) {
            bVar = null;
        }
        if (bVar == null) {
            boolean z16 = false;
            if (com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit == this.M) {
                com.tencent.luggage.sdk.jsapi.component.service.u1 u1Var = this.N;
                if (u1Var != null && u1Var.f29055a) {
                    z16 = true;
                }
                z16 = !z16;
            }
            if (z16 && (strT = com.tencent.mm.sdk.platformtools.r4.H("paramsCache").t("paramsCache", null)) != null && strT.startsWith(String.valueOf(z().i()))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWC", "preload: createWXLibWorker", null);
                String strSubstring = strT.substring(strT.indexOf("#@#") + 3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWC", "preload: params cache:" + strSubstring, null);
                s0().createWXLibWorker("WASplashadWorker.js", strSubstring);
            }
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x
    public void L0(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj) {
        String str = nVar.f28882i;
        getAppId();
        try {
            com.tencent.mm.plugin.appbrand.report.u0.f83318a.a(this, nVar, z16, j16, j17, obj);
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceWC", "reportEvaluateResult get npe:%s", e16);
        }
        com.tencent.mm.plugin.appbrand.performance.m.f(getAppId(), "JsInject", j16, j17, String.format("{ \"fileName\": \"%s\", \"fileSize\": %d }", str, Long.valueOf(nVar.f28884k)));
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    /* renamed from: M0 */
    public h7 l0() {
        return (h7) m0(h7.class);
    }

    @Override // com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.c0
    /* renamed from: N0, reason: merged with bridge method [inline-methods] */
    public k6 getRuntime() {
        k6 k6Var = (k6) ((ge.n) this.D);
        return k6Var != null ? k6Var : this.R;
    }

    public boolean O0() {
        return this.L.a0();
    }

    public void P0(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        b0(jSONObject2, "isTeenMode", Boolean.valueOf(I0().a0().A1));
        b0(jSONObject2, "isCareMode", Boolean.valueOf(I0().a0().f28817z1));
        b0(jSONObject2, "isAccessibilityMode", Boolean.valueOf(dw4.b.f216875a.g(true)));
        b0(jSONObject2, "isWechatUser", Boolean.valueOf(I0().a0().B1));
        b0(jSONObject2, "regCountry", com.tencent.mm.sdk.platformtools.r4.H("wechat_reg_country").t("reg_country", "CN"));
        JSONObject jSONObject3 = new JSONObject();
        b0(jSONObject3, "labelColor_light", "rgba(0,0,0,0.90)");
        b0(jSONObject3, "labelColor_dark", "rgba(255,255,255,0.80)");
        b0(jSONObject3, "tertiaryLabelColor_light", "rgba(0,0,0,0.30)");
        b0(jSONObject3, "secondaryLabelColor_light", "rgba(0,0,0,0.50)");
        b0(jSONObject3, "tertiaryLabelColor_dark", "rgba(255,255,255,0.30)");
        b0(jSONObject3, "secondaryLabelColor_dark", "rgba(255,255,255,0.50)");
        b0(jSONObject2, "commonColor", jSONObject3);
        b0(jSONObject, "userConfig", jSONObject2);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public String Q(String str, String str2, String str3, int i16, boolean z16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, int i17) {
        com.tencent.mm.plugin.appbrand.jsapi.k kVar = this.f76747h;
        ib1.a aVar = kVar instanceof ib1.a ? (ib1.a) kVar : null;
        boolean z17 = aVar != null && aVar.g(str, i16);
        try {
            return super.Q(str, str2, str3, i16, z16, c0Var, i17);
        } finally {
            if (z17) {
                aVar.f(str, i16);
            }
        }
    }

    public void Q0() {
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) H0(AppServiceSkylineExtensionImpl.class);
        if (appServiceSkylineExtensionImpl != null) {
            int i16 = q7.f70901a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSkylineBootGuard", "<clinit>", null);
            ne.j0.d(new ne.p(appServiceSkylineExtensionImpl, this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public String R(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, JSONObject jSONObject, JSONObject jSONObject2, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl;
        if (jSONObject.has("__invoke_webviewId") && I0() != null && I0().d0() != null) {
            com.tencent.luggage.sdk.jsapi.component.service.z zVar = this.L;
            if (zVar instanceof j) {
                j jVar = (j) zVar;
                if ((jVar.F() == null || (appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((c0) jVar.F()).H0(AppServiceSkylineExtensionImpl.class)) == null) ? false : appServiceSkylineExtensionImpl.f29227i) {
                    com.tencent.mm.plugin.appbrand.page.p5 p5VarR = I0().d0().r(jSONObject.optInt("__invoke_webviewId", 0), true);
                    if (p5VarR != null) {
                        return p5VarR.R(j0Var, jSONObject, jSONObject2, i16, c0Var);
                    }
                }
            }
        }
        return super.R(j0Var, jSONObject, jSONObject2, i16, c0Var);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.d0
    public void W(JSONObject jSONObject) throws JSONException {
        super.W(jSONObject);
        int i16 = MMEditText.F;
        int i17 = Build.VERSION.SDK_INT;
        b0(jSONObject, "useClipboardWithPermissionNotify", Boolean.valueOf(28 <= i17 && i17 <= 30 && qt4.d.c()));
        JSONObject jSONObject2 = new JSONObject();
        b0(jSONObject2, "env", "WeChat");
        b0(jSONObject2, ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(lf.f366626g));
        b0(jSONObject, "host", jSONObject2);
        com.tencent.luggage.sdk.jsapi.component.service.z zVar = this.L;
        if (zVar instanceof j) {
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = ((j) zVar).I;
            b0(jSONObject, "isSnapshoting", Boolean.FALSE);
            if (wxaPkgV8SnapshotInfo != null) {
                b0(jSONObject, "snapshotMetaInfo", wxaPkgV8SnapshotInfo.f85425p);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.d0
    public void X(JSONObject jSONObject) throws JSONException {
        new s5().a(jSONObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public com.tencent.mm.plugin.appbrand.page.l2 g0() {
        return new f0(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.y, com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.appstorage.t1 getFileSystem() {
        if (isRunning()) {
            return super.getFileSystem();
        }
        Map map = g11.j.f235055a;
        return g11.i.f235053a;
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public n9 h0() {
        return new e0(this, this);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8
    public final JSONObject k0() throws JSONException {
        JSONObject jSONObject = this.W;
        if (jSONObject != null) {
            return je.e.a(jSONObject);
        }
        JSONObject jSONObjectK0 = super.k0();
        if (I0().P().f258357s.booleanValue()) {
            this.W = je.e.a(jSONObjectK0);
        }
        return jSONObjectK0;
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public final boolean w0(String str) {
        if (ym5.l.c(str, "onSubPackageReady") || ym5.l.c(str, "requireRenderContext") || ym5.l.c(str, "onWxServiceInit")) {
            return true;
        }
        return this.T && ((HashSet) g11.j.f235056b).contains(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.t8
    public void z0() {
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(getAppId(), true);
        if (qualitySessionRuntimeB != null) {
            boolean z16 = x8.f182599a;
            qualitySessionRuntimeB.I = System.currentTimeMillis();
        }
        Map map = g11.j.f235055a;
        g0 g0Var = new g0(this);
        com.tencent.luggage.sdk.jsapi.component.service.z zVar = this.L;
        if (zVar instanceof com.tencent.luggage.sdk.jsapi.component.service.n) {
            this.f76755s = new h0(this, (com.tencent.luggage.sdk.jsapi.component.service.n) zVar, g0Var);
        } else {
            this.f76755s = g0Var;
        }
        this.T = false;
        if (this.A) {
            ff.b(this, getF139120e());
        }
        this.L.e0();
    }

    public c0(Class cls) {
        super(cls);
        this.T = false;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f76753q = vs4.c.a();
        this.W = null;
        this.X = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
    }
}
