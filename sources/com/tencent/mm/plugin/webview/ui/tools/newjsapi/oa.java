package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes.dex */
public final class oa extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final oa f176294d = new oa();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("data");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = msg.f247333a.get("htmlText");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        com.tencent.mm.sdk.platformtools.b0.d(env.f247396a, MimeTypes.BASE_TYPE_TEXT, str, str2 != null ? str2 : "");
        ah0.v.V(new na(env));
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 403;
    }

    @Override // gj4.q2
    public String c() {
        return x61.r0.NAME;
    }
}
