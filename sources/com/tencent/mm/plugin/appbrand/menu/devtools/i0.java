package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import rd5.t0;
import rd5.u0;

/* loaded from: classes.dex */
public final class i0 implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        u0 u0Var = t0.f344539d;
        h0 h0Var = h0.f80945d;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(h0Var, 1000L, false);
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        return "\u6740\u6b7bMBFrameBiz";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return vs4.c.a();
    }
}
