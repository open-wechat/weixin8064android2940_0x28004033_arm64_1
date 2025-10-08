package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class qa extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final qa f176350d = new qa();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("left");
        String str2 = (String) msg.f247333a.get("right");
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        gj4.g gVar = env.f247399d;
        if (zK0 && com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            gVar.c(msg.f247558c, "setNavigationBarButtons:fail", null);
        } else {
            Bundle bundle = new Bundle();
            if (str != null) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarButtons", "parsing left", null);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject = new JSONObject(str);
                    String strE = com.tencent.mm.pluginsdk.ui.tools.z8.e(jSONObject.optString("wxcolor", ""));
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                        strE = jSONObject.optString("color", "");
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                        bundle.putString("set_navigation_bar_buttons_left_text_color", strE);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiSetNavigationBarButtons", e16, "setNavigationBarButtons opt left ", new Object[0]);
                }
            }
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarButtons", "parsing right", null);
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject(str2);
                boolean zOptBoolean = jSONObject2.optBoolean("hidden", false);
                boolean zOptBoolean2 = jSONObject2.optBoolean("forceHiddenSearchIcon", false);
                String strOptString = jSONObject2.optString(MimeTypes.BASE_TYPE_TEXT, "");
                String strK = com.tencent.mm.pluginsdk.ui.tools.z8.k(jSONObject2.optString("iconData", ""));
                if (strK == null) {
                    strK = "";
                }
                String strE2 = com.tencent.mm.pluginsdk.ui.tools.z8.e(jSONObject2.optString("wxcolor", ""));
                if (com.tencent.mm.sdk.platformtools.x8.K0(strE2)) {
                    strE2 = jSONObject2.optString("color", "");
                }
                boolean zOptBoolean3 = jSONObject2.optBoolean("needClickEvent", false);
                if (zOptBoolean) {
                    bundle.putBoolean("set_navigation_bar_buttons_hide_right_button", true);
                } else {
                    bundle.putString("set_navigation_bar_buttons_text", strOptString);
                    bundle.putString("set_navigation_bar_buttons_icon_data", strK);
                    bundle.putString("set_navigation_bar_buttons_text_color", strE2);
                    bundle.putBoolean("set_navigation_bar_buttons_need_click_event", zOptBoolean3);
                }
                bundle.putBoolean("set_navigation_bar_buttons_force_hide_right_search_icon", zOptBoolean2);
                bundle.putBoolean("set_navigation_bar_right_style", true);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiSetNavigationBarButtons", e17, "setNavigationBarButtons opt right ", new Object[0]);
            }
            if (bundle.size() < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarButtons", "params size = 0", null);
                gVar.c(msg.f247558c, "setNavigationBarButtons:fail_invalid_params", null);
            } else {
                try {
                    com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
                    if (z0VarB != null) {
                        z0VarB.f1(44, bundle);
                    }
                    gVar.c(msg.f247558c, "setNavigationBarButtons:ok", null);
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiSetNavigationBarButtons", e18, "setNavigationBarButtons invoke ", new Object[0]);
                    gVar.c(msg.f247558c, "setNavigationBarButtons:fail_invoke", null);
                }
            }
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 195;
    }

    @Override // gj4.q2
    public String c() {
        return "setNavigationBarButtons";
    }
}
