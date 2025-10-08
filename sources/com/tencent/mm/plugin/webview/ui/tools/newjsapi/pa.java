package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class pa extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final pa f176327d = new pa();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("fontSize");
        if (str == null || wk5.n0.K(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetFontSizeCallback", "doSetFontSizeCb, fontSize is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetFontSizeCallback", "doSetFontSizeCb, fontSize = " + str, null);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
            if (z0VarB != null) {
                z0VarB.L1(str);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiSetFontSizeCallback", "setFontSizeCb, ex = " + e16.getMessage(), null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return -2;
    }

    @Override // gj4.q2
    public String c() {
        return "setFontSizeCallback";
    }
}
