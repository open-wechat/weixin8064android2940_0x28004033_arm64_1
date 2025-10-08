package com.tencent.mm.wallet_core.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes10.dex */
public class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f200857d;

    /* renamed from: e */
    public final /* synthetic */ s0 f200858e;

    public q0(s0 s0Var, View view) {
        this.f200858e = s0Var;
        this.f200857d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        s0 s0Var = this.f200858e;
        boolean zIsShown = s0Var.f200872h.mWcKeyboard.isShown();
        View view = this.f200857d;
        if (!zIsShown && view.isShown()) {
            if (s0Var.f200869e || !s0Var.f200868d) {
                s0Var.f200872h.showNormalStWcKb();
            }
            s0Var.f200868d = false;
        }
        s0Var.f200872h.mWcKeyboard.setInputEditText(s0Var.f200870f);
        ((InputMethodManager) s0Var.f200872h.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
