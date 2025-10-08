package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class db extends f {
    public static final int CTRL_INDEX = 406;
    public static final String NAME = "private_openUrl";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        Intent intentPutExtra;
        c0 c0Var = (c0) lVar;
        String strOptString = jSONObject.optString("url");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            D(c0Var, i16, "fail");
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("isNativeStyle", false);
        if (zOptBoolean) {
            Intent intentPutExtra2 = new Intent().putExtra("rawUrl", strOptString);
            int i17 = AppBrandProcessProxyUI.f73934q;
            intentPutExtra = intentPutExtra2.putExtra("appbrand_report_key_target_url", strOptString).putExtra("open_custom_style_url", zOptBoolean).putExtra("forceHideShare", true).putExtra("status_bar_style", "black");
        } else {
            Intent intentPutExtra3 = new Intent().putExtra("rawUrl", strOptString);
            int i18 = AppBrandProcessProxyUI.f73934q;
            intentPutExtra = intentPutExtra3.putExtra("appbrand_report_key_target_url", strOptString);
        }
        intentPutExtra.putExtra("ad_info", jSONObject.optString("adInfo"));
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        if (iOptInt > 0) {
            intentPutExtra.putExtra("geta8key_scene", iOptInt);
        } else {
            intentPutExtra.putExtra("geta8key_scene", 75);
        }
        intentPutExtra.putExtra("geta8key_open_webview_appid", c0Var.getAppId());
        if (c0Var.getRuntime() instanceof com.tencent.mm.plugin.appbrand.k6) {
            com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) c0Var.getRuntime();
            String strOptString2 = jSONObject.optString("adUxInfo", null);
            if (TextUtils.isEmpty(strOptString2)) {
                if (k6Var.a0().V != null) {
                    strOptString2 = k6Var.a0().V.getString("adUxInfo");
                }
                he3.a.c("AppBrandRuntime", "private_openUrl", strOptString2, "wechatTransitExtraData");
            } else {
                he3.a.c("AppBrandRuntime", "private_openUrl", strOptString2, "data");
            }
            intentPutExtra.putExtra("ad_ux_info_for_jsapi_pay", strOptString2);
            String strOptString3 = jSONObject.optString("commonUxInfo");
            if (TextUtils.isEmpty(strOptString3)) {
                if (k6Var.a0().V != null) {
                    strOptString3 = k6Var.a0().V.getString("commonUxInfo");
                }
                he3.a.d("AppBrandRuntime", "private_openUrl", strOptString3, "wechatTransitExtraData");
            } else {
                he3.a.d("AppBrandRuntime", "private_openUrl", strOptString3, "data");
            }
            intentPutExtra.putExtra("common_ux_info_for_jsapi_pay", strOptString3);
        }
        C(c0Var.getContext(), intentPutExtra, c0Var, i16);
    }

    public void C(Context context, Intent intent, c0 c0Var, int i16) {
        if (context == null) {
            D(c0Var, i16, "fail");
        } else {
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            D(c0Var, i16, "ok");
        }
    }

    public final void D(c0 c0Var, int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPrivateOpenUrl", "switchCallback msg:%s", str);
        if (c0Var != null) {
            c0Var.a(i16, o(str));
        }
    }
}
