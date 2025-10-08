package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "cancelHaowanPublish";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("empty_postId", null);
            return;
        }
        if (jSONObjectE.optBoolean("cancelAll")) {
            ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).da(null, true);
        } else {
            JSONArray jSONArrayOptJSONArray = jSONObjectE.optJSONArray("postIdList");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                q5Var.a("empty_postId", null);
                return;
            }
            ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).da(jSONArrayOptJSONArray, false);
        }
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
