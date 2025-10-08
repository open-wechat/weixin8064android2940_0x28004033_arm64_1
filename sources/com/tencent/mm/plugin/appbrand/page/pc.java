package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class pc extends a implements db1.i {
    public static final String[] E = {"custom_event_GenerateFuncReady", "custom_event_tapAnyWhere", "custom_event_vdSync", "onAppRoute", "onAppRouteDone"};
    public String A;
    public boolean B;
    public oc C;
    public final vc D;

    /* renamed from: w */
    public boolean f81912w;

    /* renamed from: x */
    public boolean f81913x;

    /* renamed from: y */
    public boolean f81914y;

    /* renamed from: z */
    public db1.f f81915z;

    public pc(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        super(bVar);
        this.f81912w = false;
        this.f81913x = false;
        this.f81914y = false;
        this.f81915z = null;
        this.D = new nc(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public bb T() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0073  */
    @Override // com.tencent.mm.plugin.appbrand.page.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.pc.Y():void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public void a0(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj) {
        if ("WAPageFrame.html".equals(nVar.f28882i) && !TextUtils.isEmpty(H())) {
            com.tencent.mm.plugin.appbrand.keylogger.w.f(H(), KSProcessWeAppLaunch.stepInjectJSWAWebview, "", j16, j17);
        }
        if (this.f81914y || F() == null || ((com.tencent.luggage.sdk.jsapi.component.b) F()).T1() == null || !P("checkIsAppSharedPageFrameExecutionFinished").c(nVar.f28882i)) {
            return;
        }
        this.f81914y = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, db1.d
    public boolean d(String str, String str2, int[] iArr) {
        com.tencent.luggage.sdk.jsapi.component.b bVar;
        if (ym5.a.b(E, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "publish critical appId[%s] url[%s] event[%s]", H(), this.f81321m, str);
            if (F() != null && ((com.tencent.luggage.sdk.jsapi.component.b) F()).Z && "custom_event_GenerateFuncReady".equals(str)) {
                this.f81913x = true;
                com.tencent.mm.plugin.appbrand.keylogger.w.g(H(), KSProcessWeAppLaunch.stepGenerateFuncReadyRespond);
                if (this.f81912w) {
                    com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepGenerateFuncReadyRespond);
                    this.f81913x = false;
                }
            }
        }
        if (pd.f81916a.contains(str) && (bVar = (com.tencent.luggage.sdk.jsapi.component.b) F()) != null) {
            bVar.e(str, str2, bVar.getComponentId());
        }
        return false;
    }

    public boolean d0() {
        return i0() != null && i0().e0();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, db1.d
    public boolean e(String str, String str2, int i16) {
        if (!this.B && str.startsWith("custom_event_")) {
            if (str.startsWith("custom_event_vdSync") || str.startsWith("custom_event_vdSyncBatch")) {
                if (((com.tencent.luggage.sdk.jsapi.component.b) F()).Z) {
                    if (!this.f81912w) {
                        com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepVdSync);
                        this.f81912w = true;
                    }
                    if (this.f81913x) {
                        com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepGenerateFuncReadyRespond);
                        this.f81913x = false;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "dispatch critical vdSync appId[%s] url[%s] event[%s] content[%s] src[%d]", H(), this.f81321m, str, ym5.l.t(str2, 0, 20), Integer.valueOf(i16));
            } else {
                Object[] objArr = new Object[5];
                objArr[0] = H();
                objArr[1] = this.f81321m;
                objArr[2] = str;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                objArr[3] = Integer.valueOf(str2.length());
                objArr[4] = Integer.valueOf(i16);
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "dispatch critical appId[%s] url[%s] event[%s] size[%d] src[%d]", objArr);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    /* renamed from: e0 */
    public wc U(Context context) {
        xc xcVar = new xc(f0(context));
        vc vcVar = this.D;
        p5 p5Var = (p5) ((nc) vcVar).f81825d.F();
        xcVar.f82161e = p5Var;
        xcVar.f82162f = vcVar;
        xcVar.f82163g.f81936a = p5Var;
        xcVar.f82166m.clear();
        G(zd.a.class, xcVar);
        return xcVar;
    }

    public za f0(Context context) {
        return new pa(context, null);
    }

    public void g0(String str, long j16, long j17) {
    }

    public final void h0(String str, String str2, String str3) {
        String strK = ym5.l.k(new String[]{str, str2, str3}, ":");
        if (TextUtils.isEmpty(strK)) {
            return;
        }
        this.A = strK;
        HashMap map = new HashMap();
        map.put("appId", str);
        map.put("appUrl", str2);
        map.put("appStatus", str3);
        i0().setAppBrandInfo(map);
        if (i0().g0()) {
            i0().evaluateJavascript("document.title=\"" + com.tencent.mm.plugin.appbrand.utils.w2.a(strK) + "\"", null);
        }
    }

    public wc i0() {
        return (wc) this.f81318g;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) {
        this.B = false;
        this.f81912w = false;
        this.f81913x = false;
        i0().O(new ic(this));
        boolean zK = super.k(str, qdVar);
        h0(H(), this.f81321m, "INITIAL");
        return zK;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void l() {
        super.l();
        h0(H(), this.f81321m, "INVISIBLE");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void o() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "dispatchForeground appId[%s] url[%s]", H(), this.f81321m);
        super.o();
        h0(H(), this.f81321m, "VISIBLE");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.luggage.sdk.jsapi.component.a
    public Object s(Class cls) {
        db1.f fVar;
        if (db1.f.class != cls) {
            return super.s(cls);
        }
        if (this.f81915z != null || (fVar = (db1.f) this.f81318g.r0(db1.f.class)) == null) {
            return cls.cast(this.f81915z);
        }
        gc gcVar = new gc(this, fVar);
        this.f81915z = gcVar;
        return cls.cast(gcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(java.util.Map r5, com.tencent.mm.plugin.appbrand.page.qd r6) {
        /*
            r4 = this;
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r4.F()
            com.tencent.luggage.sdk.jsapi.component.b r0 = (com.tencent.luggage.sdk.jsapi.component.b) r0
            java.util.Objects.requireNonNull(r0)
            com.tencent.mm.plugin.appbrand.page.qd r0 = com.tencent.mm.plugin.appbrand.page.qd.NAVIGATE_BACK
            if (r0 == r6) goto L5a
            com.tencent.mm.plugin.appbrand.jsapi.l r6 = r4.F()
            com.tencent.luggage.sdk.jsapi.component.b r6 = (com.tencent.luggage.sdk.jsapi.component.b) r6
            java.lang.Class<hb1.a> r0 = hb1.a.class
            uc.b r6 = r6.B(r0)
            hb1.a r6 = (hb1.a) r6
            if (r6 == 0) goto L5a
            java.lang.String r0 = r4.f81321m
            hb1.p r6 = (hb1.p) r6
            boolean r1 = r6.f260432e
            r2 = 0
            if (r1 == 0) goto L3e
            if (r0 == 0) goto L31
            int r1 = r0.length()
            if (r1 != 0) goto L2f
            goto L31
        L2f:
            r1 = r2
            goto L32
        L31:
            r1 = 1
        L32:
            if (r1 == 0) goto L35
            goto L3e
        L35:
            wq4.t7 r6 = r6.a(r0)
            if (r6 == 0) goto L3e
            java.lang.String r6 = r6.f410527f
            goto L3f
        L3e:
            r6 = 0
        L3f:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L5a
            java.lang.String r0 = "initialRenderingCacheData"
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L50
            r1.<init>(r6)     // Catch: java.lang.Exception -> L50
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L50
            goto L5a
        L50:
            r6 = move-exception
            java.lang.String r0 = "onFillRouteInEventData when parsing initialRenderingCacheData"
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r2 = "Luggage.MPPageViewRenderer"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r6, r0, r1)
        L5a:
            java.lang.String r6 = "qualityData"
            java.lang.Object r0 = r5.get(r6)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L6c
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.put(r6, r0)
        L6c:
            java.util.Locale r6 = java.util.Locale.ENGLISH
            com.tencent.mm.plugin.appbrand.jsapi.l r1 = r4.F()
            com.tencent.luggage.sdk.jsapi.component.b r1 = (com.tencent.luggage.sdk.jsapi.component.b) r1
            int r1 = r1.getComponentId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "%d_%d"
            java.lang.String r6 = java.lang.String.format(r6, r2, r1)
            java.lang.String r1 = "navId"
            r0.put(r1, r6)
            com.tencent.mm.plugin.appbrand.page.wc r6 = r4.i0()
            boolean r6 = r6.q()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r1 = "isWebviewPreload"
            r0.put(r1, r6)
            boolean r6 = r4.f81914y
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r1 = "isPreloadPageFrame"
            r0.put(r1, r6)
            ge.n r6 = r4.J()
            boolean r6 = r6.x1()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r0 = "prerender"
            r5.put(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.pc.w(java.util.Map, com.tencent.mm.plugin.appbrand.page.qd):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void x() {
        super.x();
        i0().G();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public void z() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "dispatchPageReady url[%s]", this.f81321m);
        this.B = true;
        super.z();
        this.f81317f.invalidate();
        if (((com.tencent.luggage.sdk.jsapi.component.b) F()).Z) {
            com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepPageReady);
            com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepPageInit);
        }
    }
}
