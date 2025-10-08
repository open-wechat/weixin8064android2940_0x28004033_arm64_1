package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.plugin.webview.ui.tools.jd;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q0 q0Var) {
        super(0);
        this.f171824d = q0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, IOException {
        q0 q0Var = this.f171824d;
        com.tencent.mm.sdk.platformtools.m2.j(q0Var.U(), "WebView-Trace inject#" + q0Var.V(), null);
        q0Var.f0().b();
        q0Var.g0().j();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ((c3) q0Var).n1().b(false, jd.f174826e);
        return oh5.f0.f319900a;
    }
}
