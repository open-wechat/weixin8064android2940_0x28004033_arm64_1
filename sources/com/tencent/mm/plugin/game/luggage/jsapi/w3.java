package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "requestOverlayPermission";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("desc", com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47976fb2)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47976fb2);
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ret", 0);
            } catch (JSONException unused2) {
                jSONObject2 = null;
            }
            q5Var.a(null, jSONObject2);
            return;
        }
        v3 v3Var = new v3(this, q5Var);
        h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String strA = po4.a.a();
        ((g70.f) iVar).getClass();
        RequestFloatWindowPermissionDialog.J6(context2, strOptString, v3Var, true, strA);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
