package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class g6 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g6 f175989d = new g6();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveIncome", "OpenFinderLiveIncome", null);
        String str = (String) msg.f247333a.get("extInfo");
        if (str == null) {
            str = "";
        }
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiOpenFinderLiveIncome$OpenFinderLiveIncomeData(str), e6.class, new f6(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 418;
    }

    @Override // gj4.q2
    public String c() {
        return "openLiveIncome";
    }
}
