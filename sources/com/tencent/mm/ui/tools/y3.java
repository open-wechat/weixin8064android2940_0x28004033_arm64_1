package com.tencent.mm.ui.tools;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class y3 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f197526d;

    public y3(z3 z3Var) {
        this.f197526d = z3Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        z3 z3Var = this.f197526d;
        if (z3Var.f197545d != null) {
            int i16 = z3Var.f197547f.bottom;
            z3Var.f197548g.getWindowVisibleDisplayFrame(this.f197526d.f197547f);
            if (this.f197526d.f197547f.bottom != i16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "onGlobalLayout: %s, %s", Integer.valueOf(i16), this.f197526d.f197547f.toShortString());
                z3.c(this.f197526d);
            }
        }
    }
}
