package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b6 extends f {
    public static final int CTRL_INDEX = 711;
    public static final String NAME = "getOAID";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String strQ8 = ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).q8();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetOAID", "AppBrand getOAID, oaid=" + strQ8, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1896, 22);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strQ8)) {
            lVar.a(i16, o("fail"));
            return;
        }
        HashMap map = new HashMap();
        map.put("result", strQ8);
        lVar.a(i16, r("ok", map));
    }
}
