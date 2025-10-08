package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.plugin.appbrand.jsapi.z0;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class j extends z0 {
    public static final int CTRL_INDEX = 1204;
    public static final String NAME = "isOpenSR";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("mediaStreamTrackId", 0)) : null;
        w wVar = e0.f78877u;
        HashMap map = e0.f78878v;
        kotlin.jvm.internal.o.d(numValueOf);
        int iIntValue = ((Number) c1.g(map, numValueOf)).intValue();
        if (iIntValue == -1) {
            HashMap map2 = new HashMap();
            map2.put("isOpen", Boolean.FALSE);
            map2.put("errCode", 1001);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 0);
            String strT = t("ok", map2);
            kotlin.jvm.internal.o.f(strT, "makeReturnJson(...)");
            return strT;
        }
        if (iIntValue != 0) {
            HashMap map3 = new HashMap();
            map3.put("isOpen", Boolean.TRUE);
            map3.put("errCode", 1002);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 0);
            String strT2 = t("ok", map3);
            kotlin.jvm.internal.o.f(strT2, "makeReturnJson(...)");
            return strT2;
        }
        HashMap map4 = new HashMap();
        map4.put("isOpen", Boolean.FALSE);
        map4.put("errCode", 1000);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map4.put("errno", 0);
        String strT3 = t("ok", map4);
        kotlin.jvm.internal.o.f(strT3, "makeReturnJson(...)");
        return strT3;
    }
}
