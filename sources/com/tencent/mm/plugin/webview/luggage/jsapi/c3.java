package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public class c3 extends s5 {
    @Override // zc.c
    public String b() {
        return "previewVideo";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameJsApiPreviewVideo", "invoke", null);
        if (x8.K0(bVar.f443392b.f380908c.optString(gl.d4.COL_LOCALID))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameJsApiPreviewVideo", "data is invalid", null);
            bVar.c("invalid_data", null);
            return;
        }
        String strOptString = bVar.f443392b.f380908c.optString(gl.d4.COL_LOCALID);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameJsApiPreviewVideo", "localId:%s", strOptString);
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d;
        mMActivity.mmSetOnActivityResultCallback(new b3(this, bVar, mMActivity));
        Intent intent = new Intent();
        if ((strOptString == null ? "" : strOptString).trim().startsWith("weixin://bgmixid/")) {
            if (strOptString == null) {
                strOptString = "";
            }
            intent.putExtra("game_bg_mix_fake_local_id", strOptString.trim());
            oq4.l.n(mMActivity, "game", ".media.background.GameFakeVideoUI", intent, hashCode() & 65535);
            return;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemA = com.tencent.mm.plugin.webview.luggage.util.g.a(strOptString);
        if (webViewJSSDKFileItemA == null || TextUtils.isEmpty(webViewJSSDKFileItemA.f172706g) || !w6.k(webViewJSSDKFileItemA.f172706g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameJsApiPreviewVideo", "the item is null or the File item not exist for localId: %s", strOptString);
            bVar.c("fail", null);
        } else {
            intent.putExtra("key_video_path", webViewJSSDKFileItemA.f172706g);
            oq4.l.n(mMActivity, "card", ".ui.CardGiftVideoUI", intent, hashCode() & 65535);
        }
    }
}
