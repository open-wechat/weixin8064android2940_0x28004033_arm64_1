package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes6.dex */
public abstract class a extends jj4.a {
    public final nf.c e(gj4.j env) {
        nf.c cVar;
        kotlin.jvm.internal.o.g(env, "env");
        yb0.m2 m2VarA = env.a();
        if (m2VarA != null) {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) m2VarA;
            if (q0Var.I0 == null) {
                q0Var.S0();
            }
            cVar = q0Var.I0;
        } else {
            cVar = null;
        }
        if (cVar instanceof nf.c) {
            return cVar;
        }
        return null;
    }
}
