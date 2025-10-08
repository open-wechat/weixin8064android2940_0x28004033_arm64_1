package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import dl.jt;
import dl.mt;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class k4 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f131287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l4 f131289f;

    public k4(l4 l4Var, int i16, JSONObject jSONObject, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131289f = l4Var;
        this.f131287d = jSONObject;
        this.f131288e = q5Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            JSONObject jSONObject = this.f131287d;
            String strOptString = jSONObject.optString("appid");
            com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131288e;
            if (i17 != -1) {
                if (i17 == 0 || i17 == 1) {
                    q5Var.a("cancel", null);
                    return;
                } else {
                    q5Var.a("fail", null);
                    return;
                }
            }
            ArrayList<String> arrayList = new ArrayList<>();
            if (intent != null) {
                ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                arrayList = intent.getStringArrayListExtra("SendMsgUsernames");
            }
            if (arrayList == null || arrayList.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendGameNameCard", "mmOnActivityResult fail, toUser is null", null);
                q5Var.a("fail", null);
                return;
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (x8.K0(next) || next.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendGameNameCard", "toUser is null", null);
                } else {
                    Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(jSONObject.optString("img_url"));
                    this.f131289f.getClass();
                    lv2.b bVar = new lv2.b();
                    bVar.webpageUrl = jSONObject.optString("link");
                    bVar.extInfo = jSONObject.optString("review_data");
                    bVar.f300867a = jSONObject.optString("card_image_url");
                    bVar.f300868b = jSONObject.optString("card_nick_name");
                    bVar.f300869c = jSONObject.optString("card_desc");
                    bVar.f300870d = jSONObject.optString("card_tail");
                    bVar.f300871e = jSONObject.optString("card_link");
                    WXMediaMessage wXMediaMessage = new WXMediaMessage();
                    wXMediaMessage.mediaObject = bVar;
                    wXMediaMessage.title = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    wXMediaMessage.description = jSONObject.optString("desc");
                    if (bitmapFa != null && !bitmapFa.isRecycled()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendGameNameCard", "thumb image is not null", null);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
                    }
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(strOptString);
                    SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
                    jt jtVar = sendAppMsgEvent.f52091g;
                    jtVar.f213309a = wXMediaMessage;
                    jtVar.f213310b = strOptString;
                    jtVar.f213311c = mVarG == null ? "" : mVarG.field_appName;
                    jtVar.f213312d = next;
                    jtVar.f213313e = 2;
                    if (x8.K0(jSONObject.optString("src_username"))) {
                        jtVar.f213316h = null;
                    } else {
                        jtVar.f213314f = jSONObject.optString("src_username");
                        jtVar.f213315g = jSONObject.optString("src_displayname");
                    }
                    jtVar.f213317i = jSONObject.optString("shareUrl");
                    jtVar.f213318j = jSONObject.optString("currentUrl");
                    jtVar.f213319k = jSONObject.optString("preVerifyAppId");
                    sendAppMsgEvent.e();
                    String stringExtra = intent.getStringExtra("custom_send_text");
                    if (!x8.K0(stringExtra)) {
                        ((a15.a) ((vr.r1) bv4.n0.c(vr.r1.class))).getClass();
                        HashMap mapA = com.tencent.mm.ui.k1.a(stringExtra);
                        if (!com.tencent.mm.storage.d3.E4(next) || mapA == null) {
                            SendMsgEvent sendMsgEvent = new SendMsgEvent();
                            mt mtVar = sendMsgEvent.f52094g;
                            mtVar.f213611a = next;
                            mtVar.f213612b = stringExtra;
                            mtVar.f213613c = nt0.b2.A(next);
                            mtVar.f213614d = 0;
                            sendMsgEvent.e();
                        } else if (dv0.v1.a(next)) {
                            dv0.t1 t1VarA = dv0.u1.a(next);
                            t1VarA.e(stringExtra);
                            t1VarA.f216434e = nt0.b2.A(next);
                            t1VarA.f216435f = 1;
                            t1VarA.f216437h = mapA;
                            t1VarA.b();
                        } else {
                            dv0.t1 t1VarA2 = dv0.u1.a(next);
                            t1VarA2.h(next);
                            t1VarA2.e(stringExtra);
                            t1VarA2.f216434e = nt0.b2.A(next);
                            t1VarA2.f216435f = 1;
                            t1VarA2.f216437h = mapA;
                            t1VarA2.f216438i = 5;
                            t1VarA2.a().a();
                        }
                    }
                }
            }
            q5Var.a(null, null);
        }
    }
}
