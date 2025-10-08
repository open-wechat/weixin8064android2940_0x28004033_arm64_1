package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class c9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c9 f175919d = new c9();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String string;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadFinderFeed", "preloadFinderFeed main process:%b", Boolean.valueOf(zQ));
        Bundle bundle = new Bundle();
        String str = (String) msg.f247333a.get("items");
        Object obj = msg.f247333a.get("batchLoadScene");
        if (obj == null || (string = obj.toString()) == null) {
            string = "0";
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(string, 0);
        boolean z16 = str == null;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", null);
            return false;
        }
        bundle.putString("KEY_REQUEST_DATA", str);
        bundle.putInt("KEY_REQUEST_SCENE", iO);
        if (zQ) {
            new b9().invoke(bundle, null);
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, b9.class, null);
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return -2;
    }

    @Override // gj4.q2
    public String c() {
        return "preloadFinderFeed";
    }
}
