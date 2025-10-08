package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Color;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class ra extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ra f176369d = new ra();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        int color;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarColor", j61.b1.NAME, null);
        boolean zB = kotlin.jvm.internal.o.b("1", (String) msg.f247333a.get("actionCode"));
        Bundle bundle = new Bundle();
        if (zB) {
            bundle.putBoolean("set_navigation_bar_color_reset", true);
        } else {
            try {
                String strE = com.tencent.mm.pluginsdk.ui.tools.z8.e((String) msg.f247333a.get("wxcolor"));
                if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                    strE = (String) msg.f247333a.get("color");
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarColor", "setNavigationBarColor color = " + strE, null);
                color = Color.parseColor(strE) | (-16777216);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetNavigationBarColor", e16.getMessage(), null);
                bundle.putBoolean("set_navigation_bar_color_reset", true);
                color = -1;
            }
            int i16 = 255;
            try {
                String str = (String) msg.f247333a.get("alpha");
                if (!(str == null || wk5.n0.K(str))) {
                    int iK = (int) (com.tencent.mm.sdk.platformtools.x8.K(str, 1.0f) * 255);
                    if (iK >= 0 && iK <= 255) {
                        i16 = iK;
                    }
                    String str2 = (String) msg.f247333a.get("titleAlphaAdjustment");
                    if (!(str2 == null || wk5.n0.K(str2))) {
                        bundle.putBoolean("set_navigation_bar_color_titleAlphaAdjustment", com.tencent.mm.sdk.platformtools.x8.y(str2, false));
                    }
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetNavigationBarColor", e17.getMessage(), null);
            }
            bundle.putInt("set_navigation_bar_color_color", color);
            bundle.putInt("set_navigation_bar_color_alpha", i16);
        }
        com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
        if (z0VarB != null) {
            z0VarB.f1(53, bundle);
        }
        env.f247399d.c(msg.f247558c, "setNavigationBarColor:ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 182;
    }

    @Override // gj4.q2
    public String c() {
        return j61.b1.NAME;
    }
}
