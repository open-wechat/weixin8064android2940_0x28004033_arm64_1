package x61;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 919;
    private static final String NAME = "getSystemInfoAsync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarT = lVar != null ? lVar.t("getSystemInfo") : null;
        c0 c0Var = j0VarT instanceof c0 ? (c0) j0VarT : null;
        if (c0Var == null) {
            if (lVar != null) {
                lVar.a(i16, o("fail:not supported"));
            }
        } else if (lVar != null) {
            lVar.a(i16, r("ok", c0Var.B(lVar)));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return false;
    }
}
