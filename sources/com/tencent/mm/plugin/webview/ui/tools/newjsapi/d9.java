package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes9.dex */
public final class d9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d9 f175937d = new d9();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String strOptString;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String strOptString2 = "";
        if (msg.f247559d.has("appId")) {
            strOptString = msg.f247559d.optString("appId");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        } else {
            strOptString = "";
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(strOptString);
        gj4.g gVar = env.f247399d;
        if (zK0) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail appId is null", null);
            return true;
        }
        if (msg.f247559d.has(WxaLiteAppInfo.KEY_PAGE)) {
            strOptString2 = msg.f247559d.optString(WxaLiteAppInfo.KEY_PAGE);
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        }
        if (msg.f247559d.has("onlyUpdate") ? msg.f247559d.optBoolean("onlyUpdate") : false) {
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(strOptString) == null) {
                gVar.c(msg.f247558c, msg.f247564i + ":update success", null);
                return true;
            }
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(strOptString, null);
            gVar.c(msg.f247558c, msg.f247564i + ":update success", null);
            return true;
        }
        if (msg.f247559d.has("onlyDownload") ? msg.f247559d.optBoolean("onlyDownload") : false) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(strOptString, null);
            gVar.c(msg.f247558c, msg.f247564i + ":update success", null);
            return true;
        }
        if (msg.f247559d.has("onlyPreLoadBaseLib") ? msg.f247559d.optBoolean("onlyPreLoadBaseLib") : false) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ld(env.f247396a, strOptString, strOptString2, "updateBaseLibPath");
        } else {
            i40.e0 e0Var = new i40.e0();
            e0Var.f266646a = strOptString;
            e0Var.f266647b = strOptString2;
            if (kotlin.jvm.internal.o.b(strOptString, "wxalite2264f3d3bd4efb9d089e6893879d404f@pay")) {
                e0Var.f266650e = msg.f247559d.optBoolean("keepAlive", false);
                e0Var.f266649d = msg.f247559d.optBoolean("exclusive", false);
            }
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).jd(env.f247396a, e0Var);
        }
        gVar.c(msg.f247558c, msg.f247564i + ": success", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 405;
    }

    @Override // gj4.q2
    public String c() {
        return "preloadLiteApp";
    }
}
