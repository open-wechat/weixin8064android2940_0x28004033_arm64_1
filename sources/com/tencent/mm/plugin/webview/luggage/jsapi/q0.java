package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class q0 extends s5 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f172409e = null;

    @Override // zc.c
    public String b() {
        return "downloadImage";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownLoadImage", "data is null", null);
            q5Var.a("invalid_data", null);
            return;
        }
        String strOptString = jSONObjectE.optString("preVerifyAppId");
        String strOptString2 = jSONObjectE.optString("serverId");
        boolean z16 = x8.O(jSONObjectE.optString("isShowProgressTips", "0"), 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownLoadImage", "doDownLoadImage, appid is : %s, media id is : %s", strOptString, strOptString2);
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            q5Var.a("missing arguments", null);
            return;
        }
        o0 o0Var = new o0(this, strOptString2, q5Var);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().a(strOptString, strOptString2, o0Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownLoadImage", "doDownLoadImage, add cdn download task result : %b", Boolean.TRUE);
        if (z16) {
            this.f172409e = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.laq), true, true, new p0(this, o0Var, strOptString2, q5Var));
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
