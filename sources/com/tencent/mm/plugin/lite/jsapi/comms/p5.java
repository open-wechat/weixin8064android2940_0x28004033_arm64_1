package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import android.os.Build;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;

/* loaded from: classes.dex */
public class p5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (!jSONObject.has("url")) {
            this.f134947f.a("url is required");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        Intent intent = new Intent();
        try {
            String string = jSONObject.getString("url");
            if (!string.startsWith("http")) {
                sb6.append("http://");
            }
            sb6.append(string);
            int i16 = jSONObject.has("customizeStatusBarColor") ? jSONObject.getInt("customizeStatusBarColor") : 0;
            String string2 = jSONObject.has("statusBarStyle") ? jSONObject.getString("statusBarStyle") : null;
            boolean z17 = jSONObject.has("appendDeviceInfo") ? jSONObject.getBoolean("appendDeviceInfo") : true;
            intent.putExtra("nextAnimIn", s03.w.a(jSONObject));
            intent.putExtra("currentAnimOut", s03.w.b(jSONObject));
            if (z17) {
                if (sb6.toString().contains("?")) {
                    sb6.append("&");
                } else {
                    sb6.append("?");
                }
                try {
                    sb6.append("deviceName=");
                    sb6.append(eo.r0.b(lf.f366623d, rv.f32703b));
                } catch (Exception unused) {
                }
                sb6.append("&imei=");
                try {
                    sb6.append("&deviceBrand=");
                    sb6.append(eo.r0.b(Build.BRAND, rv.f32703b));
                } catch (Exception unused2) {
                }
                try {
                    sb6.append("&deviceModel=");
                    sb6.append(eo.r0.b(vn.w0.m(), rv.f32703b));
                } catch (Exception unused3) {
                }
                sb6.append("&from=");
                sb6.append("liteApp#" + str);
                sb6.append("&version=");
                sb6.append(lf.f366626g);
                try {
                    sb6.append("&lang=");
                    sb6.append(eo.r0.b(com.tencent.mm.sdk.platformtools.k2.d(), rv.f32703b));
                } catch (Exception unused4) {
                }
                try {
                    sb6.append("&ostype=");
                    sb6.append(eo.r0.b(vn.q.f384896e, rv.f32703b));
                } catch (Exception unused5) {
                }
                sb6.append("&timeZone=");
                sb6.append(x8.j0());
            }
            intent.putExtra("rawUrl", sb6.toString());
            intent.putExtra("convertActivityFromTranslucent", false);
            intent.putExtra("customize_status_bar_color", i16);
            intent.putExtra("status_bar_style", string2);
            intent.putExtra("prePublishId", "liteApp#1#1");
            intent.putExtra("KPublisherId", "liteApp#1#1");
            intent.addFlags(268435456);
            intent.putExtra("shouldCheckLimitedMode", Boolean.valueOf(jSONObject.optBoolean("shouldCheckLimitedMode", true)));
            oq4.l.j(c(), "webview", ".ui.tools.WebViewUI", intent, null);
            this.f134946e.d();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("LiteAppJsApiStartWebview", e16, "parse json", new Object[0]);
            this.f134947f.a("exception");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
