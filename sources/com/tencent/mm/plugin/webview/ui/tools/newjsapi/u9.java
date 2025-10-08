package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class u9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u9 f176435d = new u9();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRecordOperateUserData", "msg:" + msg, null);
        try {
            Object obj = msg.f247333a.get("datalist");
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                je.e.b(new lf0.e(str), t9.f176410d);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiRecordOperateUserData", e16, null, new Object[0]);
        }
        env.f247399d.c(msg.f247558c, "recordOperateUserData:ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 445;
    }

    @Override // gj4.q2
    public String c() {
        return "recordOperateUserData";
    }
}
