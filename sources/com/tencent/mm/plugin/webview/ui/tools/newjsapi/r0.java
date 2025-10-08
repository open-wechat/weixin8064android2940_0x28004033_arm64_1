package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes.dex */
public final class r0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r0 f176354d = new r0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiFastBindCardGetResult", "get data", null);
        Bundle bundle = new Bundle();
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_APPID, (String) msg.f247333a.get("appid"));
        bundle.putString("nonce_str", (String) msg.f247333a.get("noncestr"));
        bundle.putString("timeStamp", (String) msg.f247333a.get(AppMeasurement.Param.TIMESTAMP));
        bundle.putString("package", (String) msg.f247333a.get("package"));
        bundle.putString("signType", (String) msg.f247333a.get("signtype"));
        bundle.putString("paySign", (String) msg.f247333a.get("paysign"));
        bundle.putString("sessionid", (String) msg.f247333a.get("sessionid"));
        bundle.putString("jsapiName", "fastBindCardGetResult");
        bundle.putInt("jsapi_type", 0);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, IPCInvoke_KindaJSInvoke.class, new q0(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 402;
    }

    @Override // gj4.q2
    public String c() {
        return "fastBindCardGetResult";
    }
}
