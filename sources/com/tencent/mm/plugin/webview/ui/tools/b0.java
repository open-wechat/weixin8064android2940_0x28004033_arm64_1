package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes10.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f173878d;

    public b0(e0 e0Var) {
        this.f173878d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f173878d;
        e0Var.f174049f.setResult(1);
        e0Var.f174049f.finish();
    }
}
