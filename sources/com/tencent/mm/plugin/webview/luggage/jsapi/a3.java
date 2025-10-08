package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.tr3;
import wq4.ur3;

/* loaded from: classes.dex */
public class a3 extends s5 {
    @Override // zc.c
    public String b() {
        return "preVerifyJSAPI";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreVerify", "invokeInOwn", null);
        kk4.d0.m(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).s(), System.currentTimeMillis());
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("verifyAppId");
        String strOptString2 = jSONObject.optString("verifySignature");
        String strOptString3 = jSONObject.optString("verifyNonceStr");
        String strOptString4 = jSONObject.optString("verifyTimestamp");
        String strOptString5 = jSONObject.optString("verifySignType");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("verifyJsApiList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreVerify", "appid : %s, %s, %s, %s, %s", strOptString, strOptString2, strOptString3, strOptString4, strOptString5);
        String strU = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u();
        LinkedList linkedList = new LinkedList();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreVerify", "jsItem length %s", Integer.valueOf(jSONArrayOptJSONArray.length()));
            if (jSONArrayOptJSONArray.length() == 0) {
                bVar.c("checkJsApi:param is empty", null);
                return;
            }
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                String string = jSONArrayOptJSONArray.getString(i16);
                if (!x8.K0(string)) {
                    linkedList.add(string);
                }
            }
            if (x8.K0(strOptString) || linkedList.size() <= 0 || x8.K0(strU)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreVerify", "handlePreVerify wrong args, %s", strOptString);
                bVar.c("pre_verify_jsapi:fail_invalid_args", null);
                return;
            }
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new tr3();
            lVar.f66575b = new ur3();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-preverify";
            lVar.f66577d = x31.g.CTRL_INDEX;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            tr3 tr3Var = (tr3) oVarA.f66620a.f66594a;
            tr3Var.f410974d = strU;
            tr3Var.f410975e = strOptString;
            tr3Var.f410976f = linkedList;
            tr3Var.f410977g = strOptString4;
            tr3Var.f410978h = strOptString3;
            tr3Var.f410979i = strOptString2;
            tr3Var.f410980m = strOptString5;
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new z2(bVar, strOptString));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiPreVerify", "exception occur " + e16.getMessage(), null);
            bVar.a();
        }
    }
}
