package com.tencent.mm.plugin.aa.ui;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z1 f68669d;

    public y1(z1 z1Var) {
        this.f68669d = z1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z1 z1Var = this.f68669d;
        z1Var.f68684i.hideTenpayKB();
        if (z1Var.f68679d) {
            ((InputMethodManager) z1Var.f68684i.getContext().getSystemService("input_method")).showSoftInput(z1Var.f68681f, 0);
        }
    }
}
