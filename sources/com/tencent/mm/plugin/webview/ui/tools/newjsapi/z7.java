package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z7 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z7 f176547d = new z7();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("url");
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenUrlByExtBrowser", "openUrlByExtBrowser url is null", null);
            env.f247399d.c(msg.f247558c, "open_url_by_ext_browser:fail", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenUrlByExtBrowser", "openUrlByExtBrowser url: %s", str);
        String string = env.f247396a.getString(R.string.l5f);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (wk5.i0.w(str, "http", false)) {
            com.tencent.mm.plugin.webview.modeltools.h.b(env.f247396a, str, string, new v7(env, msg), new w7(env, msg));
        } else {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(env.f247396a);
            r1Var.g(string);
            r1Var.n(env.f247396a.getString(R.string.f45976i4));
            r1Var.j(env.f247396a.getString(R.string.f46319sg));
            r1Var.l(new x7(str, env, msg));
            r1Var.i(new y7(env, msg));
            r1Var.o();
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 55;
    }

    @Override // gj4.q2
    public String c() {
        return "openUrlByExtBrowser";
    }
}
