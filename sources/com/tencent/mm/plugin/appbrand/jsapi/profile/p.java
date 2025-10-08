package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1193;
    public static final String NAME = "pushNativeWebView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject != null ? jSONObject.optString("url") : null;
        Boolean boolValueOf = strOptString != null ? Boolean.valueOf(wk5.i0.l(strOptString, "#wechat_redirect", false)) : null;
        Boolean boolValueOf2 = jSONObject != null ? Boolean.valueOf(jSONObject.optBoolean("disableShareMenu", true)) : null;
        Context context = lVar != null ? lVar.getContext() : null;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strOptString);
        intent.putExtra("forceHideShare", boolValueOf2);
        intent.putExtra("needRedirect", boolValueOf);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        m2.j("MicroMsg.JsApiPushNativeWebView", "url: " + strOptString, null);
    }
}
