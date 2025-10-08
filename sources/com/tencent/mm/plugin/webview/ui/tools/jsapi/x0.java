package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class x0 extends jj4.a {

    /* renamed from: d */
    public static final x0 f175402d;

    /* renamed from: e */
    public static final int f175403e;

    static {
        x0 x0Var = new x0();
        f175402d = x0Var;
        f175403e = je.a.a(x0Var);
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestKidsPayRechargePayment", "handled, params: " + msg.f247333a, null);
        Bundle bundle = new Bundle();
        bundle.putString("appId", (String) msg.f247333a.get("appId"));
        bundle.putString("timeStamp", (String) msg.f247333a.get("timeStamp"));
        bundle.putString("package", (String) msg.f247333a.get("package"));
        bundle.putString("nonceStr", (String) msg.f247333a.get("nonceStr"));
        bundle.putString("paySign", (String) msg.f247333a.get("paySign"));
        bundle.putString("signType", (String) msg.f247333a.get("signType"));
        bundle.putString("webViewUrl", (String) msg.f247333a.get("url"));
        bundle.putString("jsapiName", "requestKidsPayRechargePayment");
        ue.h.a(env.f247396a).f(new w0(msg, env));
        oq4.l.n(env.f247396a, "wallet", ".ui.WXPayJsApiKindaEntranceUI", new Intent().putExtras(bundle), f175403e);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "requestKidsPayRechargePayment";
    }
}
