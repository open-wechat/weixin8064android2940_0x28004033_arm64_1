package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class wb extends f {
    public static final int CTRL_INDEX = 1536;
    public static final String NAME = "resolveExternalFileRefs";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        ArrayList arrayList;
        Iterator it;
        f51.d dVar;
        f51.d dVar2;
        String str2;
        JSONArray jSONArrayOptJSONArray;
        String str3;
        String str4;
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (t8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "env is null", null);
            return;
        }
        if (t8Var.getFileSystem() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "fileSystem is null", null);
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str4 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str4, jSONObject2));
            return;
        }
        AppBrandRuntime runtime = t8Var.getRuntime();
        AppBrandInitConfig appBrandInitConfigA0 = runtime != null ? runtime.a0() : null;
        AppBrandInitConfigLU appBrandInitConfigLU = appBrandInitConfigA0 instanceof AppBrandInitConfigLU ? (AppBrandInitConfigLU) appBrandInitConfigA0 : null;
        if (appBrandInitConfigLU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "initConfig is null", null);
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str4 = str3 != null ? str3 : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str4, jSONObject3));
            return;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = appBrandInitConfigLU.D;
        if (com.tencent.mm.sdk.platformtools.x8.K0(appBrandLaunchReferrer != null ? appBrandLaunchReferrer.f72907t : null)) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "externalFileRefs is empty", null);
            str = TextUtils.isEmpty("fail:externalFileRefs empty") ? "fail:internal error" : "fail:externalFileRefs empty";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, u(str, jSONObject4));
            return;
        }
        try {
            JSONObject jSONObject5 = new JSONObject(appBrandInitConfigLU.D.f72907t);
            if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("fileRefKeys")) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                int length = jSONArrayOptJSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    Object obj = jSONArrayOptJSONArray.get(i17);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    arrayList.add((String) obj);
                }
            }
            if (com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "fileRefKeys is empty", null);
                String str8 = TextUtils.isEmpty("fail:fileRefKeys empty") ? "fail:jsapi invalid request data" : "fail:fileRefKeys empty";
                String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject6 = new JSONObject();
                try {
                    jSONObject6.put("errno", 101);
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                }
                t8Var.a(i16, u(str8, jSONObject6));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsApiResolveExternalFileRefs", "resolveExternalFileRefs, fileRefKeys:" + arrayList + ", externalFileRefs:" + jSONObject5, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            kotlin.jvm.internal.o.d(arrayList);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                String str10 = (String) it5.next();
                JSONObject jSONObjectOptJSONObject = jSONObject5.optJSONObject(str10);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strOptString);
                    String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(strOptString2);
                    if (extensionFromMimeType == null) {
                        extensionFromMimeType = "";
                    }
                    zc1.e0 e0Var = new zc1.e0();
                    com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = t8Var.getFileSystem();
                    kotlin.jvm.internal.o.d(fileSystem);
                    it = it5;
                    com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCreateTempFileFrom = fileSystem.createTempFileFrom(r6Var, extensionFromMimeType, false, e0Var);
                    kotlin.jvm.internal.o.f(i1VarCreateTempFileFrom, "createTempFileFrom(...)");
                    if (i1VarCreateTempFileFrom == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                        Object value = e0Var.f443487a;
                        kotlin.jvm.internal.o.f(value, "value");
                        str2 = (String) value;
                        dVar2 = f51.f.f225946a;
                        linkedHashMap.put(str10, ph5.c1.i(new oh5.l(ConstantsKinda.INTENT_LITEAPP_PATH, str2), new oh5.l("errno", Integer.valueOf(dVar2.f225937a)), new oh5.l("errMsg", dVar2.f225938b)));
                        it5 = it;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "createTempFile failed, fileOpResult:" + i1VarCreateTempFileFrom + ", fileRefKey:" + str10 + ", fileRef:" + jSONObjectOptJSONObject, null);
                        dVar = !r6Var.m() ? f51.e.f225939a : !r6Var.h() ? f51.e.f225944f : f51.e.f225940b;
                    }
                } else {
                    it = it5;
                    dVar = new f51.d(1300022, "fail:fileRefKey not found");
                }
                dVar2 = dVar;
                str2 = "";
                linkedHashMap.put(str10, ph5.c1.i(new oh5.l(ConstantsKinda.INTENT_LITEAPP_PATH, str2), new oh5.l("errno", Integer.valueOf(dVar2.f225937a)), new oh5.l("errMsg", dVar2.f225938b)));
                it5 = it;
            }
            String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
            linkedHashMap.put("errno", 0);
            t8Var.a(i16, t("ok", linkedHashMap));
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.JsApiResolveExternalFileRefs", "externalFileRefs is invalid, " + e26.getMessage(), null);
            str = TextUtils.isEmpty("fail:externalFileRefs invalid") ? "fail:internal error" : "fail:externalFileRefs invalid";
            String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject7 = new JSONObject();
            try {
                jSONObject7.put("errno", 4);
            } catch (Exception e27) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e27);
            }
            t8Var.a(i16, u(str, jSONObject7));
        }
    }
}
