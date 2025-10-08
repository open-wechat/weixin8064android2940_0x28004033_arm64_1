package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j5 extends s5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws NumberFormatException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeLine", "invoke", null);
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d;
        if (mMActivity == null || mMActivity.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShareTimeLine", "activity is null or finish", null);
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("link");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareTimeLine", "link is null", null);
            bVar.c("invalid_params", null);
            return;
        }
        String strOptString2 = jSONObject.optString("desc");
        if (strOptString2 != null) {
            if (strOptString2.startsWith("http://")) {
                strOptString2.substring(7);
            } else if (strOptString2.startsWith("https://")) {
                strOptString2.substring(8);
            }
        }
        String strOptString3 = jSONObject.optString("appid");
        String strOptString4 = jSONObject.optString("img_width");
        String strOptString5 = jSONObject.optString("img_height");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeLine", "doTimeline, rawUrl:[%s], shareUrl:[%s]", strOptString, strOptString);
        String strOptString6 = jSONObject.optString("type");
        String strOptString7 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString8 = jSONObject.optString("img_url");
        String strOptString9 = jSONObject.optString("src_username");
        String strOptString10 = jSONObject.optString("src_displayname");
        int iIntValue = -1;
        try {
            iIntValue = Integer.valueOf(strOptString4).intValue();
            Integer.valueOf(strOptString5);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_width", iIntValue);
        intent.putExtra("Ksnsupload_height", iIntValue);
        intent.putExtra("Ksnsupload_link", strOptString);
        intent.putExtra("Ksnsupload_title", strOptString7);
        intent.putExtra("Ksnsupload_imgurl", strOptString8);
        if (nt0.b2.E(strOptString9)) {
            intent.putExtra("src_username", strOptString9);
            intent.putExtra("src_displayname", strOptString10);
        }
        intent.putExtra("Ksnsupload_source", 1);
        intent.putExtra("Ksnsupload_type", 1);
        if (!x8.K0(strOptString6) && strOptString6.equals("music")) {
            intent.putExtra("ksnsis_music", true);
        }
        if (!x8.K0(strOptString6) && strOptString6.equals("video")) {
            intent.putExtra("ksnsis_video", true);
        }
        if (strOptString3 != null && strOptString3.length() > 0) {
            intent.putExtra("Ksnsupload_appid", strOptString3);
        }
        intent.putExtra("ShareUrlOriginal", strOptString);
        intent.putExtra("ShareUrlOpen", ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u());
        intent.putExtra("JsAppId", ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).K.b());
        intent.putExtra("need_result", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeLine", "doTimeline, start activity", null);
        mMActivity.mmSetOnActivityResultCallback(new i5(this, bVar, mMActivity));
        oq4.l.o(mMActivity, "sns", ".ui.SnsUploadUI", intent, hashCode() & 65535, false);
    }
}
