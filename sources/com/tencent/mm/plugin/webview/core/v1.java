package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class v1 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171975a;

    public v1(c3 c3Var) {
        this.f171975a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://webview/close/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        c3 c3Var = this.f171975a;
        if (c3Var.Q.c().f(17)) {
            c3Var.E0();
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "close window permission fail", null);
        return true;
    }
}
