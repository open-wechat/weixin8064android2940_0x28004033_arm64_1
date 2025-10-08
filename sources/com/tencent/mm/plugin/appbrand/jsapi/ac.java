package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ac extends f {
    public static final int CTRL_INDEX = 755;
    public static final String NAME = "returnCopyUrl";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        if (xVar != null) {
            String strOptString = jSONObject != null ? jSONObject.optString("url") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            if (jSONObject != null && jSONObject.optBoolean("shortLinkEnable", false)) {
                ef.f76078a.a(c1.f75640d, strOptString);
            } else {
                ef.f76078a.a(c1.f75641e, strOptString);
            }
            com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, null, strOptString, null);
            xVar.a(i16, o(strOptString.length() == 0 ? "fail:empty url" : "ok"));
        }
    }
}
