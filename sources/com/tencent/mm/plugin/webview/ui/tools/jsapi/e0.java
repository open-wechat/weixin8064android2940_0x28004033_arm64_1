package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.jsapi.ra;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public final class e0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f174956d = new e0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPhoneBindCardVerifySmsWeb", "get data", null);
        Bundle bundle = new Bundle();
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_APPID, (String) msg.f247333a.get("appid"));
        bundle.putString("nonce_str", (String) msg.f247333a.get("noncestr"));
        bundle.putString("timeStamp", (String) msg.f247333a.get(AppMeasurement.Param.TIMESTAMP));
        bundle.putString("package", (String) msg.f247333a.get("package"));
        bundle.putString("signType", (String) msg.f247333a.get("signtype"));
        bundle.putString("paySign", (String) msg.f247333a.get("paysign"));
        bundle.putString("sessionid", (String) msg.f247333a.get("sessionid"));
        bundle.putString("jsapiName", ra.NAME);
        bundle.putInt("jsapi_type", 0);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, IPCInvoke_KindaJSInvoke.class, new d0(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 370;
    }

    @Override // gj4.q2
    public String c() {
        return ra.NAME;
    }
}
