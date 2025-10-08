package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class h7 implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f174759d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a6 f174760e;

    public h7(a6 a6Var) {
        this.f174760e = a6Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "<init>#OpenMaterialReleaser", null);
    }

    @Override // c65.a
    public void dead() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "dead#OpenMaterialReleaser, isKept: " + this.f174759d, null);
        a6 a6Var = this.f174760e;
        a6Var.O = null;
        a6Var.P = null;
        a6Var.Q = null;
        this.f174759d = false;
    }
}
