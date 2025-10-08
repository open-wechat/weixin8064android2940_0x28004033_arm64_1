package an3;

import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import gl.d4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u0 extends o {

    /* renamed from: b, reason: collision with root package name */
    public final pj1.d f4717b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(pj1.d uiComponent) {
        super(uiComponent);
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
        this.f4717b = uiComponent;
    }

    public final boolean b(String str) {
        boolean z16 = str == null || str.length() == 0;
        pj1.d dVar = this.f4717b;
        if (z16) {
            m2.e("MicroMsg.ScanBoxWebViewJSApi", "doOpenProfilePage fail, username is null", null);
            co.a.makeText(dVar.I(), dVar.I().getString(R.string.fds, 3, -1), 0).show();
            return false;
        }
        m2.j("MicroMsg.ScanBoxWebViewJSApi", "doOpenProfilePage success, username is " + str, null);
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.putExtra("Contact_User", str);
        intent.putExtra("Contact_Scene", 300);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        oq4.l.j(dVar.I(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return true;
    }

    @JavascriptInterface
    public final void closePage(String str) {
        m2.j("MicroMsg.ScanBoxWebViewJSApi", "scanBoxJsApi closePage: %s", str);
        ((rd5.t0) rd5.t0.f344539d).B(new t0(this));
    }

    @JavascriptInterface
    public final void openAdPage(String params) {
        pj1.d dVar = this.f4717b;
        kotlin.jvm.internal.o.g(params, "params");
        try {
            JSONObject jSONObject = new JSONObject(params);
            String strOptString = jSONObject.optString("adXml", "");
            String strOptString2 = jSONObject.optString("uxinfo", "");
            m2.j("MicroMsg.ScanBoxWebViewJSApi", "openAdPage, adXml=" + strOptString, null);
            Intent intent = new Intent();
            intent.putExtra("sns_landing_pages_xml", strOptString);
            intent.putExtra("sns_landig_pages_from_source", 14);
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
            intent.putExtra("sns_landing_pages_ux_info", strOptString2);
            if (dVar.I() != null) {
                oq4.l.j(dVar.I(), "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanBoxWebViewJSApi", e16, "openAdPage exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public final void openProfilePage(String params) {
        kotlin.jvm.internal.o.g(params, "params");
        try {
            m2.j("MicroMsg.ScanBoxWebViewJSApi", "openProfilePage result: %b", Boolean.valueOf(b(new JSONObject(params).optString(d4.COL_USERNAME, ""))));
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanBoxWebViewJSApi", e16, "openProfilePage exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public final void openVideoPage(String params) {
        kotlin.jvm.internal.o.g(params, "params");
        m2.j("MicroMsg.ScanBoxWebViewJSApi", "openVideoPage param = ".concat(params), null);
        try {
            String strOptString = new JSONObject(params).optString("videoUrl", "");
            if (x8.K0(strOptString)) {
                m2.j("MicroMsg.ScanBoxWebViewJSApi", "openVideoPage videoUrl null", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strOptString);
            Context contextI = this.f4717b.I();
            if (contextI != null) {
                oq4.l.j(contextI, "brandservice", ".ui.timeline.video.lite.VideoLiteUI", intent, null);
            }
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public final void openWebView(String params) {
        kotlin.jvm.internal.o.g(params, "params");
        m2.j("MicroMsg.ScanBoxWebViewJSApi", "openWebView %s", params);
        try {
            String strOptString = new JSONObject(params).optString("url", "");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strOptString);
            intent.putExtra("geta8key_scene", 67);
            Context contextI = this.f4717b.I();
            if (contextI != null) {
                oq4.l.j(contextI, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanBoxWebViewJSApi", e16, "openWebView exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public final void showShareMenu(String str) {
        String str2;
        String str3;
        WXMediaMessage wXMediaMessage;
        WXMediaMessage wXMediaMessage2;
        WXMediaMessage wXMediaMessage3;
        WXMediaMessage wXMediaMessage4;
        m2.j("MicroMsg.ScanBoxWebViewJSApi", "scanBoxJsApi showShareMenu: %s", str);
        Context contextI = this.f4717b.I();
        kotlin.jvm.internal.o.f(contextI, "getActivityContext(...)");
        r0 r0Var = r0.f4710d;
        r0 r0Var2 = r0.f4710d;
        try {
            String strOptString = new JSONObject(str).optString("url");
            p0 p0Var = r0.f4713g;
            kotlin.jvm.internal.o.d(strOptString);
            p0Var.getClass();
            r0.f4712f = (o0) p0Var.f4708a.get(strOptString);
            StringBuilder sb6 = new StringBuilder("shareToFriend, imageUrl: ");
            o0 o0Var = r0.f4712f;
            sb6.append(o0Var != null ? o0Var.f4707b : null);
            sb6.append(", desc: ");
            o0 o0Var2 = r0.f4712f;
            sb6.append((o0Var2 == null || (wXMediaMessage4 = o0Var2.f4706a) == null) ? null : wXMediaMessage4.description);
            sb6.append(", title: ");
            o0 o0Var3 = r0.f4712f;
            sb6.append((o0Var3 == null || (wXMediaMessage3 = o0Var3.f4706a) == null) ? null : wXMediaMessage3.title);
            sb6.append(", url: ");
            sb6.append(strOptString);
            m2.j("MicroMsg.ScanBoxShareHelper", sb6.toString(), null);
            HashMap map = new HashMap();
            o0 o0Var4 = r0.f4712f;
            String str4 = "";
            if (o0Var4 == null || (str2 = o0Var4.f4707b) == null) {
                str2 = "";
            }
            map.put("img_url", str2);
            o0 o0Var5 = r0.f4712f;
            String str5 = (o0Var5 == null || (wXMediaMessage2 = o0Var5.f4706a) == null) ? null : wXMediaMessage2.description;
            if (str5 == null) {
                str5 = "";
            }
            map.put("desc", str5);
            o0 o0Var6 = r0.f4712f;
            String str6 = (o0Var6 == null || (wXMediaMessage = o0Var6.f4706a) == null) ? null : wXMediaMessage.title;
            if (str6 == null) {
                str6 = "";
            }
            map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str6);
            map.put("url", strOptString);
            Intent intent = new Intent();
            intent.putExtra("webview_params", map);
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("scene_from", 2);
            intent.putExtra("mutil_select_is_ret", true);
            intent.putExtra("Retr_Msg_Type", 2);
            if (contextI instanceof MMActivity) {
                o0 o0Var7 = r0.f4712f;
                if (o0Var7 != null && (str3 = o0Var7.f4707b) != null) {
                    str4 = str3;
                }
                if (!(str4.length() == 0) && wk5.i0.w(str4, "http", false)) {
                    ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(str4, null);
                }
                oq4.l.w((MMActivity) contextI, ".ui.transmit.SelectConversationUI", intent, 1, r0Var2);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanBoxShareHelper", e16, "shareToFriend exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public final void updateShareData(String str) {
        m2.j("MicroMsg.ScanBoxWebViewJSApi", "scanBoxJsApi updateShareData: %s", str);
        r0 r0Var = r0.f4710d;
        WXMediaMessage wXMediaMessage = null;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.ScanBoxShareHelper", "updateShareData params is invalid", null);
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt("action");
        m2.j("MicroMsg.ScanBoxShareHelper", "updateShareData action: %d", Integer.valueOf(iOptInt));
        if (iOptInt == 1) {
            String strOptString = jSONObject.optString("url");
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String strOptString3 = jSONObject.optString("desc");
            String strOptString4 = jSONObject.optString("image_url");
            m2.j("MicroMsg.ScanBoxShareHelper", "shareToFriend, imageUrl: " + strOptString4 + ", desc: " + strOptString3 + ", title: " + strOptString2 + ", url: " + strOptString, null);
            String strOptString5 = jSONObject.optString("url");
            String str2 = strOptString5 != null ? strOptString5 : "";
            if (str2.length() == 0) {
                m2.e("MicroMsg.ScanSendAppMsgHelper", "convertToAppMsg fail, url is null", null);
            } else {
                m2.j("MicroMsg.ScanSendAppMsgHelper", "convertToAppMsg url: %s", str2);
                wXMediaMessage = new WXMediaMessage();
                WXWebpageObject wXWebpageObject = new WXWebpageObject();
                wXWebpageObject.webpageUrl = str2;
                wXMediaMessage.mediaObject = wXWebpageObject;
                wXMediaMessage.title = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                wXMediaMessage.description = jSONObject.optString("desc");
            }
            o0 o0Var = new o0(wXMediaMessage, strOptString4);
            p0 p0Var = r0.f4713g;
            p0Var.getClass();
            p0Var.f4708a.put(strOptString, o0Var);
        }
    }
}
