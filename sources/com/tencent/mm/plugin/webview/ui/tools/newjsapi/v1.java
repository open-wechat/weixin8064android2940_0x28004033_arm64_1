package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class v1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v1 f176442d = new v1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String strI;
        String strA0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNewLifeContact", "JsApiGetNewLifeContact", null);
        yb0.m2 m2VarA = env.a();
        if (m2VarA == null || (strI = m2VarA.i()) == null) {
            strI = "";
        }
        yb0.m2 m2VarA2 = env.a();
        if (m2VarA2 == null || (strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA2).a0()) == null) {
            strA0 = "";
        }
        if (!(strA0.length() == 0)) {
            strI = strA0;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiGetNewLifeContact$NewLifeGetNewLifeContactData("", "", strI), s1.class, new u1(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 369;
    }

    @Override // gj4.q2
    public String c() {
        return "getNewLifeContact";
    }
}
