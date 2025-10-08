package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g0 extends s5 {

    /* renamed from: e, reason: collision with root package name */
    public zc.b f172281e;

    /* renamed from: f, reason: collision with root package name */
    public MMActivity f172282f;

    /* renamed from: g, reason: collision with root package name */
    public final v9 f172283g = new f0(this);

    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.media.x3.NAME;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "invoke", null);
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d;
        this.f172282f = mMActivity;
        this.f172281e = bVar;
        if (mMActivity == null) {
            h("fail", null);
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String strOptString = jSONObject.optString("sourceType");
        boolean z16 = x8.f182599a;
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject.optString("mediaType", "");
        int iMin = Math.min(jSONObject.optInt("maxDuration", 10), 10);
        String strOptString3 = jSONObject.optString("camera", "");
        int iOptInt = jSONObject.optInt("count", 1);
        String strOptString4 = jSONObject.optString("sizeType", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "doChooseMedia sourceType:%s, mediaType:%s, maxDuration:%d, camera:%s, count:%d, sizeType:%s", strOptString, strOptString2, Integer.valueOf(iMin), strOptString3, Integer.valueOf(iOptInt), strOptString4);
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_count", iOptInt);
        intent.putExtra("key_pick_local_media_duration", iMin <= 0 ? 10 : iMin);
        intent.putExtra("query_media_type", 3);
        intent.putExtra("key_pick_local_media_video_type", 2);
        intent.putExtra("key_pick_local_media_sight_type", strOptString2);
        intent.putExtra("key_pick_local_pic_query_source_type", strOptString4.contains("original") ^ strOptString4.contains("compressed") ? 7 : 8);
        Boolean boolValueOf = Boolean.valueOf(!strOptString4.contains("compressed"));
        if (!strOptString4.contains("original") && !strOptString4.contains("compressed")) {
            boolValueOf = Boolean.FALSE;
        }
        intent.putExtra("key_pick_local_pic_send_raw", boolValueOf);
        if (x8.K0(strOptString)) {
            strOptString = "album|camera";
        }
        if (strOptString.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM) && strOptString.contains("camera")) {
            new com.tencent.mm.ui.tools.m5(this.f172282f).a(null, new c0(this), new d0(this, strOptString3, intent), new e0(this));
            return;
        }
        if (strOptString.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM)) {
            f(intent);
        } else if (strOptString.contains("camera")) {
            g(strOptString3, intent);
        } else {
            h("sourceType_error", null);
        }
    }

    public final void f(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMediaFromAlbum", null);
        intent.putExtra("key_pick_local_pic_capture", 4096);
        this.f172282f.mmSetOnActivityResultCallback(this.f172283g);
        oq4.l.o(this.f172282f, "webview", ".ui.tools.OpenFileChooserUI", intent, hashCode() & 65535, false);
    }

    public final void g(String str, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMediaFromCamera", null);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        MMActivity mMActivity = this.f172282f;
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(mMActivity, "android.permission.CAMERA", 119, "", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", " checkPermission checkcamera[%b]", Boolean.valueOf(zA));
        if (!zA) {
            h("no_user_permission", null);
            return;
        }
        intent.putExtra("key_pick_local_pic_capture", str.equals("front") ? 16 : 256);
        this.f172282f.mmSetOnActivityResultCallback(this.f172283g);
        oq4.l.o(this.f172282f, "webview", ".ui.tools.OpenFileChooserUI", intent, hashCode() & 65535, false);
    }

    public final void h(String str, HashMap map) {
        zc.b bVar = this.f172281e;
        if (bVar != null) {
            bVar.b(str, map);
        }
        this.f172281e = null;
        this.f172282f = null;
    }
}
