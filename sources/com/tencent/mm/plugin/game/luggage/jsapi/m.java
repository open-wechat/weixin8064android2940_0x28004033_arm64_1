package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m implements v9 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131299d;

    /* renamed from: e */
    public final /* synthetic */ Context f131300e;

    /* renamed from: f */
    public final /* synthetic */ o f131301f;

    public m(o oVar, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, Context context) {
        this.f131301f = oVar;
        this.f131299d = q5Var;
        this.f131300e = context;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == o.f131307h) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("key_video_info");
                if (x8.K0(stringExtra)) {
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
                    if (!x8.L0(stringArrayListExtra)) {
                        o oVar = this.f131301f;
                        Context context = this.f131300e;
                        oVar.f131309f = new n(oVar);
                        oVar.f131308e = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.g6v), true, false, oVar.f131309f);
                        ((rd5.t0) rd5.t0.f344539d).g(new l(this, stringArrayListExtra, intent));
                    } else if (intent.getBooleanExtra("key_game_haowan_text", false)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type", 3);
                            jSONObject.put("appId", intent.getStringExtra("key_game_video_appid"));
                            jSONObject.put("appName", intent.getStringExtra("key_game_video_appname"));
                        } catch (JSONException unused) {
                        }
                        this.f131299d.a(null, jSONObject);
                    } else {
                        this.f131299d.a("cancel", null);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseHaowanMedia", "video, result: %s", stringExtra);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("type", 2);
                        if (intent.getBooleanExtra("key_game_video_encode_json_array", false)) {
                            jSONObject2.put("localIds", new JSONArray(stringExtra));
                        } else {
                            jSONObject2.put("localIds", stringExtra);
                        }
                        jSONObject2.put("appId", intent.getStringExtra("key_game_video_appid"));
                        jSONObject2.put("appName", intent.getStringExtra("key_game_video_appname"));
                        jSONObject2.put("transInfo", intent.getStringExtra("key_game_trans_info"));
                        jSONObject2.put("pageType", intent.getIntExtra("key_game_video_page_type", 0));
                    } catch (JSONException unused2) {
                    }
                    this.f131299d.a(null, jSONObject2);
                }
            } else {
                this.f131299d.a("cancel", null);
            }
            ((MMActivity) this.f131300e).mmSetOnActivityResultCallback(null);
        }
    }
}
