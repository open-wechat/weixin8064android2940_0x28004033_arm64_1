package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e5 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "showDialog";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (q5Var == null || context == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObjectE.optString("desc");
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString3 = jSONObjectE.optString("confirmText");
        String strOptString4 = jSONObjectE.optString("cancelText");
        if (x8.K0(strOptString3) && x8.K0(strOptString4)) {
            q5Var.a("invalid_params", null);
            return;
        }
        boolean zOptBoolean = jSONObjectE.optBoolean("dark", false);
        boolean zOptBoolean2 = jSONObjectE.optBoolean("outSideCancel", false);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.t(strOptString);
        r1Var.p(zOptBoolean);
        r1Var.g(strOptString2);
        r1Var.a(zOptBoolean2);
        if (!x8.K0(strOptString3)) {
            r1Var.n(strOptString3);
            r1Var.l(new b5(q5Var));
        }
        if (!x8.K0(strOptString4)) {
            r1Var.j(strOptString4);
            r1Var.i(new c5(q5Var));
        }
        if (zOptBoolean2) {
            r1Var.e(new d5(q5Var));
        }
        r1Var.o();
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
