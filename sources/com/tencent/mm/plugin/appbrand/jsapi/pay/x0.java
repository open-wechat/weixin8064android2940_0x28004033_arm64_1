package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1254;
    public static final String NAME = "requestContactDisplayInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "invoke jsapi", null);
        if (c0Var == null || jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("userHashList");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "userHashList length is 0", null);
            String str2 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i17 = 0; i17 < length; i17++) {
            String strOptString = jSONArrayOptJSONArray.optJSONObject(i17).optString("userHash");
            if (!x8.K0(strOptString)) {
                kotlin.jvm.internal.o.d(strOptString);
                arrayList.add(strOptString);
            }
        }
        if (arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "hashItemList length is 0", null);
            String str4 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str = str4 != null ? str4 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str, jSONObject3));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArray("hashItemList", (String[]) arrayList.toArray(new String[0]));
        String[] stringArray = ((Bundle) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, w0.class)).getStringArray("retInfoList");
        ArrayList arrayList2 = new ArrayList();
        if (stringArray != null) {
            Iterator itA = kotlin.jvm.internal.c.a(stringArray);
            while (true) {
                kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
                if (!bVar.hasNext()) {
                    break;
                }
                JSONObject jSONObject4 = new JSONObject((String) bVar.next());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strOptString2 = jSONObject4.optString("userHash");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                linkedHashMap.put("userHash", strOptString2);
                Iterator it = itA;
                String strOptString3 = jSONObject4.optString("nickname");
                kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
                linkedHashMap.put("nickname", strOptString3);
                String strOptString4 = jSONObject4.optString("headUrl");
                kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                linkedHashMap.put("headUrl", strOptString4);
                arrayList2.add(linkedHashMap);
                itA = it;
            }
        }
        if (arrayList2.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "get data succ, ret to jsapi", null);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("displayInfo", arrayList2);
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            linkedHashMap2.put("errno", 0);
            c0Var.a(i16, t("ok", linkedHashMap2));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestContactDisplayInfo", "get data count 0, ret to jsapi", null);
        String str7 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        str = str7 != null ? str7 : "";
        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("errno", 101);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var.a(i16, u(str, jSONObject5));
    }
}
