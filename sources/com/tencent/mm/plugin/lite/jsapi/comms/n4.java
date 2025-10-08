package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.jt;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n4 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public String f135112g;

    /* renamed from: h, reason: collision with root package name */
    public JSONObject f135113h;

    /* renamed from: i, reason: collision with root package name */
    public final s4 f135114i = new s4(null);

    public final String A(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", str);
            jSONObject.put("error", str2);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendAppMessage", e16.getMessage(), null);
        }
        return String.format("LiteAppJsApiSendAppMessage,%s,%s", jSONObject.toString().replace(",", ";"), str);
    }

    public void B(String str) throws JSONException {
        final String strZ = z(str);
        try {
            this.f135113h.put("thumbUrl", strZ);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendAppMessage", "invoke: failed to update thumbUrl in data", e16);
        }
        if (x8.K0(strZ)) {
            return;
        }
        if (strZ.startsWith("http")) {
            ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(strZ, new o4(this));
        } else if (w6.k(strZ)) {
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.lite.jsapi.comms.n4$$e
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    n4 n4Var = this.f135131d;
                    n4Var.getClass();
                    String str2 = strZ;
                    Bitmap bitmapJ = com.tencent.mm.sdk.platformtools.x.J(str2, 480, 480);
                    ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).ya(str2, bitmapJ);
                    String strA = n4Var.A(n4Var.f135112g, "[pushThumbToCache] download localId picture error");
                    if (bitmapJ == null || bitmapJ.isRecycled()) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, strA);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    @Override // qc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r17, final org.json.JSONObject r18, boolean r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.n4.a(java.lang.String, org.json.JSONObject, boolean):void");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void v(int i16, int i17, Intent intent) throws JSONException {
        WXMediaMessage wXMediaMessage;
        if (i16 != 1) {
            this.f134947f.a("");
            return;
        }
        if (i17 != -1) {
            if (i17 == 0 || i17 == 1) {
                this.f134947f.a("cancel");
                return;
            } else {
                this.f134947f.a("");
                return;
            }
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            this.f134947f.b();
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (stringExtra == null) {
            return;
        }
        String strOptString = this.f135113h.optString("url");
        if (x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendAppMessage", "mmOnActivityResult fail, toUser is null", null);
            this.f134947f.a("");
        } else {
            Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(this.f135113h.optString("thumbUrl"));
            String str = this.f135112g;
            JSONObject jSONObject = this.f135113h;
            if (this instanceof s5) {
                WXWebpageObject wXWebpageObject = new WXWebpageObject();
                wXWebpageObject.webpageUrl = jSONObject.optString("url");
                wXMediaMessage = new WXMediaMessage();
                wXMediaMessage.mediaObject = wXWebpageObject;
                wXMediaMessage.title = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                wXMediaMessage.description = jSONObject.optString("desc");
            } else {
                m03.a aVar = new m03.a();
                aVar.userName = str;
                aVar.path = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                aVar.webpageUrl = jSONObject.optString("url");
                aVar.source = jSONObject.optInt(oa.b.SOURCE);
                aVar.f301660a = jSONObject.optString("minVersion");
                aVar.f301661b = jSONObject.optBoolean("isTransparent");
                aVar.f301662c = jSONObject.optBoolean("hideIcon");
                aVar.f301663d = jSONObject.optBoolean("forbidForward");
                String strOptString2 = jSONObject.optString("oldImageInfo");
                if (!strOptString2.isEmpty()) {
                    aVar.f301665f = fn4.a.a(strOptString2);
                }
                aVar.f301664e = jSONObject.optString("imageConf");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query");
                if (jSONObjectOptJSONObject != null) {
                    aVar.query = jSONObjectOptJSONObject.toString();
                }
                wXMediaMessage = new WXMediaMessage(aVar);
                wXMediaMessage.title = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                wXMediaMessage.description = jSONObject.optString("desc");
            }
            if (bitmapFa != null && !bitmapFa.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendAppMessage", "thumb image is not null", null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
            }
            String strOptString3 = this.f135113h.optString("srcId");
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(strOptString3);
            SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
            jt jtVar = sendAppMsgEvent.f52091g;
            jtVar.f213309a = wXMediaMessage;
            jtVar.f213312d = stringExtra;
            jtVar.f213313e = 2;
            jtVar.f213310b = strOptString3;
            jtVar.f213311c = mVarG != null ? mVarG.field_appName : "";
            if (x8.K0(this.f135113h.optString("src_username"))) {
                jtVar.f213316h = null;
            } else {
                jtVar.f213314f = this.f135113h.optString("src_username");
                jtVar.f213315g = this.f135113h.optString("src_displayname");
            }
            jtVar.f213318j = strOptString;
            jtVar.f213317i = strOptString;
            sendAppMsgEvent.e();
            tw4.e1.S(c(), c().getResources().getString(R.string.fw6));
        }
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(org.json.JSONObject r17, java.util.HashMap r18) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.n4.y(org.json.JSONObject, java.util.HashMap):void");
    }

    public final String z(String str) {
        String strQb = ((com.tencent.mm.feature.lite.i) bv4.n0.c(com.tencent.mm.feature.lite.i.class)).Qb(this.f135112g, this.f134946e.f335423a, str);
        return !strQb.isEmpty() ? strQb : str;
    }
}
