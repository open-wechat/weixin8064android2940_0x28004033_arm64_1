package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i0 extends s5 {
    public static void f(zc.b bVar, int i16) {
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d;
        if (mMActivity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseVideo", "activity is null", null);
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("sourceType", "");
        String strOptString2 = jSONObject.optString("camera", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "doChooseVideo sourceType = %s, camera = %s, isVideoType:%d", strOptString, strOptString2, Integer.valueOf(i16));
        int iOptInt = jSONObject.optInt("maxDuration", 60);
        int i17 = strOptString.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM) ? 4096 : 0;
        if (strOptString.contains("camera")) {
            if (iOptInt <= 0) {
                bVar.c("fail", null);
                return;
            }
            i17 = strOptString2.equals("front") ? i17 | 16 : i17 | 256;
        }
        if (i17 == 0) {
            i17 = 4352;
        }
        if (i17 == 16 || i17 == 256 || i17 == 4352) {
            if (i16 == 1) {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                if (!pp4.u.a(mMActivity, "android.permission.CAMERA", 117, "", "")) {
                    return;
                }
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                if (!pp4.u.a(mMActivity, "android.permission.RECORD_AUDIO", 118, "", "")) {
                    return;
                }
            } else {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                if (!pp4.u.a(mMActivity, "android.permission.CAMERA", 115, "", "")) {
                    return;
                }
            }
        }
        int iOptInt2 = jSONObject.optInt("quality", 1);
        if (iOptInt2 != 0 && iOptInt2 != 1) {
            iOptInt2 = 1;
        }
        int i18 = iOptInt <= 60 ? iOptInt : 60;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "doChooseVideo real scene = %d, select count = %d, video quality = %d, duration = %d", Integer.valueOf(i17), 1, Integer.valueOf(iOptInt2), Integer.valueOf(i18));
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_capture", i17);
        intent.putExtra("key_pick_local_pic_count", 1);
        intent.putExtra("key_pick_local_pic_query_source_type", 7);
        intent.putExtra("key_pick_local_media_quality", iOptInt2);
        intent.putExtra("key_pick_local_media_duration", i18);
        intent.putExtra("query_media_type", 2);
        intent.putExtra("key_pick_local_media_video_type", i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "doChooseVideo: realScene: %d, count: %d, querySourceType: %d", Integer.valueOf(i17), 1, 7);
        mMActivity.mmSetOnActivityResultCallback(new h0(bVar, mMActivity));
        if (i16 == 1) {
            oq4.l.o(mMActivity, "webview", ".ui.tools.OpenFileChooserUI", intent, 45, false);
        } else {
            oq4.l.o(mMActivity, "webview", ".ui.tools.OpenFileChooserUI", intent, 32, false);
        }
    }

    @Override // zc.c
    public String b() {
        return "chooseVideo";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "invokeInOwn", null);
        f(bVar, 0);
    }
}
