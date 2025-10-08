package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f177085e;

    public h4(n4 n4Var, int i16) {
        this.f177084d = n4Var;
        this.f177085e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj4.m mVarG0;
        com.tencent.mm.plugin.webview.core.q0 q0Var = this.f177084d.G;
        if (q0Var == null || (mVarG0 = q0Var.g0()) == null) {
            return;
        }
        mVarG0.J(this.f177085e, 0);
    }
}
