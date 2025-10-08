package s51;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class q extends u51.b implements s {
    public static final int CTRL_INDEX = 467;
    public static final String NAME = "createLoadSubPackageTask";

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, String str2) {
        p.x(lVar, str, "fail", str2);
    }

    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, da1.f fVar, String str2, String str3) {
        m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: loadResult: %s, with appId[%s] moduleName[%s]", fVar.toString(), str2, str3);
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            p.x(lVar, str, oa.b.SUCCESS, str3);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                m2.s("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: should not happen cancel!!", null);
                p.x(lVar, str, "fail", str3);
                return;
            } else if (iOrdinal != 3) {
                return;
            }
        }
        p.x(lVar, str, "fail", str3);
    }

    @Override // c41.m
    public String a() {
        return "loadTaskId";
    }

    @Override // c41.m
    public void d(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, String str) {
        c0 c0Var = (c0) lVar;
        String appId = lVar.getAppId();
        String strOptString = jSONObject.optString("moduleName");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: null or nil moduleName", null);
            C(c0Var, str, strOptString);
            return;
        }
        AppBrandRuntime runtime = c0Var.getRuntime();
        if (runtime == null || runtime.q0()) {
            m2.e("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: runtime is not in valid state!", null);
            C(c0Var, str, strOptString);
            return;
        }
        da1.g gVar = runtime.Q;
        if (gVar == null) {
            m2.e("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: modularizingHelper null!", null);
            C(c0Var, str, strOptString);
            return;
        }
        if (!gVar.e() && !strOptString.equals(ModulePkgInfo.MAIN_MODULE_NAME)) {
            m2.s("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: not support modularizing but still called JsApiCreateLoadSubPackageTask", null);
            C(c0Var, str, strOptString);
            return;
        }
        try {
            gVar.a(strOptString, new m(this, c0Var, str, appId, strOptString), new n(this, strOptString, c0Var, str), false);
        } catch (IllegalAccessError e16) {
            m2.n("MicroMsg.JsApiCreateLoadSubPackageTask", e16, "loadModule(%s)", strOptString);
            C(c0Var, str, strOptString);
        } catch (NullPointerException e17) {
            m2.n("MicroMsg.JsApiCreateLoadSubPackageTask", e17, "loadModule(%s) npe, isRunning:%b", strOptString, Boolean.valueOf(lVar.isRunning()));
            C(c0Var, str, strOptString);
        }
    }

    @Override // c41.m
    public String getTaskId() {
        return s.h() + "";
    }
}
