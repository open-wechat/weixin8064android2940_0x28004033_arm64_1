package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes7.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177405d;

    public u5(y5 y5Var) {
        this.f177405d = y5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y5 y5Var = this.f177405d;
        MPSmileyFooter sayFooter = y5Var.getSayFooter();
        if (!sayFooter.d()) {
            sayFooter.setVisibility(8);
        }
        y5Var.getSayFooter().postInvalidate();
        y5Var.C.postInvalidate();
    }
}
