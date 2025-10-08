package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class a2 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171729a;

    public a2(c3 c3Var) {
        this.f171729a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://gethtml/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        String strSubstring = url.substring(17);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        c3 c3Var = this.f171729a;
        com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "[oneliang]get html content :".concat(strSubstring), null);
        c3Var.getClass();
        Iterator it = c3Var.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).o(strSubstring);
        }
        return false;
    }
}
