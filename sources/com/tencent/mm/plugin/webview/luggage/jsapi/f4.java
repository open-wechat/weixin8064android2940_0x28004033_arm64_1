package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setNavigationBarButtons";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarButtons", "invokeInOwn", null);
        String strOptString = bVar.f443392b.f380908c.optString("left");
        String strOptString2 = bVar.f443392b.f380908c.optString("right");
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            bVar.c("fail", null);
            return;
        }
        Bundle bundle = new Bundle();
        if (strOptString != null) {
            try {
                if (!strOptString.isEmpty()) {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    String strE = z8.e(jSONObject.optString("wxcolor", ""));
                    if (x8.K0(strE)) {
                        strE = jSONObject.optString("color", "");
                    }
                    if (!x8.K0(strE)) {
                        bundle.putString("set_navigation_bar_buttons_left_text_color", strE);
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiSetNavigationBarButtons", e16, "setNavigationBarButtons opt left ", new Object[0]);
            }
        }
        if (strOptString2 != null) {
            try {
                if (!strOptString2.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                    boolean zOptBoolean = jSONObject2.optBoolean("hidden", false);
                    String strOptString3 = jSONObject2.optString(MimeTypes.BASE_TYPE_TEXT, "");
                    String strK = z8.k(jSONObject2.optString("iconData", ""));
                    if (strK == null) {
                        strK = "";
                    }
                    String strE2 = z8.e(jSONObject2.optString("wxcolor", ""));
                    if (x8.K0(strE2)) {
                        strE2 = jSONObject2.optString("color", "");
                    }
                    boolean zOptBoolean2 = jSONObject2.optBoolean("needClickEvent", false);
                    if (zOptBoolean) {
                        bundle.putBoolean("set_navigation_bar_buttons_hide_right_button", true);
                    } else {
                        bundle.putString("set_navigation_bar_buttons_text", strOptString3);
                        bundle.putString("set_navigation_bar_buttons_icon_data", strK);
                        bundle.putString("set_navigation_bar_buttons_text_color", strE2);
                        bundle.putBoolean("set_navigation_bar_buttons_need_click_event", zOptBoolean2);
                    }
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiSetNavigationBarButtons", e17, "setNavigationBarButtons opt right ", new Object[0]);
            }
        }
        if (bundle.size() < 0) {
            bVar.c("fail", null);
            return;
        }
        com.tencent.mm.plugin.webview.luggage.y1 y1Var = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172155t;
        if (y1Var == null) {
            bVar.c("fail", null);
        } else {
            y1Var.setNavigationBarButtons(bundle);
            bVar.a();
        }
    }
}
