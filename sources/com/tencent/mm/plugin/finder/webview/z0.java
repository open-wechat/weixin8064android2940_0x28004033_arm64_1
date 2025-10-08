package com.tencent.mm.plugin.finder.webview;

/* loaded from: classes6.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f128743d;

    public z0(n1 n1Var) {
        this.f128743d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f128743d;
        com.tencent.xweb.d1 d1Var = n1Var.f128700c;
        if (d1Var != null) {
            n1Var.k(d1Var);
            return;
        }
        com.tencent.xweb.d1 d1Var2 = n1Var.f128701d;
        if (d1Var2 != null) {
            n1Var.j(d1Var2);
        }
    }
}
