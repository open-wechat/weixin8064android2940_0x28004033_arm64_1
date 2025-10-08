package com.tencent.mm.wallet_core.ui;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes10.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x0 f200903d;

    public w0(x0 x0Var) {
        this.f200903d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f200903d;
        x0Var.f200911i.hideTenpayKB();
        if (x0Var.f200906d) {
            ((InputMethodManager) x0Var.f200911i.getContext().getSystemService("input_method")).showSoftInput(x0Var.f200908f, 0);
        }
    }
}
