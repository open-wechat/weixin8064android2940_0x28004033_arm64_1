package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class u0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u0 f176416d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f176417e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f176418f;

    static {
        u0 u0Var = new u0();
        f176416d = u0Var;
        je.a.a(u0Var);
        f176417e = 521;
        f176418f = com.tencent.mm.plugin.appbrand.jsapi.pay.q.NAME;
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        af0.c.b("MicroMsg.JsApiGetAccessibilitySecureRiskInfo", "handle msg", new Object[0]);
        df0.a.b(null, new s0(), new t0(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return f176417e;
    }

    @Override // gj4.q2
    public String c() {
        return f176418f;
    }
}
