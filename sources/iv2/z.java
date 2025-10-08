package iv2;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.game.luggage.jsapi.JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData;
import com.tencent.mm.plugin.game.luggage.jsapi.n2;
import com.tencent.mm.plugin.game.luggage.jsapi.s2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, final JSONObject jSONObject, boolean z16) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("liteAppInfo");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("appId");
            String strOptString2 = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            String strOptString3 = jSONObjectOptJSONObject.optString("query");
            if (x8.K0(strOptString)) {
                m2.e("LiteAppJsApiOpenGameUrlWithExtraWebView", "openInLiteApp appId is null", null);
                y(jSONObject);
                return;
            } else {
                m2.j("LiteAppJsApiOpenGameUrlWithExtraWebView", "openInLiteApp, appId : %s, path : %s, query : %s", strOptString, strOptString2, strOptString3);
                z(jSONObject, strOptString, strOptString2, strOptString3);
                return;
            }
        }
        if (!jSONObject.optBoolean("openLiteIfMatchUrlLiteConf", false)) {
            y(jSONObject);
            return;
        }
        String strOptString4 = jSONObject.optString("url");
        if (x8.K0(strOptString4)) {
            m2.e("LiteAppJsApiOpenGameUrlWithExtraWebView", "url is null", null);
            this.f134947f.a("fail");
        } else {
            final Uri uri = Uri.parse(strOptString4);
            Bundle bundle = new Bundle();
            bundle.putString("url", strOptString4);
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, n2.class, new com.tencent.mm.ipcinvoker.r() { // from class: iv2.z$$a
                @Override // com.tencent.mm.ipcinvoker.r
                public final void a(Object obj) throws JSONException {
                    Bundle bundle2 = (Bundle) obj;
                    z zVar = this.f272684d;
                    JSONObject jSONObject2 = jSONObject;
                    if (bundle2 == null) {
                        zVar.y(jSONObject2);
                    } else {
                        zVar.getClass();
                        zVar.z(jSONObject2, bundle2.getString("appId"), bundle2.getString(ConstantsKinda.INTENT_LITEAPP_PATH), uri.getQuery());
                    }
                }
            });
        }
    }

    public final void y(JSONObject jSONObject) throws JSONException {
        int color;
        int color2;
        String strOptString = jSONObject.optString("url");
        if (x8.K0(strOptString)) {
            m2.e("LiteAppJsApiOpenGameUrlWithExtraWebView", "url is null", null);
            this.f134947f.a("url is null");
            return;
        }
        m2.j("LiteAppJsApiOpenGameUrlWithExtraWebView", "url: %s", strOptString);
        String strOptString2 = jSONObject.optString("html");
        Uri uri = Uri.parse(strOptString);
        String queryParameter = uri.getQueryParameter("not_in_game_luggage");
        Bundle bundle = new Bundle();
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.equals("1") || !(uri.getHost() == null || uri.getHost().equals(w9.a(R.string.fxy)))) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strOptString);
            oq4.l.j(c(), "webview", ".ui.tools.WebViewUI", intent, null);
            this.f134947f.b();
            return;
        }
        String strOptString3 = jSONObject.optString("statusBarColor");
        if (x8.K0(strOptString3)) {
            color = 0;
        } else {
            try {
                color = Color.parseColor(strOptString3);
            } catch (IllegalArgumentException e16) {
                m2.e("LiteAppJsApiOpenGameUrlWithExtraWebView", e16.getMessage(), null);
                this.f134947f.a("invalid_color");
                return;
            }
        }
        String strOptString4 = jSONObject.optString("statusBarStyle");
        String strOptString5 = jSONObject.optString("preInjectData");
        bundle.putString("rawUrl", strOptString);
        bundle.putInt("customize_status_bar_color", color);
        bundle.putString("status_bar_style", strOptString4);
        bundle.putString("game_pre_inject_data", strOptString5);
        String strOptString6 = jSONObject.optString("halfScreenBackGroundColor");
        if (x8.K0(strOptString6)) {
            color2 = 0;
        } else {
            try {
                color2 = Color.parseColor(strOptString6);
            } catch (IllegalArgumentException e17) {
                m2.e("LiteAppJsApiOpenGameUrlWithExtraWebView", e17.getMessage(), null);
                this.f134947f.a("invalid_color");
                return;
            }
        }
        bundle.putInt("KHalfScreenBackGroundColor", color2);
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("jumpInfo");
            JSONObject jSONObject3 = jSONObject2.getJSONObject("halfScreen");
            int i16 = jSONObject3.getInt("type");
            if (i16 == 1) {
                bundle.putString("rawUrl", jSONObject2.getString("jumpUrl"));
                bundle.putInt("KHalfScreenHeight", jSONObject3.getInt("screenHeightDp"));
                bundle.putFloat("KHalfScreenHeightPercent", -1.0f);
            } else if (i16 == 2) {
                bundle.putString("rawUrl", jSONObject2.getString("jumpUrl"));
                bundle.putInt("KHalfScreenHeight", 0);
                bundle.putFloat("KHalfScreenHeightPercent", (float) jSONObject3.getDouble("screenHeightPercent"));
            }
        } catch (JSONException e18) {
            m2.n("LiteAppJsApiOpenGameUrlWithExtraWebView", e18, "JSONException", new Object[0]);
        }
        bundle.putBoolean("shouldCheckLimitedMode", Boolean.valueOf(jSONObject.optBoolean("shouldCheckLimitedMode", true)).booleanValue());
        if (!x8.K0(strOptString2)) {
            bundle.putString("game_open_html", strOptString2);
        }
        bundle.putLong("liteAppUuid", this.f134946e.f335423a);
        bundle.putLong("liteAppPageId", this.f134946e.f335425c);
        Intent intent2 = new Intent();
        intent2.putExtras(bundle);
        oq4.l.j(c(), "webview", ".ui.tools.WebViewUI", intent2, null);
        this.f134947f.b();
    }

    public final void z(final JSONObject jSONObject, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("liteAppInfo");
        boolean zOptBoolean = jSONObject.optBoolean("transParentLiteApp");
        String strOptString = jSONObject.optString("preInjectData");
        String strOptString2 = jSONObject.optString("halfScreenBackGroundColor");
        int color = 0;
        boolean z16 = jSONObject.optInt("forceOpenLiteApp", 1) != 0;
        if (!x8.K0(strOptString2)) {
            try {
                color = Color.parseColor(strOptString2);
            } catch (IllegalArgumentException e16) {
                m2.e("LiteAppJsApiOpenGameUrlWithExtraWebView", e16.getMessage(), null);
                this.f134947f.a("invalid_color");
                return;
            }
        }
        final String strOptString3 = jSONObject.optString("url");
        String queryParameter = Uri.parse(strOptString3).getQueryParameter("wechat_pkgid");
        final Bundle bundle = new Bundle();
        bundle.putString("pkgId", queryParameter);
        bundle.putString("appId", str);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        bundle.putString("query", str3);
        if (jSONObjectOptJSONObject != null) {
            bundle.putBoolean("forbidRightGesture", jSONObjectOptJSONObject.optBoolean("isForbidRightGesture"));
        }
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, zOptBoolean);
        bundle.putBoolean("forceOpenLiteApp", z16);
        bundle.putString("preInjectData", strOptString);
        bundle.putInt("KHalfScreenBackGroundColor", color);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("jumpInfo");
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("halfScreen") : null;
        if (jSONObjectOptJSONObject3 != null) {
            bundle.putBoolean("isHalfScreen", true);
            try {
                bundle.putDouble("heightPercent", jSONObjectOptJSONObject3.getDouble("screenHeightPercent"));
            } catch (JSONException unused) {
            }
        }
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData(bundle), s2.class, new com.tencent.mm.ipcinvoker.r() { // from class: iv2.z$$b
            @Override // com.tencent.mm.ipcinvoker.r
            public final void a(Object obj) throws JSONException {
                z zVar = this.f272687d;
                zVar.getClass();
                long j16 = ((IPCLong) obj).f64405d;
                JSONObject jSONObject2 = jSONObject;
                if (j16 < 0) {
                    zVar.y(jSONObject2);
                    return;
                }
                Bundle bundle2 = bundle;
                if (j16 > 0) {
                    bundle2.putLong(WxaLiteAppInfo.KEY_DATA_UUID, j16);
                }
                LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
                liteAppReferrerInfo.scene = LiteAppOpenScene.GAME;
                bundle2.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
                m2.j("LiteAppJsApiOpenGameUrlWithExtraWebView", "checkLiteApp success", null);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(zVar.c(), bundle2, false, false, new a0(zVar, jSONObject2));
                m2.j("LiteAppJsApiOpenGameUrlWithExtraWebView", "openLiteApp update pkg", null);
                Object obj2 = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
                String strA = ec0.i.a(strOptString3);
                if (x8.K0(strA)) {
                    return;
                }
                LinkedList linkedList = new LinkedList();
                linkedList.add(strA);
                com.tencent.mm.plugin.wepkg.version.f.a(linkedList, 4);
            }
        });
    }
}
