package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes11.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q5 f172448d;

    /* renamed from: e */
    public final /* synthetic */ x0 f172449e;

    public v0(x0 x0Var, q5 q5Var) {
        this.f172449e = x0Var;
        this.f172448d = q5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172449e.g(this.f172448d, "timeout");
    }
}
