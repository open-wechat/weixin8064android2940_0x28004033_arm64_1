package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class f0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f175961d = new f0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        Intent intent;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String stringExtra = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDispatchLiteAppAction", "DispatchLiteAppAction", null);
        Context context = env.f247396a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("liteAppSource");
        }
        if (stringExtra == null) {
            env.f247399d.b(msg, "expected appId");
            return false;
        }
        Bundle bundleB = gj4.y2.b(msg.f247333a);
        kotlin.jvm.internal.o.d(bundleB);
        qx2.e.d(bundleB, "sourceAppId", stringExtra);
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, bundleB, d0.class, new e0(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 473;
    }

    @Override // gj4.q2
    public String c() {
        return "dispatchLiteAppAction";
    }
}
