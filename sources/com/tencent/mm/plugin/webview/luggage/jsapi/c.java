package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.km3;
import wq4.us3;

/* loaded from: classes6.dex */
public abstract class c extends r5 {
    @Override // zc.c
    public String b() {
        return f();
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) throws JSONException {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        TransferRequestInfo transferRequestInfo = null;
        if (jSONObjectE == null || context == null || q5Var == null) {
            if (q5Var != null) {
                q5Var.a("invalid_params", null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePrefetchJsApiTransferRequestBase", "[game-web-prefetch] " + f() + " invokeInOwn, data: " + jSONObjectE, null);
        jSONObjectE.put("type", g());
        sj1.y yVar = (sj1.y) rg0.j1.s(sj1.y.class);
        b bVar = new b(q5Var, this);
        vk1.m mVar = (vk1.m) yVar;
        mVar.getClass();
        try {
            TransferRequestInfo transferRequestInfo2 = new TransferRequestInfo();
            transferRequestInfo2.f88494d = jSONObjectE.optInt("type", -1);
            transferRequestInfo2.f88495e = jSONObjectE.optString("h5Url");
            transferRequestInfo2.f88496f = jSONObjectE.optString("scope");
            us3 us3Var = new us3();
            transferRequestInfo2.f88498h = us3Var;
            us3Var.f411925d = jSONObjectE.optString("reqUrl");
            transferRequestInfo2.f88498h.f411927f = jSONObjectE.optInt("cgiCmdId");
            JSONObject jSONObjectOptJSONObject = jSONObjectE.optJSONObject("reqBody");
            transferRequestInfo2.f88498h.f411926e = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "";
            transferRequestInfo2.f88498h.f411929h = jSONObjectE.optInt(oa.b.METHOD);
            transferRequestInfo2.f88501n = jSONObjectE.optBoolean("needVerifySignature", false);
            transferRequestInfo2.f88499i = jSONObjectE.optBoolean("is_security_check", false);
            if (jSONObjectE.has("signText") && !x8.K0(jSONObjectE.optString("signText"))) {
                String str2 = "|" + kc.a() + "|" + ((jSONObjectE.has("shortPrefix") && transferRequestInfo2.f88495e.contains(jSONObjectE.optString("shortPrefix"))) ? jSONObjectE.optString("shortPrefix") : jSONObjectE.optString("h5Url"));
                String strC = com.tencent.mm.network.j.f67910e.c(jSONObjectE.optString("signText") + str2);
                if (!x8.K0(strC)) {
                    String strEncodeToString = Base64.encodeToString(strC.getBytes(StandardCharsets.ISO_8859_1), 2);
                    km3 km3Var = new km3();
                    km3Var.f403255d = jSONObjectE.optString("signSignatureHeaderKey", "X-WXGAME-TRANSFER-SIGATURE");
                    km3Var.f403256e = strEncodeToString;
                    transferRequestInfo2.f88498h.f411928g.push(km3Var);
                    km3 km3Var2 = new km3();
                    km3Var2.f403255d = jSONObjectE.optString("signSuffixHeaderKey", "X-WXGAME-TRANSFER-SIGATURE-SUFFIX");
                    km3Var2.f403256e = str2;
                    transferRequestInfo2.f88498h.f411928g.push(km3Var2);
                }
            }
            String strOptString = jSONObjectE.optString("header");
            if (!x8.K0(strOptString)) {
                JSONObject jSONObject = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString2 = jSONObject.optString(next);
                    km3 km3Var3 = new km3();
                    km3Var3.f403255d = next;
                    km3Var3.f403256e = strOptString2;
                    transferRequestInfo2.f88498h.f411928g.push(km3Var3);
                }
            }
            transferRequestInfo = transferRequestInfo2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TransferRequestInfo", e16, "parseTransferRequestInfo from json exception", new Object[0]);
        }
        mVar.c(transferRequestInfo, bVar);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public abstract String f();

    public abstract int g();
}
