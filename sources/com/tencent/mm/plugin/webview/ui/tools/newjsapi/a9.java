package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a9 f175870d = new a9();

    public static final boolean e(a9 a9Var, String str) {
        a9Var.getClass();
        j11.w0 w0Var = new j11.w0();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            JSONObject jSONObject = new JSONObject(str);
            AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            w0Var.f275975s = appBrandLaunchReferrer;
            appBrandLaunchReferrer.f72895e = jSONObject.optString("referrerAppId");
            int i16 = 2;
            w0Var.f275975s.f72894d = 2;
            w0Var.f275952b = jSONObject.optString("targetAppId");
            w0Var.f275960f = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            String strOptString = jSONObject.optString("envVersion");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 110628630) {
                if (iHashCode != 1090594823) {
                    if (iHashCode == 1559690845 && strOptString.equals("develop")) {
                        i16 = 1;
                    }
                    w0Var.f275954c = i16;
                } else {
                    strOptString.equals("release");
                }
                i16 = 0;
                w0Var.f275954c = i16;
            } else {
                if (!strOptString.equals("trial")) {
                    i16 = 0;
                }
                w0Var.f275954c = i16;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(w0Var.f275952b) || com.tencent.mm.sdk.platformtools.x8.K0(w0Var.f275960f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.prerenderMiniProgram", "[preRender] fail, stack:" + new com.tencent.mm.sdk.platformtools.c4(), null);
            return false;
        }
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Pa(w0Var, new y8());
        return true;
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.prerenderMiniProgram", "prerenderMiniProgram", null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("referrerAppId", (String) msg.f247333a.get("referrerAppId"));
        jSONObject.put("targetAppId", (String) msg.f247333a.get("targetAppId"));
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, (String) msg.f247333a.get(ConstantsKinda.INTENT_LITEAPP_PATH));
        jSONObject.put("envVersion", (String) msg.f247333a.get("envVersion"));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiPreRenderMiniProgram$PreRenderMiniProgramData(string), x8.class, new z8(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 417;
    }

    @Override // gj4.q2
    public String c() {
        return "prerenderMiniProgram";
    }
}
