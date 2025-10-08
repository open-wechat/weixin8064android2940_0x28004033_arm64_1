package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ec extends f {
    public static final int CTRL_INDEX = 1155;
    public static final String NAME = "rtosWatchQuickReply";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        c0 c0Var = (c0) lVar;
        Objects.toString(jSONObject);
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("action")) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRtosWatchQuickReply", "save quick reply.", null);
            IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(jSONObject != null ? jSONObject.toString() : null), dc.class);
            if (iPCString == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRtosWatchQuickReply", "invoke save fail.", null);
                if (c0Var != null) {
                    TextUtils.isEmpty("fail");
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", -1);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    c0Var.a(i16, u("fail", jSONObject2));
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRtosWatchQuickReply", "invoke save ok.", null);
            if (c0Var != null) {
                String string = iPCString.toString();
                String str2 = iPCString.f64406d;
                if (TextUtils.isEmpty(string)) {
                    string = str2;
                }
                if (string == null) {
                    string = "";
                }
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 0);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                c0Var.a(i16, u(string, jSONObject3));
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRtosWatchQuickReply", "unknown_action.", null);
            if (c0Var != null) {
                TextUtils.isEmpty("fail");
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("errno", -1);
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                c0Var.a(i16, u("fail", jSONObject4));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRtosWatchQuickReply", "get quick reply.", null);
        IPCString iPCString2 = (IPCString) com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCVoid(), cc.class);
        if (iPCString2 == null || com.tencent.mm.sdk.platformtools.x8.K0(iPCString2.f64406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRtosWatchQuickReply", "invoke get replyList fail", null);
            if (c0Var != null) {
                JSONObject jSONObject5 = new JSONObject();
                TextUtils.isEmpty("fail");
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    jSONObject5.put("errno", -1);
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                }
                c0Var.a(i16, u("fail", jSONObject5));
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("replyList", new JSONArray(iPCString2.toString()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRtosWatchQuickReply", "invoke get replyList ok.", null);
            if (c0Var != null) {
                TextUtils.isEmpty("ok");
                String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    jSONObject6.put("errno", 0);
                } catch (Exception e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                }
                c0Var.a(i16, u("ok", jSONObject6));
            }
        } catch (Exception e27) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiRtosWatchQuickReply", e27, "invoke get replyList fail.", new Object[0]);
            if (c0Var != null) {
                JSONObject jSONObject7 = new JSONObject();
                String str7 = TextUtils.isEmpty("fail") ? "decode json fail" : "fail";
                String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    jSONObject7.put("errno", -1);
                } catch (Exception e28) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e28);
                }
                c0Var.a(i16, u(str7, jSONObject7));
            }
        }
    }
}
