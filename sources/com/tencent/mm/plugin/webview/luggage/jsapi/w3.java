package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w3 extends s5 {

    /* renamed from: e */
    public static String f172461e;

    /* renamed from: f */
    public static int f172462f;

    @Override // zc.c
    public String b() {
        return "sendAppMessage";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(final Context context, String str, final q5 q5Var) {
        final JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            q5Var.a("data is null", null);
            return;
        }
        int iOptInt = jSONObject.optInt("sendAppMessageScene", 0);
        if (iOptInt == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendAppMessage", "favoriteUrl", null);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.plugin.webview.model.z zVar = new com.tencent.mm.plugin.webview.model.z();
            zVar.f173149a = jSONObject.optString("shareUrl");
            zVar.f173152d = jSONObject.optString("img_url");
            zVar.f173150b = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            zVar.f173151c = jSONObject.optString("desc");
            zVar.f173153e = jSONObject.optString("appid");
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            if (context != null && (context instanceof MMActivity)) {
                d4Var.f212565i = (Activity) context;
                d4Var.f212569m = 36;
            }
            d4Var.f212572p = new x3(this, q5Var);
            com.tencent.mm.plugin.webview.model.a0.a(doFavoriteEvent, zVar);
            doFavoriteEvent.e();
            if (doFavoriteEvent.f51438h.f212683a != 0) {
                q5Var.a("fail", null);
                return;
            }
            return;
        }
        if (iOptInt == 2) {
            nj4.u.b(context, jSONObject.optString("sourceUserName"), jSONObject.optString("shareUrl"), jSONObject, q5Var, null);
            return;
        }
        c9.a(jSONObject.optString("img_url"));
        HashMap map = new HashMap();
        map.put("img_url", jSONObject.optString("img_url"));
        map.put("desc", jSONObject.optString("desc"));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        map.put("url", jSONObject.optString("shareUrl"));
        map.put("srcUserName", jSONObject.optString("src_username"));
        map.put("srcDisplayname", jSONObject.optString("src_displayname"));
        map.put("appId", jSONObject.optString("appid"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendAppMessage", "sendAppMessage shareToFriend params:" + map, null);
        v9 v9Var = new v9() { // from class: com.tencent.mm.plugin.webview.luggage.jsapi.w3$$a
            @Override // com.tencent.mm.ui.qc
            public final void mmOnActivityResult(int i16, int i17, Intent intent) {
                q5 q5Var2 = q5Var;
                w3 w3Var = this.f172463d;
                w3Var.getClass();
                if (i16 == 1) {
                    JSONObject jSONObject2 = jSONObject;
                    String strOptString = jSONObject2.optString("appid");
                    if (i17 != -1) {
                        if (i17 == 0 || i17 == 1) {
                            q5Var2.a("cancel", null);
                            return;
                        } else {
                            q5Var2.a("fail", null);
                            return;
                        }
                    }
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
                    if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                        q5Var2.a(null, null);
                        return;
                    }
                    String stringExtra = intent.getStringExtra("Select_Conv_User");
                    String stringExtra2 = intent.getStringExtra("custom_send_text");
                    if (x8.K0(stringExtra)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendAppMessage", "toUser is null", null);
                        q5Var2.a("fail", null);
                        return;
                    }
                    String strOptString2 = jSONObject2.optString("img_url");
                    boolean zK0 = x8.K0(strOptString2);
                    Context context2 = context;
                    if (zK0) {
                        nj4.y.a(context2, strOptString, stringExtra, jSONObject2, stringExtra2);
                        return;
                    }
                    com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context2, "", context2.getResources().getString(R.string.yb), true, true, new y3(w3Var, strOptString2, q5Var2));
                    ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(strOptString2, new z3(w3Var, r3VarP, context2, strOptString, stringExtra, jSONObject2, stringExtra2, q5Var2));
                }
            }
        };
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        if (jSONObject.has("link")) {
            map.put("url", jSONObject.optString("link"));
        }
        oz4.a aVar = new oz4.a();
        aVar.o(ds2.v.f215831a.d(map));
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215817b = 1;
        rVar.f215818c = v9Var;
        rVar.f215819d.f215830a = 3;
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da((MMActivity) context, aVar, rVar);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
