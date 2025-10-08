package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class u2 extends s5 {
    @Override // zc.c
    public String b() {
        return "openUrlWithExtraWebview";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenUrlWithExtraWebview", "invokeInOwn", null);
        String strOptString = bVar.f443392b.f380908c.optString("url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenUrlWithExtraWebview", "url: %s", strOptString);
        if (x8.K0(strOptString)) {
            bVar.c("fail", null);
            return;
        }
        Uri uri = Uri.parse(strOptString);
        String queryParameter = uri.getQueryParameter("not_in_game_luggage");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (!queryParameter.equals("1") && (uri.getHost() == null || uri.getHost().equals(w9.a(R.string.fxy)))) {
            com.tencent.mm.sdk.platformtools.x3.h(new t2(this, strOptString, bVar));
            bVar.a();
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strOptString);
            oq4.l.j(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, "webview", ".ui.tools.WebViewUI", intent, null);
            bVar.a();
        }
    }
}
