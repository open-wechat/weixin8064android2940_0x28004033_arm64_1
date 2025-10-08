package iv2;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jt;
import dl.mt;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import nt0.b2;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;

/* loaded from: classes7.dex */
public class i0 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public JSONObject f272660g;

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        this.f272660g = jSONObject;
        c9.a(jSONObject.optString("card_image_url"));
        HashMap map = new HashMap();
        map.put("url", jSONObject.optString("card_link"));
        map.put("nickname", jSONObject.optString("card_nick_name"));
        map.put("card_image_url", jSONObject.optString("card_image_url"));
        map.put("card_desc", jSONObject.optString("card_desc"));
        map.put("card_tail", jSONObject.optString("card_tail"));
        if (jSONObject.optJSONObject("liteAppInfo") != null && jSONObject.optJSONObject("liteAppInfo").length() > 0) {
            map.put("liteapp_appId", jSONObject.optJSONObject("liteAppInfo").optString("appId"));
            map.put("liteapp_path", jSONObject.optJSONObject("liteAppInfo").optString(ConstantsKinda.INTENT_LITEAPP_PATH));
            map.put("liteapp_query", jSONObject.optJSONObject("liteAppInfo").optString("query"));
            map.put("liteapp_minVersion", jSONObject.optJSONObject("liteAppInfo").optString("minVersion"));
        }
        map.put("is_game_card", "true");
        Intent intent = new Intent();
        intent.putExtra("webview_params", map);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).se(this, intent, 0);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void v(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 1) {
            String strOptString = this.f272660g.optString("appid");
            if (i17 != -1) {
                if (i17 == 0 || i17 == 1) {
                    this.f134947f.a("cancel");
                    return;
                } else {
                    this.f134947f.a("fail");
                    return;
                }
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
            if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                this.f134947f.b();
                return;
            }
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (x8.K0(stringExtra)) {
                m2.e("MicroMsg.LiteAppJsApiSendGameNameCard", "onSelectConversationUICallback fail, toUser is null", null);
                this.f134947f.a("toUser is null");
                m2.e("MicroMsg.LiteAppJsApiSendGameNameCard", "toUser is null", null);
                return;
            }
            Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(this.f272660g.optString("img_url"));
            JSONObject jSONObject = this.f272660g;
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
                m2.j("MicroMsg.LiteAppJsApiSendGameNameCard", "thumb image is not null", null);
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
            jtVar.f213312d = stringExtra;
            jtVar.f213313e = 2;
            if (x8.K0(this.f272660g.optString("src_username"))) {
                jtVar.f213316h = null;
            } else {
                jtVar.f213314f = this.f272660g.optString("src_username");
                jtVar.f213315g = this.f272660g.optString("src_displayname");
            }
            jtVar.f213317i = this.f272660g.optString("shareUrl");
            jtVar.f213318j = this.f272660g.optString("currentUrl");
            jtVar.f213319k = this.f272660g.optString("preVerifyAppId");
            sendAppMsgEvent.e();
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            if (!x8.K0(stringExtra2)) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = stringExtra;
                mtVar.f213612b = stringExtra2;
                mtVar.f213613c = b2.A(stringExtra);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            }
            e1.S(c(), c().getResources().getString(R.string.f46532yi));
            this.f134947f.b();
        }
    }
}
