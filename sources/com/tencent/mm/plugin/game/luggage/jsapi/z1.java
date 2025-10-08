package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "openFinderPostView";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderPostView", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        try {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.s(context, jSONObjectE.toString(), 1, new y1(this));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", 100);
                jSONObject.put(StateEvent.Name.MESSAGE, "post successful");
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderPostView", e16, "OpenFinderPostViewTask exception", new Object[0]);
            }
            q5Var.a(null, jSONObject);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderPostView", e17, "OpenFinderPostViewTask exception", new Object[0]);
            q5Var.a("post cancel", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
