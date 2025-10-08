package b31;

import android.os.SystemClock;
import android.util.SparseIntArray;
import bv4.n0;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLibInjectStruct;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appcache.f6;
import com.tencent.mm.plugin.appbrand.jsruntime.j0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.keylogger.w;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.plugin.appbrand.v8_snapshot.g3;
import com.tencent.mm.plugin.appbrand.v8_snapshot.j3;
import com.tencent.mm.plugin.appbrand.v8_snapshot.k2;
import com.tencent.mm.plugin.appbrand.v8_snapshot.t1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fk.k1;
import hd.u;
import iw1.d0;
import iw1.e0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class t extends u {

    /* renamed from: i, reason: collision with root package name */
    public final a f11520i;

    /* renamed from: m, reason: collision with root package name */
    public final SparseIntArray f11521m;

    public t(x xVar, j0 j0Var) {
        super(xVar, j0Var);
        this.f11521m = new SparseIntArray();
        this.f11520i = (a) xVar.L;
    }

    public final void B(boolean z16) {
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(370L, 40L, 1L, false);
        if (z16) {
            g0Var.idkeyStat(370L, 49L, 1L, false);
        } else {
            g0Var.idkeyStat(370L, 50L, 1L, false);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public com.tencent.mm.plugin.appbrand.jsruntime.r b(String str, int i16) {
        if (this.f11520i.M == null) {
            return null;
        }
        return super.b(str, i16);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public int e() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_appbrand_common_lib_code_cache_type, 0);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public String f(x xVar, String str) throws f6 {
        String strF = super.f(xVar, str);
        m2.j("MicroMsg.WAGameJsContextInterfaceWC", "beforeInjectUserScript(%s)", str);
        x xVar2 = this.f28918d;
        com.tencent.mm.plugin.appbrand.game.preload.i iVarE = com.tencent.mm.plugin.appbrand.game.preload.i.e(xVar2);
        iVarE.getClass();
        if (!x8.K0(str) && str.equals("game.js")) {
            com.tencent.mm.plugin.appbrand.game.preload.j.a().b(2000, (int) (System.currentTimeMillis() - iVarE.f73769a.a0().I));
            com.tencent.mm.plugin.appbrand.game.preload.j.a().b(3001, iVarE.f73778j.intValue());
            com.tencent.mm.plugin.appbrand.game.preload.j.a().b(3003, iVarE.f73777i.intValue());
            com.tencent.mm.plugin.appbrand.game.preload.j.a().b(4001, iVarE.f73779k.intValue());
        }
        if (xVar2 != null && !x8.K0(str) && str.equals("game.js")) {
            md.g gVarA = md.g.a(xVar2.getAppId());
            gVarA.getClass();
            gVarA.f303884b = SystemClock.elapsedRealtime();
        }
        return strF;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public int k(com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str) {
        m2.j("MicroMsg.WAGameJsContextInterfaceWC", "hy: injectWxaScript from js context interface: %s %d", str, Integer.valueOf(rVar.o()));
        SparseIntArray sparseIntArray = this.f11521m;
        List<WxaPluginPkgInfo> listB = null;
        if (sparseIntArray.get(rVar.o(), 0) <= 0) {
            x xVar = this.f28918d;
            String str2 = String.format(Locale.US, ";if(typeof __wxConfig==='undefined'){var __wxConfig={};};Object.assign(__wxConfig, %s);", xVar.k0().toString());
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVar).evaluateJavascript(str2, null);
            m2.j("MicroMsg.WAGameJsContextInterfaceWC", "ensureFullWxConfigInjected inject wxConfig, appId:%s, cost:%sms", xVar.getAppId(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            sparseIntArray.put(rVar.o(), 1);
        }
        Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(this.f28918d.z().Uc("injectGameContextPlugin")));
        m2.j("MicroMsg.PkgABTest", "openMultiSplitPluginCode exp false", null);
        m2.j("MicroMsg.WAGameJsContextInterfaceWC", "injectGameContextPlugin :%b, abtest:%b", boolValueOf, Boolean.FALSE);
        m2.j("MicroMsg.PkgABTest", "openMultiSplitPluginCode exp false", null);
        m2.j("MicroMsg.WAGameJsContextInterfaceWC", "injectPluginCodeNewLogic", null);
        if (str.equals("game.js")) {
            WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = this.f28918d.I0().i0().f258277r.f71041i;
            if (wxaRuntimeModulePluginListMap != null) {
                listB = wxaRuntimeModulePluginListMap.b(ModulePkgInfo.MAIN_MODULE_NAME);
            } else {
                m2.e("MicroMsg.WAGameJsContextInterfaceWC", "pluginCodeList wxaRuntimeModulePluginListMap null", null);
            }
            if (listB != null && listB.size() > 0) {
                m2.j("MicroMsg.WAGameJsContextInterfaceWC", "client inject pluginCode size:%s", Integer.valueOf(listB.size()));
                for (WxaPluginPkgInfo wxaPluginPkgInfo : listB) {
                    List<Integer> list = wxaPluginPkgInfo.contexts;
                    if (list != null) {
                        list.size();
                        Arrays.toString(list.toArray());
                    }
                    if (list != null && list.contains(0)) {
                        super.k(rVar, wxaPluginPkgInfo.prefixPath + ModulePkgInfo.GAME_PLUGIN_SCRIPT);
                    }
                }
            }
        }
        super.k(rVar, str);
        return 1;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public Object m(int i16) {
        a aVar = this.f11520i;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = aVar.M;
        if (wxaPkgV8SnapshotInfo == null) {
            m2.e("MicroMsg.WAGameJsContextInterfaceWC", "onAllocContextFromSnapshotStart, commLibSnapshotInfo is null", null);
            return null;
        }
        aVar.M0(new a$$b(t1.f85575d));
        return wxaPkgV8SnapshotInfo;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void n(int i16, Object obj) {
        if (obj == null) {
            return;
        }
        a aVar = this.f11520i;
        aVar.getClass();
        aVar.M0(new a$$c(t1.f85575d));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void o(boolean z16) {
        j3.f85495a.e(z16, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void p() {
        j3 j3Var = j3.f85495a;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onAllocEmptySubContextStart", null);
        }
        j3Var.d(g3.f85466f);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void q(String str, int i16, boolean z16) {
        j3.f85495a.f(this.f11520i.L, str, z16, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void r(String str, int i16) {
        j3.f85495a.g(this.f11520i.L, str);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void s(String str, int i16) {
        j3.f85495a.k(this.f11520i.L, str, this.f28918d);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void t(String str, int i16) {
        j3.f85495a.l(this.f11520i.L, str);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void v(String str, String str2, String str3) {
        j3.f85495a.r(this.f11520i.L, str, str2, str3);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void w(int i16, String str, List list, List list2) {
        j3.f85495a.m(this.f11520i.L, str, list, list2, this.f28918d);
    }

    @Override // hd.u, com.tencent.luggage.sdk.jsapi.component.service.f
    public void x(int i16, String str) {
        j3.f85495a.n(this.f11520i.L, str);
        super.x(i16, str);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public boolean y() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_appbrand_read_comm_lib_by_fd, 1) == 1;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void z(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj) throws JSONException {
        String str;
        int i16;
        int i17;
        String str2 = nVar.f28882i;
        if (!str2.endsWith("plugin.js")) {
            str = str2;
            if ("WAGameSubContext.js".equals(str)) {
                if (z16 && (this.f28918d.a0() || this.f28918d.isRunning())) {
                    k1 k1Var = obj instanceof k1 ? (k1) obj : null;
                    WeAppQualityLibInjectStruct weAppQualityLibInjectStructG = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.g(this.f28918d);
                    weAppQualityLibInjectStructG.p(str);
                    weAppQualityLibInjectStructG.f59661p = nVar.f28884k;
                    weAppQualityLibInjectStructG.f59663r = (k1Var == null || (i17 = k1Var.codeCacheStatus) < 0 || i17 >= 7) ? 4L : l0.f79088v0[i17];
                    weAppQualityLibInjectStructG.f59664s = 1L;
                    weAppQualityLibInjectStructG.f59665t = k1Var != null ? k1Var.flatJSCompileCost : 0L;
                    weAppQualityLibInjectStructG.f59667v = k1Var != null ? k1Var.f230025c : 0L;
                    weAppQualityLibInjectStructG.f59656k = j16;
                    weAppQualityLibInjectStructG.f59657l = j17;
                    weAppQualityLibInjectStructG.f59654i = j17 - j16;
                    weAppQualityLibInjectStructG.k();
                }
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(778L, 17L, 1L, false);
                if (z16) {
                    g0Var.idkeyStat(778L, 19L, 1L, false);
                } else {
                    g0Var.idkeyStat(778L, 18L, 1L, false);
                    s0.m(this.f28918d.getAppId(), 24, 0);
                    s0.i(this.f28918d.getAppId(), this.f28918d.I0().i0().f258277r.pkgVersion, this.f28918d.I0().i0().f258277r.f71036d, 778, 18, 1);
                }
                if (this.f28918d.I0() != null) {
                    if (z16) {
                        w.f(this.f28918d.getAppId(), KSProcessWeAppLaunch.stepInjectWAGameSubContext, "WAGameSubContext.js", j16, j17);
                    } else {
                        w.d(this.f28918d.getAppId(), KSProcessWeAppLaunch.stepInjectJSWASubContext, "", "WAGameSubContext.js", j16, j17);
                    }
                }
            } else if (str.endsWith("game.js")) {
                if (this.f28918d.a0() || this.f28918d.isRunning()) {
                    k1 k1Var2 = obj instanceof k1 ? (k1) obj : null;
                    ge.n nVarI0 = this.f28918d.I0();
                    Object[] objArr = new Object[1];
                    objArr[0] = Integer.valueOf(nVarI0 != null ? nVarI0.hashCode() : -1);
                    m2.j("MicroMsg.WAGameJsContextInterfaceWC", "[QualitySystem] app-service.js runtime.hashCode = [%d]", objArr);
                    com.tencent.mm.plugin.appbrand.report.quality.c.d(this.f28918d, nVar.f28882i, nVar.f28884k, "", 0, j16, nVarI0 != null ? nVarI0.hashCode() : -1, k1Var2);
                }
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.idkeyStat(778L, 21L, 1L, false);
                if (z16) {
                    g0Var2.idkeyStat(778L, 23L, 1L, false);
                    i16 = 0;
                } else {
                    g0Var2.idkeyStat(778L, 22L, 1L, false);
                    i16 = 0;
                    s0.m(this.f28918d.getAppId(), 24, 0);
                    s0.i(this.f28918d.getAppId(), this.f28918d.I0().i0().f258277r.pkgVersion, this.f28918d.I0().i0().f258277r.f71036d, 778, 22, 1);
                }
                this.f28918d.getAppId();
                List list = (List) ((HashMap) fc1.b.f227708a.f227709a).get(KSProcessWeAppLaunch.NAME);
                if (list != null && list.size() > 0) {
                    s.e.a(list.get(i16));
                    throw null;
                }
                if (this.f28918d.I0() != null) {
                    com.tencent.mm.plugin.appbrand.performance.h.d(this.f28918d.I0(), 204, j17 - j16);
                    if (z16) {
                        w.f(this.f28918d.getAppId(), KSProcessWeAppLaunch.stepInjectJSGame, str, j16, j17);
                        w.e(this.f28918d.getAppId(), KSProcessWeAppLaunch.stepServiceInit_Game);
                    } else {
                        w.d(this.f28918d.getAppId(), KSProcessWeAppLaunch.stepInjectJSGame, "", str, j16, j17);
                        w.b(this.f28918d.getAppId(), KSProcessWeAppLaunch.stepServiceInit_Game);
                    }
                }
            }
        } else if (!z16) {
            str = str2;
            fd.q qVar = fd.q.ERROR;
            String str3 = "plugin " + nVar.f71636a + " inject fail!";
            hd.p pVar = (hd.p) this.f28918d.H0(hd.p.class);
            if (pVar != null) {
                ((hd.a) pVar).C0().a(qVar, str3);
            }
            B(false);
        } else if (this.f28918d.a0() || this.f28918d.isRunning()) {
            k1 k1Var3 = obj instanceof k1 ? (k1) obj : null;
            ge.n nVarI02 = this.f28918d.I0();
            Object[] objArr2 = new Object[2];
            objArr2[0] = nVar.f28882i;
            objArr2[1] = Integer.valueOf(nVarI02 != null ? nVarI02.hashCode() : -1);
            m2.j("MicroMsg.WAGameJsContextInterfaceWC", "[QualitySystem] %s runtime.hashCode = [%d]", objArr2);
            str = str2;
            com.tencent.mm.plugin.appbrand.report.quality.c.d(this.f28918d, nVar.f28882i, nVar.f28884k, nVar.f71636a, nVar.f71637b, j16, nVarI02 != null ? nVarI02.hashCode() : -1, k1Var3);
            fd.q qVar2 = fd.q.INFO;
            String str4 = "plugin " + nVar.f71636a + " inject success!";
            hd.p pVar2 = (hd.p) this.f28918d.H0(hd.p.class);
            if (pVar2 != null) {
                ((hd.a) pVar2).C0().a(qVar2, str4);
            }
            B(true);
        } else {
            str = str2;
        }
        if (z16) {
            com.tencent.mm.plugin.appbrand.performance.m.f(this.f28918d.getAppId(), "JsInject", j16, j17, String.format("{ \"fileName\": \"%s\", \"fileSize\": %d }", str, Long.valueOf(nVar.f28884k)));
        }
    }
}
