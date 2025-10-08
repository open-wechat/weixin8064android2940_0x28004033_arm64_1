package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class h extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "chatRoomAtMember";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            kotlin.jvm.internal.o.d(q5Var);
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("chatRoomName");
        String strOptString2 = jSONObjectE.optString("userName");
        String strOptString3 = jSONObjectE.optString("nickName");
        if (x8.K0(strOptString) || x8.K0(strOptString2) || x8.K0(strOptString3)) {
            kotlin.jvm.internal.o.d(q5Var);
            q5Var.a("invalid_params", null);
            return;
        }
        bu2.j0 j0Var = (bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class));
        j0Var.getClass();
        ((bu2.d) ((du2.g) bv4.n0.c(du2.g.class))).aa(strOptString2, new bu2.i0(j0Var, strOptString2, strOptString));
        kotlin.jvm.internal.o.d(q5Var);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
