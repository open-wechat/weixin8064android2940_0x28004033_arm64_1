package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b5 extends f {
    private static final int CTRL_INDEX = 762;
    private static final String NAME = "createWebViewForFastLoad";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        ArrayList arrayList;
        int iOptInt = jSONObject != null ? jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : -1;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("itemShowTypes") : null;
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                Object obj = jSONArrayOptJSONArray.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                arrayList.add(Integer.valueOf(obj instanceof Integer ? ((Number) obj).intValue() : obj instanceof String ? com.tencent.mm.sdk.platformtools.x8.D1((String) obj, 0) : -1));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Number) obj2).intValue() != -1) {
                arrayList2.add(obj2);
            }
        }
        List listT0 = ph5.n0.T0(arrayList2);
        ArrayList arrayList3 = (ArrayList) listT0;
        if (arrayList3.isEmpty()) {
            arrayList3.add(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCreateWebViewForFastLoad", "createWebViewForFastLoad openScene: %d, itemShowTypeList: %s", Integer.valueOf(iOptInt), listT0);
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).x(iOptInt, listT0);
        if (lVar != null) {
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str, jSONObject2));
        }
    }
}
