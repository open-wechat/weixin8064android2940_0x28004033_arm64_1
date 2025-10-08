package com.tencent.mm.pluginsdk.ui.span;

import android.view.View;

/* loaded from: classes4.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f180821d;

    public u0(w0 w0Var) {
        this.f180821d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w0 w0Var = this.f180821d;
        View.OnLongClickListener onLongClickListener = w0Var.f180838q;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(w0Var.f180831g);
            w0Var.f180832h = true;
            w0Var.b();
        }
        View view = w0Var.f180831g;
        if (view == null || !view.isPressed()) {
            return;
        }
        w0Var.f180832h = true;
        w0Var.b();
    }
}
