package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f172522d;

    public l3(w3 w3Var) {
        this.f172522d = w3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3 w3Var = this.f172522d;
        com.tencent.xweb.d1 d1Var = w3Var.f172632e;
        if (d1Var != null) {
            w3Var.d(d1Var);
            return;
        }
        com.tencent.xweb.d1 d1Var2 = w3Var.f172633f;
        if (d1Var2 != null) {
            w3Var.c(d1Var2);
        }
    }
}
