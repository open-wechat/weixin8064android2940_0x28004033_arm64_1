package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class pb extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final pb f176328d = new pb();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws Exception {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        boolean z16 = context instanceof WebViewUI;
        gj4.g gVar = env.f247399d;
        if (!z16) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        com.tencent.mm.plugin.webview.ui.tools.a6 a6Var = ((WebViewUI) context).f173764h2;
        a6Var.getClass();
        a6Var.g0(0L, new ArrayList(), false, false, -1, 1);
        gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return x61.j0.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "showMenu";
    }
}
