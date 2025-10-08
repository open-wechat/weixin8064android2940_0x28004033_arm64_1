package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class b2 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171740a;

    public b2(c3 c3Var) {
        this.f171740a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://profile/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String strSubstring = url.substring(17);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        boolean z16 = strSubstring.length() == 0;
        c3 c3Var = this.f171740a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "handleUrl fail, username is null", null);
            return true;
        }
        if (c3Var.Q.c().f(2)) {
            gj4.m mVarG0 = c3Var.g0();
            if (mVarG0.f247431i) {
                com.tencent.mm.sdk.platformtools.q3 q3Var = mVarG0.f247428f;
                if (q3Var != null) {
                    q3Var.post(new gj4.l0(mVarG0, strSubstring));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGoProfile fail, not ready", null);
            }
        }
        return true;
    }
}
