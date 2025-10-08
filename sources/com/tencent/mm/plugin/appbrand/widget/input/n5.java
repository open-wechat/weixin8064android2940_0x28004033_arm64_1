package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class n5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ p5 f86298d;

    public n5(p5 p5Var) {
        this.f86298d = p5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        p5 p5Var = this.f86298d;
        if (p5Var.f86355b != null) {
            p5.a(p5Var);
        }
    }
}
