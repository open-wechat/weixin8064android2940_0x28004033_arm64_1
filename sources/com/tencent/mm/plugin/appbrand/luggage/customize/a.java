package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.jsapi.p1;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class a implements q1 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.q1
    public void B(Context context, String str, String str2, p1 p1Var) {
        if (TextUtils.isEmpty(str)) {
            m2.s("MicroMsg.AppBrand.CustomizeExternalToolsHelper", "openWebViewActivity with empty url, stack:%s", Log.getStackTraceString(new Throwable()));
            return;
        }
        if (context == null) {
            context = a3.f181960a;
        } else {
            Activity activityA = mt4.a.a(context);
            if (activityA != null) {
                context = activityA;
            }
        }
        Intent intentPutExtra = new Intent().putExtra("rawUrl", str);
        int i16 = AppBrandProcessProxyUI.f73934q;
        Intent intentPutExtra2 = intentPutExtra.putExtra("appbrand_report_key_target_url", str);
        intentPutExtra2.putExtra("rawUrl", str);
        m2.j("MicroMsg.AppBrand.CustomizeExternalToolsHelper", "orientation:%s", str2);
        if (!x8.K0(str2)) {
            intentPutExtra2.putExtra("screen_orientation", str2.equals("landscape") ? 0 : str2.equals("portrait") ? 1 : str2.equals("auto") ? 4 : -1);
        }
        if (!(context instanceof Activity)) {
            intentPutExtra2.addFlags(268435456);
        }
        if (p1Var != null) {
            intentPutExtra2.putExtra("show_native_web_view", p1Var.f77610a);
            intentPutExtra2.putExtra("KRightBtn", p1Var.f77611b);
            if (p1Var.f77612c instanceof com.tencent.mm.plugin.appbrand.y) {
                intentPutExtra2.putExtra("geta8key_scene", 76);
                intentPutExtra2.putExtra("geta8key_open_webview_appid", p1Var.f77612c.getAppId());
            }
        }
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intentPutExtra2, null);
    }
}
