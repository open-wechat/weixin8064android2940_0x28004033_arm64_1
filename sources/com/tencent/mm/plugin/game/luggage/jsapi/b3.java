package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.g8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {

    /* renamed from: e, reason: collision with root package name */
    public final String f131188e = "JsApiOpenWebOnPC";

    @Override // zc.c
    public String b() {
        return "openWebOnPC";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        String str2 = this.f131188e;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "handleMsg!", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            if (q5Var != null) {
                q5Var.a("openWebOnPC:fail. empty params", null);
                return;
            }
            return;
        }
        String strOptString = jSONObjectE.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        String strOptString2 = jSONObjectE.optString("url", "");
        kotlin.jvm.internal.o.d(strOptString2);
        if (strOptString2.length() == 0) {
            if (q5Var != null) {
                q5Var.a("openWebOnPC:fail. url is nil or empty!", null);
                return;
            }
            return;
        }
        if (!((mx2.i) bv4.n0.c(mx2.i.class)).of()) {
            if (q5Var != null) {
                q5Var.a("openWebOnPCfail. canSendOpenCommand return fail!", null);
                return;
            }
            return;
        }
        if (g8.f175990d.e()) {
            if (q5Var != null) {
                q5Var.a("openWebOnPC:fail. call too frequently!", null);
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() == 0) {
            strOptString = strOptString2;
        }
        HandOffURL handOffURL = new HandOffURL(strOptString, strOptString2, "", 0, null, null, null, null, 248, null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "openUrlOnPc Success(send success) url:" + strOptString2 + ", title:" + strOptString, null);
        ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOffURL);
        if (q5Var != null) {
            q5Var.a(null, null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
