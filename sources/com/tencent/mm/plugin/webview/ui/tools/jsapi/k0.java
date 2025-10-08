package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public final class k0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f175100d = new k0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiH5ReuqestQueryCashier", "get data", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiH5ReuqestQueryCashier", "data: %s", msg.f247333a.toString());
        Bundle bundle = new Bundle();
        bundle.putString("appId", (String) msg.f247333a.get("appId"));
        bundle.putString("nonceStr", (String) msg.f247333a.get("nonceStr"));
        bundle.putString("timeStamp", (String) msg.f247333a.get("timeStamp"));
        bundle.putString("package", (String) msg.f247333a.get("package"));
        bundle.putString("paySign", (String) msg.f247333a.get("paySign"));
        bundle.putString("signType", (String) msg.f247333a.get("signType"));
        bundle.putString("jsapiName", com.tencent.mm.plugin.appbrand.jsapi.v6.NAME);
        bundle.putString("notifyType", com.tencent.mm.plugin.appbrand.jsapi.v6.NAME);
        bundle.putInt("jsapi_type", 0);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, IPCInvoke_KindaJSInvoke.class, new j0(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return ADXml.AD_TURN_CARD_ANIMATION_TIME;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.v6.NAME;
    }
}
