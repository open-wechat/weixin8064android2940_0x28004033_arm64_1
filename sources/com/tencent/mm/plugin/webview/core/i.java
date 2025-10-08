package com.tencent.mm.plugin.webview.core;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q0 q0Var) {
        super(0);
        this.f171817d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String url;
        LinkedList linkedList;
        q0 q0Var = this.f171817d;
        if (q0Var.f171931z0.contains(Integer.valueOf(q0Var.f171911p0))) {
            com.tencent.mm.sdk.platformtools.m2.j(q0Var.U(), "WebView-Trace PageLoadFull has commit status return", null);
        } else {
            String str = q0Var.D;
            if (str == null || wk5.n0.K(str)) {
                url = q0Var.f171880a.getUrl();
                if (url == null) {
                    url = "";
                }
            } else {
                url = q0Var.D;
            }
            q0Var.Q0(url);
            gj4.m mVarG0 = q0Var.g0();
            if (mVarG0 != null && (linkedList = mVarG0.f247427e) != null) {
                linkedList.clear();
            }
            q0Var.X0(url);
        }
        return oh5.f0.f319900a;
    }
}
