package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class t1 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171953a;

    public t1(c3 c3Var) {
        this.f171953a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://jump/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        c3 c3Var = this.f171953a;
        if (!((c3Var.Q.b().f181712d & 2) > 0)) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "ActivityJumpHandler not allow, no inner url generalcontrol, url = %s", url);
            return true;
        }
        try {
            c3Var.e0().l1(url, c3Var.Q.c().f(7));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(c3Var.o1(), "ActivityJumpHandler, ex = " + e16.getMessage(), null);
        }
        return true;
    }
}
