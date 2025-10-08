package com.tencent.mm.plugin.webview.core;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class u1 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171961a;

    public u1(c3 c3Var) {
        this.f171961a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://addfriend/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        c3 c3Var = this.f171961a;
        if (!c3Var.Q.c().f(5)) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "AddFriendHandler, permission fail", null);
            return true;
        }
        String strSubstring = url.substring(19);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        if (x8.K0(strSubstring)) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("from_webview", true);
        bundle.putString("userName", strSubstring);
        try {
            c3Var.e0().Qe(8, bundle, c3Var.V());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(c3Var.o1(), "AddFriendHandler, ex = " + e16.getMessage(), null);
        }
        return true;
    }
}
