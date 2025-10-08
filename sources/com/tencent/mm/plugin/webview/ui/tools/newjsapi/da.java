package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class da extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final da f175938d = new da();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("requestName");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = msg.f247333a.get("requestIconUrl");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                df0.a.b(null, new x9(), new z9(env, msg));
                return true;
            }
        }
        env.f247399d.c(msg.f247558c, "requestBindPhoneNumber:fail requestName or requestIcon is null", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 387;
    }

    @Override // gj4.q2
    public String c() {
        return "requestBindPhoneNumber";
    }
}
