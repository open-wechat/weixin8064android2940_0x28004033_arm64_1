package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y8 extends f {
    private static final int CTRL_INDEX = 1209;
    private static final String NAME = "openCTID";

    /* renamed from: g, reason: collision with root package name */
    public static final int f79012g = je.a.a(new v8(null));

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        Activity activityU;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        c0 c0Var = (c0) lVar;
        if (c0Var != null) {
            AppBrandRuntime runtime = c0Var.getRuntime();
            if (runtime == null || (activityU = runtime.U()) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiOpenCTID", "invoke, activity is null", null);
                String str6 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 4);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                c0Var.a(i16, u(str6, jSONObject2));
                return;
            }
            if (jSONObject == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiOpenCTID", "invoke, data is null", null);
                str4 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                str5 = str4 != null ? str4 : "";
                String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 101);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                c0Var.a(i16, u(str5, jSONObject3));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenCTID", "invoke, data: " + jSONObject, null);
                x8 x8Var = new x8(this, jSONObject, c0Var, i16);
                String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                String strOptString = vs4.c.a() ? jSONObject.optString("miniProgramID") : null;
                if (strOptString == null) {
                    strOptString = c0Var.getAppId();
                }
                if (strOptString == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiOpenCTID", "invoke, miniProgramID is null", null);
                    str4 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str5 = str4 != null ? str4 : "";
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("errno", 4);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                    }
                    c0Var.a(i16, u(str5, jSONObject4));
                } else {
                    String str10 = (String) x8Var.invoke("orgID");
                    if (str10 != null && (str = (String) x8Var.invoke("businessID")) != null && (str2 = (String) x8Var.invoke("bizSeq")) != null && (str3 = (String) x8Var.invoke("type")) != null) {
                        String str11 = (String) x8Var.invoke("miniProgramPlatformID");
                        if (str11 != null) {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName("cn.cyberIdentity.certification", "cn.wh.project.view.v.authorization.WAuthActivity"));
                            intent.setFlags(8388608);
                            intent.putExtra("orgID", str10);
                            intent.putExtra("appID", str);
                            intent.putExtra("bizSeq", str2);
                            intent.putExtra("type", str3);
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("miniProgramID", strOptString);
                            jSONObject5.put("miniProgramPlatformID", str11);
                            String strOptString2 = jSONObject.optString("authToken");
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            jSONObject5.put("authToken", strOptString2);
                            String strOptString3 = jSONObject.optString("signature");
                            jSONObject5.put("signature", strOptString3 == null ? "" : strOptString3);
                            intent.putExtra("extras", jSONObject5.toString());
                            intent.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, com.tencent.mm.sdk.platformtools.a3.f181961b);
                            if (com.tencent.mm.sdk.platformtools.x8.I0(activityU, intent, true, false)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenCTID", "invoke, intent: " + intent.getExtras(), null);
                                w8 w8Var = new w8(activityU, c0Var, i16, this);
                                ue.h.a(activityU).f372524c.add(w8Var);
                                try {
                                    int i17 = f79012g;
                                    ArrayList arrayList = new ArrayList();
                                    ThreadLocal threadLocal = je0.c.f279565a;
                                    arrayList.add(Integer.valueOf(i17));
                                    arrayList.add(intent);
                                    Collections.reverse(arrayList);
                                    ie0.a.k(activityU, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/JsApiOpenCTID", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentWithExtra;Lorg/json/JSONObject;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                                    return;
                                } catch (Exception e19) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiOpenCTID", e19, "invoke, startActivityForResult fail", new Object[0]);
                                    ue.h.a(activityU).f372524c.remove(w8Var);
                                    c0Var.a(i16, C());
                                    return;
                                }
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenCTID", "invoke, intent not available", null);
                            c0Var.a(i16, C());
                        }
                    }
                }
            }
        }
    }

    public final String C() {
        Map mapJ = ph5.c1.j(new oh5.l("resultCode", "C0412002"), new oh5.l("resultDesc", "\u56fd\u5bb6\u7f51\u7edc\u8eab\u4efd\u8ba4\u8bc1App\u5c1a\u672a\u5b89\u88c5"));
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!(mapJ instanceof HashMap)) {
            mapJ = new HashMap(mapJ);
        }
        mapJ.put("errno", 0);
        return t("ok", mapJ);
    }
}
