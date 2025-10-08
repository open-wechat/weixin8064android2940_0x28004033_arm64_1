package com.tencent.mm.plugin.game.luggage.jsapi;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes.dex */
public final class j5 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "showToast";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (q5Var == null || context == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
        }
        String strOptString = jSONObjectE.optString("status");
        String strOptString2 = jSONObjectE.optString("word");
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            q5Var.a("invalid_params", null);
            return;
        }
        boolean zOptBoolean = jSONObjectE.optBoolean("needBlock", false);
        int iOptInt = jSONObjectE.optInt("timeout", 10);
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1867169789:
                    if (strOptString.equals(oa.b.SUCCESS)) {
                        u7.h(context, strOptString2);
                        q5Var.a(null, null);
                        break;
                    }
                    break;
                case 3135262:
                    if (strOptString.equals("fail")) {
                        u7.g(context, strOptString2);
                        q5Var.a(null, null);
                        break;
                    }
                    break;
                case 336650556:
                    if (strOptString.equals("loading")) {
                        com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(context, strOptString2, !zOptBoolean, 3, new i5(q5Var));
                        Dialog dialog = com.tencent.mm.plugin.game.luggage.m.f131435a;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        com.tencent.mm.plugin.game.luggage.m.f131435a = r3VarG;
                        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
                        t0Var.getClass();
                        t0Var.z(new h5(r3VarG, q5Var), iOptInt * 1000, false);
                        break;
                    }
                    break;
                case 1940070258:
                    if (strOptString.equals("dismissloading")) {
                        Dialog dialog2 = com.tencent.mm.plugin.game.luggage.m.f131435a;
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                        com.tencent.mm.plugin.game.luggage.m.f131435a = null;
                        q5Var.a(null, null);
                        break;
                    }
                    break;
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
