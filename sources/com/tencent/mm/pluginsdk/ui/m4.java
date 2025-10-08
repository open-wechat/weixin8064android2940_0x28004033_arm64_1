package com.tencent.mm.pluginsdk.ui;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes13.dex */
public class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f180482d;

    public m4(n4 n4Var) {
        this.f180482d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f180482d.f180486d.f179580e.requestFocus();
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.pluginsdk.ui.m4$$a
            @Override // java.lang.Runnable
            public final void run() {
                n4 n4Var = this.f180483d.f180482d;
                ((InputMethodManager) n4Var.f180486d.getContext().getSystemService("input_method")).showSoftInput(n4Var.f180486d.f179580e, 0);
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 200L, false);
    }
}
