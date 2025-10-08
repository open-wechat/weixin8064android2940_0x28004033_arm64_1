package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b0 extends s5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME;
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
        int i16;
        Boolean bool;
        Boolean bool2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "invoke", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sourceType");
        if (jSONArrayOptJSONArray != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "sourceType = " + jSONArrayOptJSONArray.toString(), null);
            i16 = 0;
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                if (jSONArrayOptJSONArray.optString(i17).equals(FFmpegMetadataRetriever.METADATA_KEY_ALBUM)) {
                    i16 |= 1;
                } else if (jSONArrayOptJSONArray.optString(i17).equals("camera")) {
                    i16 |= 2;
                }
            }
        } else {
            i16 = 0;
        }
        if (i16 == 0) {
            i16 = 3;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "real scene = %d", Integer.valueOf(i16));
        if (i16 == 2) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Activity activity = (Activity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d;
            ((g70.f) jVar).getClass();
            if (!pp4.u.a(activity, "android.permission.CAMERA", 113, "", "")) {
                bVar.c("android_permission_denied", null);
                return;
            }
        }
        int iOptInt = jSONObject.optInt("count", 0);
        Boolean bool3 = Boolean.FALSE;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sizeType");
        if (jSONArrayOptJSONArray2 != null) {
            bool = bool3;
            for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                if (jSONArrayOptJSONArray2.optString(i18).equals("original")) {
                    bool3 = Boolean.TRUE;
                } else if (jSONArrayOptJSONArray2.optString(i18).equals("compressed")) {
                    bool = Boolean.TRUE;
                }
            }
        } else {
            bool = bool3;
        }
        int i19 = 7;
        if (bool3.booleanValue() && !bool.booleanValue()) {
            bool2 = Boolean.TRUE;
        } else if (bool3.booleanValue() || !bool.booleanValue()) {
            bool2 = Boolean.FALSE;
            i19 = 8;
        } else {
            bool2 = Boolean.FALSE;
        }
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_capture", i16);
        intent.putExtra("key_pick_local_pic_count", iOptInt);
        intent.putExtra("key_pick_local_pic_query_source_type", i19);
        intent.putExtra("key_pick_local_pic_send_raw", bool2);
        intent.putExtra("query_media_type", 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "doChooseImage: realScene: %d, count: %d, querySourceType: %d, sendRaw: %b", Integer.valueOf(i16), Integer.valueOf(iOptInt), Integer.valueOf(i19), bool2);
        ((MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d).mmSetOnActivityResultCallback(new a0(this, bVar));
        oq4.l.o(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, "webview", ".ui.tools.OpenFileChooserUI", intent, hashCode() & 65535, false);
    }
}
