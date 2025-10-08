package com.tencent.mm.ui.tools;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class x3 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f197504d;

    public x3(z3 z3Var) {
        this.f197504d = z3Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        z3 z3Var = this.f197504d;
        if (z3Var.f197545d != null) {
            z3.c(z3Var);
        }
    }
}
