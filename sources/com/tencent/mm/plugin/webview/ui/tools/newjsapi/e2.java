package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class e2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e2 f175946d = new e2();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetWxPayTestInfo", "handleMsg() MMApplicationContext.getContext() get a null context!", null);
            return false;
        }
        int i16 = context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getInt("pay_uat_test_environment_id", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWxPayTestInfo", "getWxPayTestInfo envId=" + i16, null);
        HashMap map = new HashMap();
        map.put("envId", String.valueOf(i16));
        env.f247399d.c(msg.f247558c, "getWxPayTestInfo:ok", map);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 28;
    }

    @Override // gj4.q2
    public String c() {
        return "getWxPayTestInfo";
    }
}
