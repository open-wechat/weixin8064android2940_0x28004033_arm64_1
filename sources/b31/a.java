package b31;

import android.graphics.Rect;
import android.util.Base64;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJniParams;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.jsruntime.d2;
import com.tencent.mm.plugin.appbrand.jsruntime.j0;
import com.tencent.mm.plugin.appbrand.jsruntime.o0;
import com.tencent.mm.plugin.appbrand.jsruntime.u1;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.profile.v;
import com.tencent.mm.plugin.appbrand.profile.y;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.report.quality.m0;
import com.tencent.mm.plugin.appbrand.report.quality.n1;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.service.c6;
import com.tencent.mm.plugin.appbrand.service.v5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.plugin.appbrand.v8_snapshot.j3;
import com.tencent.mm.plugin.appbrand.v8_snapshot.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import fk.k1;
import hd.u;
import iw1.d0;
import iw1.e0;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import tq4.lf;
import zc1.z;

/* loaded from: classes8.dex */
public class a extends hd.a implements o {
    public final v5 G;
    public final ConcurrentHashMap H;
    public ma1.e I;

    /* renamed from: J */
    public final com.tencent.mm.plugin.appbrand.report.i f11501J;
    public dd.c K;
    public ICommLibReader L;
    public WxaPkgV8SnapshotInfo M;
    public boolean N;
    public Boolean P;
    public boolean Q;
    public long R;

    public a(c0 c0Var) {
        super(c0Var);
        this.G = new v5((t8) F(), 0);
        this.H = new ConcurrentHashMap();
        this.I = null;
        this.L = null;
        this.M = null;
        this.N = false;
        this.P = null;
        this.Q = false;
        this.R = -1L;
        this.f11501J = new com.tencent.mm.plugin.appbrand.report.i();
    }

