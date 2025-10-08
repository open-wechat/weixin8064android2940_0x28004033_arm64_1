package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class j5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z4 f174809d;

    public j5(z4 z4Var) {
        this.f174809d = z4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z4 z4Var = this.f174809d;
        com.tencent.xweb.d1 d1Var = z4Var.f177515c;
        if (d1Var != null) {
            z4Var.t(d1Var);
            return;
        }
        com.tencent.xweb.d1 d1Var2 = z4Var.f177516d;
        if (d1Var2 != null) {
            z4Var.s(d1Var2);
        }
    }
}
