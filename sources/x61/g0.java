package x61;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    private static final int CTRL_INDEX = 918;
    private static final String NAME = "getSystemInfoSync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarT = lVar != null ? lVar.t("getSystemInfo") : null;
        c0 c0Var = j0VarT instanceof c0 ? (c0) j0VarT : null;
        if (c0Var == null) {
            String strO = o("fail:not supported");
            kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
            return strO;
        }
        String strR = r("ok", c0Var.B(lVar));
        kotlin.jvm.internal.o.f(strR, "makeReturnJson(...)");
        return strR;
    }
}