    @Override // hd.a
    public String A0() {
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mmv8_disable_codecache, false)) {
            return null;
        }
        return u1.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0047  */
    @Override // hd.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String B0() {
        /*
            r3 = this;
            java.lang.String r0 = super.B0()
            ma1.e r1 = r3.I
            if (r1 == 0) goto L1d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            ma1.e r0 = r3.I
            java.lang.String r0 = r0.a()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L1d:
            com.tencent.mm.plugin.appbrand.profile.o r1 = r3.f29073p
            if (r1 == 0) goto L50
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            com.tencent.mm.plugin.appbrand.profile.o r0 = r3.f29073p
            com.tencent.mm.plugin.appbrand.jsapi.l r2 = r3.F()
            com.tencent.mm.plugin.appbrand.t8 r2 = (com.tencent.mm.plugin.appbrand.t8) r2
            boolean r0 = r0.f82599d
            if (r0 == 0) goto L47
            if (r2 == 0) goto L44
            com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader r0 = r2.z()
            if (r0 == 0) goto L44
            java.lang.String r2 = "WAServiceRemoteDebug.js"
            java.lang.String r0 = r0.n(r2)
            goto L45
        L44:
            r0 = 0
        L45:
            if (r0 != 0) goto L49
        L47:
            java.lang.String r0 = ""
        L49:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b31.a.B0():java.lang.String");
    }

    @Override // hd.a
    public u D0(x xVar, j0 j0Var) {
        return new t((c0) xVar, j0Var);
    }

    @Override // hd.a
    public int E0() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_appbrand_common_lib_code_cache_type, 0);
    }

    @Override // hd.a
    public boolean F0() {
        if (this.P == null) {
            this.P = Boolean.valueOf(com.tencent.mm.plugin.appbrand.networking.j0.f81114a.a());
        }
        return this.P.booleanValue();
    }

    @Override // hd.a
    public void G0(boolean z16, String str, k1 k1Var) {
        if (!this.N) {
            j3.f85495a.h(this.L, str, z16, k1Var, (x) F());
            return;
        }
        M0(new a$$c(t1.f85575d));
        j3 j3Var = j3.f85495a;
        ICommLibReader iCommLibReader = this.L;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.M;
        Objects.requireNonNull(wxaPkgV8SnapshotInfo);
        j3Var.i(iCommLibReader, wxaPkgV8SnapshotInfo, z16, k1Var, (x) F());
        oh5.g gVar = com.tencent.mm.plugin.appbrand.utils.s.f85293a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.s.f85294b).getValue()).booleanValue()) {
            c0();
        }
    }

    @Override // hd.a
    public void H0(String str, String str2) {
        try {
            ((k6) Q()).F2.f83106c = str + "\n" + str2;
        } catch (NullPointerException unused) {
        }
        if (this.N) {
            j3.f85495a.r(this.L, "game:main", str, str2);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void I(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("clientVersion", lf.f366626g);
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((c0) F()).getF139120e();
            jSONObject.put("JSEngineName", f139120e instanceof com.tencent.mm.plugin.appbrand.jsruntime.g ? "J2V8-Package" : f139120e instanceof o0 ? "NodeJS" : Platform.UNKNOWN);
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandGameServiceLogicImpWC", e16, "attachCommonConfig error", new Object[0]);
        }
    }

    @Override // hd.a
    public void I0(int i16) {
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(((c0) F()).getAppId(), true);
        if (qualitySessionRuntimeB == null) {
            return;
        }
        qualitySessionRuntimeB.C.f83174a = n1.values()[i16];
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void J() {
        super.J();
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f11501J;
        iVar.f82791h.post(new com.tencent.mm.plugin.appbrand.report.g(iVar));
        this.G.d();
        Iterator it = this.H.values().iterator();
        while (it.hasNext()) {
            ((v5) it.next()).d();
        }
    }

    @Override // hd.a
    public void J0() {
        new f31.f().b();
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        this.R = System.currentTimeMillis();
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarK = super.K();
        this.G.a(tVarK);
        com.tencent.mm.plugin.appbrand.jsruntime.e0 e0Var = (com.tencent.mm.plugin.appbrand.jsruntime.e0) tVarK.r0(com.tencent.mm.plugin.appbrand.jsruntime.e0.class);
        if (e0Var != null) {
            this.Q = true;
            ((com.tencent.mm.plugin.appbrand.jsruntime.b) e0Var).E0(new c(this, ((c0) F()).a0(), ((c0) F()).getAppId()));
        }
        return tVarK;
    }

    @Override // hd.a
    public boolean L0() {
        return !((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_appbrand_game_disable_gfx, false);
    }

    public final void M0(final h hVar) {
        final WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo;
        c0 c0Var = (c0) F();
        if (c0Var == null) {
            return;
        }
        if ((m0.PreloadOnProcessCreated == c0Var.M) || (wxaPkgV8SnapshotInfo = this.M) == null) {
            return;
        }
        ((t0) t0.f344539d).q(new Runnable() { // from class: b31.a$$d
            @Override // java.lang.Runnable
            public final void run() {
                hVar.a(wxaPkgV8SnapshotInfo);
            }
        }, "WxaCommLibV8SnapshotClient#flushSnapshotInfo");
    }

    public void N0(v93.b bVar) {
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "setWxAudioOutputListener %s", bVar);
        if (bVar != null) {
            this.B.setAudioOutputListener(bVar);
        } else {
            this.B.removeAudioOutputListener();
        }
    }

    public final boolean O0() {
        boolean zBooleanValue = ((Boolean) d31.q.f207731c.e()).booleanValue();
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: isUseNodeFromConfig: %b", Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public String P(String str) {
        if (!Y()) {
            return "";
        }
        k6 k6VarI0 = ((c0) F()).I0();
        if (!k6VarI0.N1()) {
            return "";
        }
        String strP = u9.p(k6VarI0, str + ".map");
        if (x8.K0(strP)) {
            return "";
        }
        try {
            return String.format("\n//# sourceMappingURL=data:application/json;charset=utf-8;base64,%s", new String(Base64.encode(strP.getBytes(), 2), ProtocolPackage.ServerEncoding));
        } catch (UnsupportedEncodingException e16) {
            m2.e("MicroMsg.RemoteDebugUtil", "execGameExternalScript Base64.encode %s", e16.getMessage());
            return "";
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public String R() {
        return d2.a();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final int S() {
        int i16;
        if (a3.l() != null && (i16 = a3.l().getInt("appbrand_wasm_opt", -2)) != -2) {
            m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "wasm opt set to %d by cmd", Integer.valueOf(i16));
            return i16;
        }
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_appbrand_wasm_opt_state, -2);
        if (iSa == -2) {
            return -2;
        }
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "wasm opt set to %d by abtest", Integer.valueOf(iSa));
        return iSa;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean W() {
        return c6.f83485a;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean X() {
        if (this.N) {
            return false;
        }
        return super.X();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean Y() {
        return ((c0) F()).I0() != null && ((c0) F()).I0().N1();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean Z() {
        return !(F() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.f);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void f0(int i16, String str) {
        if (i16 <= 0) {
            this.G.c(str);
        } else {
            v5 v5Var = (v5) this.H.get(Integer.valueOf(i16));
            if (v5Var != null) {
                v5Var.c(str);
            }
        }
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        if (oVar instanceof v) {
            oVar.b(str);
        }
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void i0() {
        super.i0();
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "virl: runtime resume", null);
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void j0(int i16, long j16, long j17, long j18) {
        super.j0(i16, j16, j17, j18);
        ConcurrentHashMap concurrentHashMap = this.H;
        if (concurrentHashMap.containsKey(Integer.valueOf(i16))) {
            throw new RuntimeException("workerId already exists");
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarT = T(i16);
        v5 v5Var = new v5((t8) F(), i16);
        v5Var.a(tVarT);
        v5Var.b();
        concurrentHashMap.put(Integer.valueOf(i16), v5Var);
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void k0(int i16) {
        this.H.remove(Integer.valueOf(i16));
        super.k0(i16);
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void l0() {
        super.l0();
        ma1.e eVar = this.I;
        if (eVar != null) {
            eVar.b();
        }
        dd.c cVar = this.K;
        if (cVar != null) {
            cVar.f210120c.removeDecodeEventListener(cVar);
            m2.j("MicroMsg.MBImageDecodeRegistry", "MBImageDecodeRegistry unregister appid:%s,game:%b", cVar.f210121d, Boolean.valueOf(cVar.f210118a));
        }
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        if (oVar != null) {
            oVar.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m0() {
        /*
            r8 = this;
            super.m0()
            com.tencent.mm.plugin.appbrand.service.v5 r0 = r8.G
            r0.b()
            com.tencent.mm.plugin.appbrand.profile.o r0 = r8.f29073p
            r1 = 1
            if (r0 != 0) goto L69
            ge.n r0 = r8.Q()
            java.lang.String r2 = ""
            if (r0 == 0) goto L4b
            ge.n r0 = r8.Q()
            boolean r0 = r0.N1()
            if (r0 == 0) goto L4b
            com.tencent.luggage.sdk.jsapi.component.service.z1 r0 = com.tencent.luggage.sdk.jsapi.component.service.y1.f29065a
            com.tencent.luggage.sdk.jsapi.component.service.f2 r3 = com.tencent.luggage.sdk.jsapi.component.service.g2.f28937a
            java.lang.String r0 = r3.c(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4b
            com.tencent.mm.plugin.appbrand.profile.y r0 = new com.tencent.mm.plugin.appbrand.profile.y
            r0.<init>()
            r8.f29073p = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r8.O()
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            jc1.l.d(r0, r1)
            goto L69
        L4b:
            com.tencent.mm.plugin.appbrand.profile.v r0 = new com.tencent.mm.plugin.appbrand.profile.v
            r0.<init>()
            r8.f29073p = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r8.O()
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r2 = 0
            jc1.l.d(r0, r2)
        L69:
            com.tencent.mm.plugin.appbrand.profile.o r0 = r8.f29073p
            if (r0 == 0) goto L76
            com.tencent.mm.plugin.appbrand.jsapi.l r2 = r8.F()
            com.tencent.mm.plugin.appbrand.t8 r2 = (com.tencent.mm.plugin.appbrand.t8) r2
            r0.a(r2)
        L76:
            boolean r0 = r8.Q
            if (r0 != 0) goto La0
            r8.Q = r1
            com.tencent.mm.plugin.appbrand.report.quality.h r2 = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r8.F()
            com.tencent.mm.plugin.appbrand.service.c0 r0 = (com.tencent.mm.plugin.appbrand.service.c0) r0
            boolean r0 = r0.a0()
            if (r0 == 0) goto L8d
            com.tencent.mm.plugin.appbrand.task.v0 r0 = com.tencent.mm.plugin.appbrand.task.v0.WAGAME
            goto L8e
        L8d:
            r0 = 0
        L8e:
            r3 = r0
            com.tencent.mm.plugin.appbrand.jsapi.l r0 = r8.F()
            com.tencent.mm.plugin.appbrand.service.c0 r0 = (com.tencent.mm.plugin.appbrand.service.c0) r0
            java.lang.String r4 = r0.getAppId()
            long r5 = r8.R
            com.tencent.mm.plugin.appbrand.report.j0 r7 = com.tencent.mm.plugin.appbrand.report.j0.MMV8
            r2.l(r3, r4, r5, r7)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b31.a.m0():void");
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void n0(JSONObject jSONObject) throws JSONException {
        super.n0(jSONObject);
        ((c0) F()).b0(jSONObject, "statusBarHeight", Integer.valueOf(od.b.a((x) F())));
        HashMap map = new HashMap(6);
        int[] iArrA = u4.a((com.tencent.mm.plugin.appbrand.jsapi.c0) F());
        int i16 = iArrA[0];
        int i17 = iArrA[1];
        Rect safeAreaInsets = ((c0) F()).C.getSafeAreaInsets();
        if (safeAreaInsets != null) {
            int iE = z.e(safeAreaInsets.left);
            int iE2 = z.e(safeAreaInsets.top);
            int iE3 = z.e(Math.min(safeAreaInsets.right, i16));
            int iE4 = z.e(Math.min(safeAreaInsets.bottom, i17));
            map.put("left", Integer.valueOf(iE));
            map.put("top", Integer.valueOf(iE2));
            map.put("right", Integer.valueOf(iE3));
            map.put("bottom", Integer.valueOf(iE4));
            map.put("width", Integer.valueOf(iE3 - iE));
            map.put("height", Integer.valueOf(iE4 - iE2));
            ((c0) F()).b0(jSONObject, "safeArea", map);
        }
        try {
            JSONObject jSONObject2 = (jSONObject.has("network") && (jSONObject.get("network") instanceof JSONObject)) ? jSONObject.getJSONObject("network") : new JSONObject();
            jSONObject2.put("wssVersion", F0() ? 1 : 0);
            jSONObject.put("network", jSONObject2);
        } catch (JSONException unused) {
        }
    }

    @Override // hd.a, com.tencent.luggage.sdk.jsapi.component.service.z
    public void o0(AppBrandRuntime appBrandRuntime) {
        super.o0(appBrandRuntime);
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: wc post runtime ready", null);
        f fVar = new f(this);
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f11501J;
        iVar.f82791h.post(new com.tencent.mm.plugin.appbrand.report.f(iVar, appBrandRuntime, fVar));
        q0(new g(this));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final Map p() {
        return (Map) je.g.a("AppBrandGameServiceLogicImpWC.onCreateJsApiPool()", new e(this));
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
    public synchronized boolean t0() {
        jh0.l.f279913a = new b(this);
        jh0.c.f279910a = new a$$a();
        return super.t0();
    }

    @Override // hd.a
    public void u0(com.tencent.mm.plugin.appbrand.profile.b bVar) {
        com.tencent.mm.plugin.appbrand.profile.o oVar = this.f29073p;
        if (oVar instanceof y) {
            ((y) oVar).f82619o = bVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0057  */
    @Override // hd.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.jsruntime.t v0(java.lang.String r9, byte[] r10) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b31.a.v0(java.lang.String, byte[]):com.tencent.mm.plugin.appbrand.jsruntime.t");
    }

    @Override // hd.a
    public bd.b x0(boolean z16) {
        return new j(this, ((c0) F()).getF139119d(), ((c0) F()).getF139120e(), z16);
    }

    @Override // hd.a
    public hd.l z0() {
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "fetchLibBootstrap, mainContextIsSnapshot: %b", Boolean.valueOf(this.N));
        if (!this.N) {
            return super.z0();
        }
        M0(new a$$b(t1.f85575d));
        j3 j3Var = j3.f85495a;
        ICommLibReader iCommLibReader = this.L;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.M;
        Objects.requireNonNull(wxaPkgV8SnapshotInfo);
        j3Var.j(iCommLibReader, wxaPkgV8SnapshotInfo);
        hd.l lVar = new hd.l();
        lVar.f260589a = "WAGameReady.js";
        lVar.f260590b = ";WeixinSnapshot.snapshotContextReady();";
        return lVar;
    }
}
