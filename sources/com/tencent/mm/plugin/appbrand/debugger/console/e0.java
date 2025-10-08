package com.tencent.mm.plugin.appbrand.debugger.console;

/* loaded from: classes7.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f73238d;

    public e0(f0 f0Var) {
        this.f73238d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f73238d;
        int lineTop = f0Var.getLayout().getLineTop(f0Var.getLineCount()) - f0Var.getHeight();
        if (lineTop > 0) {
            f0Var.scrollTo(0, lineTop);
        }
    }
}
