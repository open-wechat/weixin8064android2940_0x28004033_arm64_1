package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class f5 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f5 f175967d = new f5();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("urlList");
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        gj4.g gVar = env.f247399d;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed", "urlList is empty", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return true;
        }
        Object obj = msg.f247333a.get("bizType");
        if (obj == null) {
            obj = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString("urlList", str);
        boolean zB = kotlin.jvm.internal.o.b(obj, "1");
        bundle.putInt("bizType", zB ? 1 : 0);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, d5.class, new e5(new WeakReference(gVar), zB ? 1 : 0, msg.f247558c));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return r41.g.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "onWebPageUrlExposed";
    }
}
