package com.tencent.mm.plugin.game.luggage.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nc;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {

    /* renamed from: g, reason: collision with root package name */
    public static final String f131306g = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_MONTH) + "haowan/";

    /* renamed from: h, reason: collision with root package name */
    public static final int f131307h = 62784;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f131308e;

    /* renamed from: f, reason: collision with root package name */
    public DialogInterface.OnCancelListener f131309f;

    @Override // zc.c
    public String b() {
        return "chooseHaowanMedia";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        int iOptInt = jSONObjectE.optInt("mediaType", 3);
        jSONObjectE.optString("mediaTag");
        int iOptInt2 = jSONObjectE.optInt("limitCount", 9);
        int iOptInt3 = jSONObjectE.optInt("galleryType");
        JSONArray jSONArrayOptJSONArray = jSONObjectE.optJSONArray("albumInfos");
        boolean zOptBoolean = jSONObjectE.optBoolean("ignoreVideoPreview", true);
        int iOptInt4 = jSONObjectE.optInt("sourceSceneId");
        Intent intent = new Intent();
        intent.putExtra("key_can_select_video_and_pic", true);
        intent.putExtra("key_send_raw_image", false);
        ((MMActivity) context).mmSetOnActivityResultCallback(new m(this, q5Var, context));
        intent.putExtra("max_select_count", iOptInt2);
        intent.putExtra("query_source_type", 15);
        intent.putExtra("query_media_type", iOptInt);
        intent.putExtra("show_header_view", false);
        intent.addFlags(67108864);
        if (jSONArrayOptJSONArray != null) {
            intent.putExtra("game_haowan_local_albums_info", jSONArrayOptJSONArray.toString());
        }
        intent.putExtra("game_haowan_ignore_video_preview", zOptBoolean);
        intent.putExtra("game_haowan_source_scene_id", iOptInt4);
        int i16 = f131307h;
        if (iOptInt3 == 2) {
            oq4.l.n(context, "game", ".media.GameTabGalleryUI", intent, i16);
        } else {
            if (iOptInt3 != 1) {
                q5Var.a("galleryType is invalid", null);
                return;
            }
            oq4.l.n(context, "game", ".media.GamePublishGalleryUI", intent, i16);
        }
        ((Activity) context).overridePendingTransition(nc.f196245a, nc.f196246b);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
