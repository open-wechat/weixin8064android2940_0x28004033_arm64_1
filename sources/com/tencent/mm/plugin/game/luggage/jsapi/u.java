package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "delMiniGameVideo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (q5Var == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("input data is invalidate", null);
            return;
        }
        String strOptString = jSONObjectE.optString("videoId");
        if (strOptString == null || strOptString.length() == 0) {
            q5Var.a("input data is invalidate", null);
            return;
        }
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strOptString);
        ((yu2.d) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).G0(arrayList);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
