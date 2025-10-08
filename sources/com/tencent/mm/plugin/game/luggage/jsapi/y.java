package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "downloadGameVideo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("videoUrl", "");
            if (x8.K0(strOptString)) {
                q5Var.a("videoUrl is null", null);
                return;
            }
            String strOptString2 = jSONObject.optString("thumbUrl", "");
            if (x8.K0(strOptString2)) {
                q5Var.a("thumbUrl is null", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("game_from", 11);
            intent.putExtra("video_url", strOptString);
            intent.putExtra("thumb_url", strOptString2);
            ((MMActivity) context).mmSetOnActivityResultCallback(new x(this, q5Var, context));
            oq4.l.n(context, "game", ".media.GameVideoDownloadUI", intent, 1137);
        } catch (JSONException unused) {
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
