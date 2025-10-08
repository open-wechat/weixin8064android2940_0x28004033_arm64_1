package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.webview.ui.tools.jd;

/* loaded from: classes.dex */
public final class ua extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ua f176436d = new ua();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String string;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        yb0.m2 m2VarA = env.a();
        String string2 = null;
        com.tencent.mm.plugin.webview.core.c3 c3Var = m2VarA instanceof com.tencent.mm.plugin.webview.core.c3 ? (com.tencent.mm.plugin.webview.core.c3) m2VarA : null;
        gj4.g gVar = env.f247399d;
        if (c3Var == null) {
            e(msg, gVar, "fail_invalid_state");
        } else {
            Object obj = msg.f247333a.get("visualEffect");
            if (obj != null && (string = obj.toString()) != null) {
                string2 = wk5.n0.q0(string).toString();
            }
            if (string2 == null || string2.length() == 0) {
                string2 = LiteAppCenter.FRAMEWORK_TYPE_NONE;
            }
            if (kotlin.jvm.internal.o.b(string2, LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
                c3Var.n1().b(false, jd.f174826e);
            } else if (kotlin.jvm.internal.o.b(string2, "hidden")) {
                c3Var.n1().b(true, jd.f174826e);
            } else {
                e(msg, gVar, "fail_invalid_arguments");
            }
            e(msg, gVar, "ok");
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 504;
    }

    @Override // gj4.q2
    public String c() {
        return "setVisualEffectOnCapture";
    }

    public final void e(gj4.y2 y2Var, gj4.g gVar, String str) {
        gVar.c(y2Var.f247558c, y2Var.f247564i + ':' + str, null);
    }
}
