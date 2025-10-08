package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class n6 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n6 f176263d = new n6();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String string;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Bundle bundle = new Bundle();
        String str = (String) msg.f247333a.get("finderUserName");
        Object obj = msg.f247333a.get("memberInletSource");
        if (obj == null || (string = obj.toString()) == null) {
            string = "0";
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(string, 0);
        if (str != null) {
            bundle.putString("key_author_finder_name", str);
            bundle.putInt("key_member_inlet_source", iO);
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, l6.class, new m6(env, msg));
            return true;
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 487;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderMemberView";
    }
}
