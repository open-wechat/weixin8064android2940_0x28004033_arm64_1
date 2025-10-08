package com.tencent.mm.plugin.appbrand.service;

import android.content.Context;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJniParams;
import com.tencent.mm.mnxnet.WeXNetJSBinding;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wexnet.WeXNet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;

/* loaded from: classes8.dex */
public class j extends com.tencent.luggage.sdk.jsapi.component.service.n implements hd.q {
    public oa1.b D;
    public bd.c E;
    public int F;
    public WeXNetJSBinding G;
    public ICommLibReader H;
    public WxaPkgV8SnapshotInfo I;

    /* renamed from: J */
    public boolean f83515J;
    public Boolean K;
    public final v5 L;

    static {
        ne.v0.f310662a = new k();
    }

    public j(c0 c0Var) {
        super(c0Var);
        this.D = null;
        this.E = null;
        this.F = 0;
        this.G = null;
        this.H = null;
        this.I = null;
        this.f83515J = false;
        this.K = null;
        this.L = new v5((t8) F(), 0);
        G(hd.q.class, this);
        G(com.tencent.luggage.sdk.jsapi.component.service.y.class, new AppServiceSkylineExtensionImpl(c0Var));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public boolean C0() {
        if (this.K == null) {
            this.K = Boolean.valueOf(com.tencent.mm.plugin.appbrand.networking.j0.f81114a.a());
        }
        return this.K.booleanValue();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public com.tencent.luggage.sdk.jsapi.component.service.f D0(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsruntime.j0 j0Var) {
        c0 c0Var = (c0) F();
        Objects.requireNonNull(c0Var);
        return new a(c0Var, j0Var);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public void E0(boolean z16, String str, fk.k1 k1Var) {
        if (!this.f83515J) {
            com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.h(this.H, str, z16, k1Var, (com.tencent.luggage.sdk.jsapi.component.service.x) F());
            return;
        }
        L0(new j$$b(com.tencent.mm.plugin.appbrand.v8_snapshot.t1.f85575d));
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3 j3Var = com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a;
        ICommLibReader iCommLibReader = this.H;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.I;
        Objects.requireNonNull(wxaPkgV8SnapshotInfo);
        j3Var.i(iCommLibReader, wxaPkgV8SnapshotInfo, z16, k1Var, (com.tencent.luggage.sdk.jsapi.component.service.x) F());
        oh5.g gVar = com.tencent.mm.plugin.appbrand.utils.s.f85293a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.s.f85294b).getValue()).booleanValue()) {
            c0();
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public void F0(String str, String str2) {
        try {
            com.tencent.mm.plugin.appbrand.report.u0.b((c0) F(), str, str2);
        } catch (Throwable unused) {
        }
        try {
            ((k6) Q()).F2.f83106c = str + "\n" + str2;
        } catch (NullPointerException unused2) {
        }
        if (this.f83515J) {
            com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.r(this.H, "app:main", str, str2);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public boolean G0() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_read_comm_lib_by_fd, 1) == 1;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void I(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("clientVersion", lf.f366626g);
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((c0) F()).getF139120e();
            jSONObject.put("JSEngineName", f139120e instanceof com.tencent.mm.plugin.appbrand.jsruntime.g ? "J2V8-Package" : f139120e instanceof com.tencent.mm.plugin.appbrand.jsruntime.o0 ? "NodeJS" : Platform.UNKNOWN);
            xe1.n nVar = xe1.n.f422849a;
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebVideo", Boolean.TRUE);
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "XWebVideoMinVersion", 300);
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "supportXWebTouch", Boolean.valueOf(com.tencent.xweb.z2.m()));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebMap", Boolean.valueOf(xe1.n.d()));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebTextarea", Boolean.valueOf(((Boolean) ((oh5.n) xe1.n.f422854f).getValue()).booleanValue()));
            xe1.n nVar2 = xe1.n.f422849a;
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "supportXWebTextarea", Boolean.valueOf(nVar2.c()));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebInput", Boolean.valueOf(((Boolean) ((oh5.n) xe1.n.f422856h).getValue()).booleanValue()));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "supportXWebInput", Boolean.valueOf(nVar2.b()));
            boolean zM = com.tencent.xweb.z2.m();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "openXWebSameLayerRendering for Live:%b", Boolean.valueOf(zM));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebLive", Boolean.valueOf(zM));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "abtestXWebCameraEnable", Boolean.valueOf(nVar2.a()));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebCamera", Boolean.valueOf(((Boolean) ((oh5.n) xe1.n.f422858j).getValue()).booleanValue()));
            com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebVoipRoom", Boolean.valueOf(xe1.n.e()));
            jSONObject.put("useXWebWebGLCanvas", xe1.n.f());
            jSONObject.put("useSkiaCanvasRaf", xe1.n.h());
            jSONObject.put("useNewXWebCanvasToTFP", xe1.n.g());
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", e16, "attachCommonConfig error", new Object[0]);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public final boolean I0() {
        c0 c0Var = (c0) F();
        Objects.requireNonNull(c0Var);
        k6 k6VarI0 = c0Var.I0();
        kotlin.jvm.internal.o.f(k6VarI0, "getRuntime(...)");
        return k6VarI0.w2();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    public void J() {
        super.J();
        bd.c cVar = this.E;
        if (cVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicBrush", "destroy", null);
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) cVar.f14189b.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class)).r(cVar.f14192e);
        }
        if (this.G != null) {
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) A0().r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class)).r(new p(this));
        }
        this.L.d();
    }

    public final synchronized void J0() {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "hy: start create magicbrush", new Object[0]);
        boolean z16 = true;
        Object[] objArr = new Object[1];
        if (this.E == null) {
            z16 = false;
        }
        objArr[0] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "setup magicbrush. loaded?[%b]", objArr);
        if (this.E != null) {
            return;
        }
        if (F() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "hy: component lost", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((c0) F()).getF139120e();
        if (f139120e == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "createMagicBrushIfNeed jsRuntime is null", null);
            return;
        }
        hg.d.a();
        hg.d.b("gamelog_delegate");
        Context f139119d = ((c0) F()).I0() != null ? ((c0) F()).I0().f70463d : ((c0) F()).getF139119d();
        v vVar = new v(this, f139119d, f139120e, f139119d);
        this.E = vVar;
        vVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "hy: magicbrush create done", null);
        if (((c0) F()).isRunning()) {
            bd.c cVar = this.E;
            k6 runtime = ((c0) F()).I0();
            cVar.getClass();
            kotlin.jvm.internal.o.g(runtime, "runtime");
            cVar.b(runtime);
        }
        int i16 = MBRuntime.f30016i;
        f139120e.addJavascriptInterface(new y(this, null), "MagicBrushViewIdTransfer");
        f139120e.evaluateJavascript(zc1.h.e("wxa_library/NativeGlobal-WAService.js"), new w(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.service.j.K():com.tencent.mm.plugin.appbrand.jsruntime.t");
    }

    public final void K0(String str) {
        J0();
        if (x8.K0(str)) {
            return;
        }
        if (y() != null) {
            y().t(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "hy: create magicbrush failed! %s", str);
        }
    }

    public final void L0(final x xVar) {
        final WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo;
        c0 c0Var = (c0) F();
        if (c0Var == null) {
            return;
        }
        if ((com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated == c0Var.M) || (wxaPkgV8SnapshotInfo = this.I) == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).q(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.service.j$$e
            @Override // java.lang.Runnable
            public final void run() {
                xVar.a(wxaPkgV8SnapshotInfo);
            }
        }, "WxaCommLibV8SnapshotClient#flushSnapshotInfo");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public String R() {
        return com.tencent.mm.plugin.appbrand.jsruntime.d2.a();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final int S() {
        int i16;
        if (com.tencent.mm.sdk.platformtools.a3.l() != null && (i16 = com.tencent.mm.sdk.platformtools.a3.l().getInt("appbrand_wasm_opt", -2)) != -2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "wasm opt set to %d by cmd", Integer.valueOf(i16));
            return i16;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_wasm_opt_state, -2);
        if (iSa == -2) {
            return -2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "wasm opt set to %d by abtest", Integer.valueOf(iSa));
        return iSa;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean V() {
        return !(F() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.f);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean W() {
        return c6.f83485a;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean Z() {
        if (F() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.f) {
            return false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            return com.tencent.mm.sdk.platformtools.r4.I("weixin_mini_program_debug_info", 2, null).getString("weixin_mini_program_debug_host", "").isEmpty();
        }
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean b0(String str, JSONObject jSONObject) {
        if ("MediaToolKit".equals(str)) {
            K0(null);
            return true;
        }
        if ("Image".equals(str)) {
            K0(null);
            return true;
        }
        if ("OffscreenCanvas".equals(str)) {
            K0(null);
            return true;
        }
        if ("Profiler".equals(str)) {
            K0(null);
            return true;
        }
        if ("ARSession".equals(str)) {
            K0(null);
            return super.b0(str, jSONObject);
        }
        if ("Box2D".equals(str)) {
            int i16 = MagicBrush.f30025p;
            K0("mmbox2d");
            return true;
        }
        if ("Phys3D".equals(str)) {
            int i17 = MagicBrush.f30025p;
            K0("mmphysx");
            return true;
        }
        if (!"XInference".equals(str)) {
            return super.b0(str, jSONObject);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "[MNXNET] LAZY_LOAD_WEXNET", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "[MNXNET] lazyLoadWeXNetSync called", null);
        if (this.G != null) {
            return true;
        }
        try {
            WeXNet.tryLoadLib();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "[MNXNET] load libmnxnet.so success", null);
            this.G = new WeXNetJSBinding();
            com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) A0().r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
            this.G.bindTo(l0Var.Q(), l0Var.L(), l0Var.B());
            this.G.setWeXNetCallback(new o(this));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "[MNXNET] lazyLoadWeXNetSync end", null);
            return true;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "[MNXNET] load libmnxnet.so failed", null);
            return false;
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    public void e0() {
        super.e0();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void f0(int i16, String str) {
        this.L.c(str);
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        if (oVar instanceof com.tencent.mm.plugin.appbrand.profile.v) {
            oVar.b(str);
        }
    }

    @Override // hd.q
    public int g() {
        return this.F;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x002f  */
    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g0() {
        /*
            r6 = this;
            super.g0()
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r6.F()
            com.tencent.mm.plugin.appbrand.service.c0 r0 = (com.tencent.mm.plugin.appbrand.service.c0) r0
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3 = 0
            r1[r3] = r2
            r2 = 1
            if (r0 == 0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = r3
        L17:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1[r2] = r4
            if (r0 == 0) goto L2f
            com.tencent.luggage.sdk.jsapi.component.service.u1 r4 = r0.N
            if (r4 == 0) goto L29
            boolean r4 = r4.f29056b
            if (r4 == 0) goto L29
            r4 = r2
            goto L2a
        L29:
            r4 = r3
        L2a:
            r4 = r4 ^ r2
            if (r4 == 0) goto L2f
            r4 = r2
            goto L30
        L2f:
            r4 = r3
        L30:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5 = 2
            r1[r5] = r4
            java.lang.String r4 = "MicroMsg.AppBrandMiniProgramServiceLogicImpWC"
            java.lang.String r5 = "before try requireWARenderContext, preloadSkyline: %b serviceWC: %b, serviceWC.shouldPreload: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r1)
            if (r0 == 0) goto L50
            com.tencent.luggage.sdk.jsapi.component.service.u1 r1 = r0.N
            if (r1 == 0) goto L49
            boolean r1 = r1.f29056b
            if (r1 == 0) goto L49
            r3 = r2
        L49:
            r1 = r3 ^ 1
            if (r1 == 0) goto L50
            r0.Q0()
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.service.j.g0():void");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    public void l0() {
        super.l0();
        oa1.b bVar = this.D;
        if (bVar != null) {
            bVar.b();
        }
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        if (oVar != null) {
            oVar.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m0() {
        /*
            r4 = this;
            super.m0()
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r4.F()
            com.tencent.mm.plugin.appbrand.t8 r0 = (com.tencent.mm.plugin.appbrand.t8) r0
            boolean r0 = com.tencent.mm.plugin.appbrand.jsruntime.m1.d(r0)
            if (r0 == 0) goto L57
            java.lang.String r0 = "service initNativeTransLogic"
            r1 = 0
            java.lang.String r2 = "MicroMsg.AppBrandMiniProgramServiceLogicImpWC"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r4.F()
            com.tencent.mm.plugin.appbrand.service.c0 r0 = (com.tencent.mm.plugin.appbrand.service.c0) r0
            com.tencent.mm.plugin.appbrand.jsruntime.t r0 = r0.getF139120e()
            com.tencent.mm.plugin.appbrand.jsapi.l r1 = r4.F()
            com.tencent.mm.plugin.appbrand.service.c0 r1 = (com.tencent.mm.plugin.appbrand.service.c0) r1
            int r1 = r1.hashCode()
            java.lang.String r2 = r4.M()
            com.tencent.mm.plugin.appbrand.jsruntime.m1.a(r0, r1, r2)
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r4.F()
            com.tencent.mm.plugin.appbrand.service.c0 r0 = (com.tencent.mm.plugin.appbrand.service.c0) r0
            com.tencent.mm.plugin.appbrand.jsruntime.t r0 = r0.getF139120e()
            com.tencent.mm.plugin.appbrand.jsapi.l r1 = r4.F()
            com.tencent.mm.plugin.appbrand.service.c0 r1 = (com.tencent.mm.plugin.appbrand.service.c0) r1
            int r1 = r1.hashCode()
            com.tencent.mm.plugin.appbrand.jsapi.l r2 = r4.F()
            com.tencent.mm.plugin.appbrand.service.c0 r2 = (com.tencent.mm.plugin.appbrand.service.c0) r2
            int r2 = r2.hashCode()
            java.lang.String r3 = r4.M()
            com.tencent.mm.plugin.appbrand.jsruntime.m1.b(r0, r1, r2, r3)
        L57:
            com.tencent.mm.plugin.appbrand.service.v5 r0 = r4.L
            r0.b()
            com.tencent.mm.plugin.appbrand.profile.o r0 = r4.f29073p
            if (r0 != 0) goto Lbd
            ge.n r0 = r4.Q()
            java.lang.String r1 = ""
            if (r0 == 0) goto L9f
            ge.n r0 = r4.Q()
            boolean r0 = r0.N1()
            if (r0 == 0) goto L9f
            com.tencent.luggage.sdk.jsapi.component.service.z1 r0 = com.tencent.luggage.sdk.jsapi.component.service.y1.f29065a
            com.tencent.luggage.sdk.jsapi.component.service.f2 r2 = com.tencent.luggage.sdk.jsapi.component.service.g2.f28937a
            java.lang.String r0 = r2.c(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L9f
            com.tencent.mm.plugin.appbrand.profile.y r0 = new com.tencent.mm.plugin.appbrand.profile.y
            r0.<init>()
            r4.f29073p = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r4.O()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            jc1.l.d(r0, r1)
            goto Lbd
        L9f:
            com.tencent.mm.plugin.appbrand.profile.v r0 = new com.tencent.mm.plugin.appbrand.profile.v
            r0.<init>()
            r4.f29073p = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r4.O()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            jc1.l.d(r0, r1)
        Lbd:
            com.tencent.mm.plugin.appbrand.profile.o r0 = r4.f29073p
            if (r0 == 0) goto Lca
            com.tencent.mm.plugin.appbrand.jsapi.l r1 = r4.F()
            com.tencent.mm.plugin.appbrand.t8 r1 = (com.tencent.mm.plugin.appbrand.t8) r1
            r0.a(r1)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.service.j.m0():void");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    public void n0(JSONObject jSONObject) throws JSONException {
        super.n0(jSONObject);
        boolean zI0 = I0();
        try {
            jSONObject.put("exportBaseMethods", zI0);
            int i16 = 1;
            jSONObject.put("supressOffscreenPatch", true);
            JSONObject jSONObject2 = (jSONObject.has("network") && (jSONObject.get("network") instanceof JSONObject)) ? jSONObject.getJSONObject("network") : new JSONObject();
            if (!C0()) {
                i16 = 0;
            }
            jSONObject2.put("wssVersion", i16);
            jSONObject.put("network", jSONObject2);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "exportBaseMethods e:%s", e16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "exportBaseMethods:%b", Boolean.valueOf(zI0));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n, com.tencent.luggage.sdk.jsapi.component.service.z
    public void o0(AppBrandRuntime appBrandRuntime) {
        super.o0(appBrandRuntime);
        bd.c cVar = this.E;
        if (cVar != null) {
            cVar.getClass();
            cVar.b(appBrandRuntime);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public Map p() {
        if (!(F() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.f)) {
            return (Map) je.g.a("AppBrandMiniProgramServiceLogicImpWC.onCreateJsApiPool()", new di5.a() { // from class: com.tencent.mm.plugin.appbrand.service.j$$d
                @Override // di5.a
                public final Object invoke() {
                    j jVar = this.f83516d;
                    jVar.getClass();
                    com.tencent.mm.plugin.appbrand.jsapi.o0 o0Var = new com.tencent.mm.plugin.appbrand.jsapi.o0();
                    o0Var.g();
                    Map map = o0Var.f77579c;
                    ICommLibReader iCommLibReader = jVar.H;
                    if (iCommLibReader != null && ne.j0.f310591a.a(iCommLibReader)) {
                        HashMap map2 = new HashMap();
                        map2.putAll(ne.v0.f310662a.a());
                        ((HashMap) map).putAll(map2);
                    }
                    return map;
                }
            });
        }
        HashMap map = new HashMap();
        map.putAll(com.tencent.mm.plugin.appbrand.jsapi.o0.e());
        com.tencent.mm.plugin.appbrand.jsapi.o0 o0Var = new com.tencent.mm.plugin.appbrand.jsapi.o0();
        o0Var.g();
        map.putAll(o0Var.f77579c);
        for (com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var : ph5.c0.i(new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.p(), new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.s(), new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.v(), new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.y())) {
            map.put(j0Var.k(), j0Var);
        }
        return map;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public AppBrandCommonBindingJniParams p0() {
        AppBrandCommonBindingJniParams appBrandCommonBindingJniParamsP0 = super.p0();
        if (appBrandCommonBindingJniParamsP0 == null) {
            return null;
        }
        boolean z16 = true;
        if (!c6.f83485a) {
            int i16 = jc1.l.f279089a;
            if (!(i16 == 0 || 3 == i16)) {
                z16 = false;
            }
        }
        appBrandCommonBindingJniParamsP0.enableInspector = z16;
        return appBrandCommonBindingJniParamsP0;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final boolean r0(int i16, String str) {
        return F() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.f;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final boolean s0(String str, String str2, int i16, int i17) {
        return F() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.f;
    }

    @Override // hd.q
    public void t(int i16) {
        this.F = i16;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public synchronized boolean t0() {
        jh0.l.f279913a = new l(this);
        jh0.c.f279910a = new j$$a();
        return super.t0();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public void v0(com.tencent.mm.plugin.appbrand.profile.b bVar) {
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        if (oVar instanceof com.tencent.mm.plugin.appbrand.profile.y) {
            ((com.tencent.mm.plugin.appbrand.profile.y) oVar).f82619o = bVar;
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public com.tencent.luggage.sdk.jsapi.component.service.t x0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", "fetchLibBootstrap, isUsingIsolateContext: %b, mainContextIsSnapshot: %b", Boolean.TRUE, Boolean.valueOf(this.f83515J));
        if (!this.f83515J) {
            return super.x0();
        }
        L0(new j$$c(com.tencent.mm.plugin.appbrand.v8_snapshot.t1.f85575d));
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3 j3Var = com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a;
        ICommLibReader iCommLibReader = this.H;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.I;
        Objects.requireNonNull(wxaPkgV8SnapshotInfo);
        j3Var.j(iCommLibReader, wxaPkgV8SnapshotInfo);
        com.tencent.luggage.sdk.jsapi.component.service.t tVar = new com.tencent.luggage.sdk.jsapi.component.service.t();
        tVar.f29036a = "WAServiceMainContextReady.js";
        tVar.f29038c = ";WeixinSnapshot.snapshotContextReady();";
        tVar.f29039d = true;
        return tVar;
    }

    @Override // hd.q
    public MagicBrush y() {
        J0();
        bd.c cVar = this.E;
        if (cVar == null) {
            return null;
        }
        MagicBrush magicBrush = cVar.f14190c;
        kotlin.jvm.internal.o.d(magicBrush);
        return magicBrush;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public String y0() {
        ICommLibReader iCommLibReaderZ;
        String str = "";
        String str2 = "" + super.y0();
        if (this.D != null) {
            str2 = str2 + this.D.a();
        }
        String str3 = str2 + zc1.h.e("wxa_library/puppet_wrapper.js");
        if (F() instanceof o5) {
            String str4 = ((o5) F()).Y;
            if (!TextUtils.isEmpty(str4)) {
                str3 = str3 + "\n" + str4;
            }
        }
        if (this.f29073p == null) {
            return str3;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        t8 t8Var = (t8) F();
        if (oVar.f82599d) {
            String strN = (t8Var == null || (iCommLibReaderZ = t8Var.z()) == null) ? null : iCommLibReaderZ.n("WAServiceRemoteDebug.js");
            if (strN != null) {
                str = strN;
            }
        }
        sb6.append(str);
        return sb6.toString();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.n
    public int z0() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_common_lib_code_cache_type, 0);
    }
}
