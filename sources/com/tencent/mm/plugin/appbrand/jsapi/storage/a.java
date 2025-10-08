package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.n1;
import com.tencent.mm.plugin.appbrand.appstorage.o1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f78478a = new a();

    public final String a(com.tencent.mm.plugin.appbrand.jsapi.j0 jsapi, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        if (lVar == null) {
            return "";
        }
        if (jSONObject == null) {
            str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str4 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = jsapi.u(str4, jSONObject2);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        int iOptInt = jSONObject.optInt("storageId");
        if (z1.c(iOptInt)) {
            String str6 = TextUtils.isEmpty(null) ? "fail:nonexistent storage space" : null;
            str4 = str6 != null ? str6 : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 800001);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = jsapi.u(str4, jSONObject3);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        String appId = lVar.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        if (x8.K0(appId)) {
            String strO = jsapi.o("fail:appID is empty");
            kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
            return strO;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keyList");
        if (jSONArrayOptJSONArray == null) {
            str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str4 = str3 != null ? str3 : "";
            String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            String strU3 = jsapi.u(str4, jSONObject4);
            kotlin.jvm.internal.o.f(strU3, "makeReturnJson(...)");
            return strU3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        int i16 = 0;
        while (i16 < length) {
            String string = jSONArrayOptJSONArray.getString(i16);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            arrayList2.add(string);
            i16++;
            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
        }
        o0 o0Var = (o0) lVar.b(o0.class);
        if (o0Var == null) {
            str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str4 = str3 != null ? str3 : "";
            String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 101);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            String strU4 = jsapi.u(str4, jSONObject5);
            kotlin.jvm.internal.o.f(strU4, "makeReturnJson(...)");
            return strU4;
        }
        for (Object[] objArr : ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), o0Var.f258278s, o0Var.f258280u).x(iOptInt, appId, arrayList2)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj = objArr[0];
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appstorage.IAppBrandKVStorage.ErrorType");
            n1 n1Var = (n1) obj;
            n1 n1Var2 = n1.NONE;
            if (n1Var == n1Var2) {
                Object obj2 = objArr[1];
                if (obj2 == null) {
                    obj2 = "";
                }
                str = (String) obj2;
            } else {
                str = "";
            }
            linkedHashMap.put("data", str);
            str2 = "Null";
            if (n1Var == n1Var2) {
                Object obj3 = objArr[2];
                str2 = (String) (obj3 != null ? obj3 : "Null");
            }
            linkedHashMap.put("dataType", str2);
            arrayList.add(linkedHashMap);
        }
        HashMap map = new HashMap();
        map.put("dataList", arrayList);
        String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        String strT = jsapi.t("ok", map);
        kotlin.jvm.internal.o.f(strT, "makeReturnJson(...)");
        return strT;
    }

    public final String b(com.tencent.mm.plugin.appbrand.jsapi.j0 jsapi, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        if (lVar == null) {
            return "";
        }
        if (jSONObject == null) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = jsapi.u(str2, jSONObject2);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        int iOptInt = jSONObject.optInt("storageId");
        if (z1.c(iOptInt)) {
            str3 = TextUtils.isEmpty(null) ? "fail:nonexistent storage space" : null;
            str2 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 800001);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = jsapi.u(str2, jSONObject3);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        String appId = lVar.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        if (x8.K0(appId)) {
            str3 = TextUtils.isEmpty(null) ? "fail:invalid appid" : null;
            str2 = str3 != null ? str3 : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 1005);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            String strU3 = jsapi.u(str2, jSONObject4);
            kotlin.jvm.internal.o.f(strU3, "makeReturnJson(...)");
            return strU3;
        }
        o0 o0Var = (o0) lVar.b(o0.class);
        if (o0Var == null) {
            m2.e("MicroMsg.AppBrandBatchStorageApiOp", "invoke with appId[%s] , NULL sysConfig", lVar.getAppId());
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str3 != null ? str3 : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 4);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            String strU4 = jsapi.u(str2, jSONObject5);
            kotlin.jvm.internal.o.f(strU4, "makeReturnJson(...)");
            return strU4;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("kvList");
        if (jSONArrayOptJSONArray == null) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put("errno", 101);
            } catch (Exception e26) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
            }
            String strU5 = jsapi.u(str2, jSONObject6);
            kotlin.jvm.internal.o.f(strU5, "makeReturnJson(...)");
            return strU5;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObject7 = jSONArrayOptJSONArray.getJSONObject(i16);
            String strOptString = jSONObject7.optString("key");
            String strOptString2 = jSONObject7.optString("data");
            String strOptString3 = jSONObject7.optString("dataType");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            arrayList.add(new o1(strOptString, strOptString2, strOptString3));
        }
        n1 n1VarR = ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), o0Var.f258278s, o0Var.f258280u).r(iOptInt, appId, arrayList);
        String strQ = jsapi.q(null, n1VarR == n1.NONE ? f51.f.f225946a : n1VarR == n1.QUOTA_REACHED ? f51.i.f225978b : f51.i.f225977a, null);
        kotlin.jvm.internal.o.f(strQ, "makeReturnJson(...)");
        return strQ;
    }
}
