package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class p0 implements com.tencent.mm.plugin.webview.permission.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f171875a;

    public p0(q0 q0Var) {
        this.f171875a = q0Var;
    }

    @Override // com.tencent.mm.plugin.webview.permission.u
    public String a() {
        q0 q0Var = this.f171875a;
        String str = wk5.n0.K(q0Var.G) ? q0Var.E : q0Var.G;
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (!z16) {
            String url = q0Var.f171880a.getUrl();
            return url == null ? q0.N0.a(q0Var.d0()) : url;
        }
        String str2 = wk5.n0.K(q0Var.G) ? q0Var.E : q0Var.G;
        kotlin.jvm.internal.o.d(str2);
        return str2;
    }

    @Override // com.tencent.mm.plugin.webview.permission.u
    public String b() {
        return this.f171875a.E;
    }
}
