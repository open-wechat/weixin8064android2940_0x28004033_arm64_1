package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.channels.j.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null || context == null || q5Var == null) {
            if (q5Var != null) {
                q5Var.a("invalid_params", null);
                return;
            }
            return;
        }
        String strOptString = jSONObjectE.optString("signText");
        if (x8.K0(strOptString)) {
            q5Var.a("signText is null", null);
            return;
        }
        String strOptString2 = jSONObjectE.optString("h5Url", "");
        if (jSONObjectE.has("shortPrefix")) {
            kotlin.jvm.internal.o.d(strOptString2);
            String strOptString3 = jSONObjectE.optString("shortPrefix");
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            if (wk5.n0.y(strOptString2, strOptString3, false)) {
                strOptString2 = jSONObjectE.optString("shortPrefix");
            }
        }
        String str2 = "|" + kc.a() + '|' + strOptString2;
        String strC = com.tencent.mm.network.j.f67910e.c(strOptString + str2);
        if (x8.K0(strC)) {
            q5Var.a("client signContent is null", null);
            return;
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        kotlin.jvm.internal.o.f(ISO_8859_1, "ISO_8859_1");
        byte[] bytes = strC.getBytes(ISO_8859_1);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        Object objEncodeToString = Base64.encodeToString(bytes, 2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("signature", objEncodeToString);
        jSONObject.put("suffix", str2);
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
