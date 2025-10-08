package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class z1 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171994a;

    public z1(c3 c3Var) {
        this.f171994a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://connectToFreeWifi/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.s(this.f171994a.o1(), "freewifi had Deprecated", null);
        return true;
    }
}
