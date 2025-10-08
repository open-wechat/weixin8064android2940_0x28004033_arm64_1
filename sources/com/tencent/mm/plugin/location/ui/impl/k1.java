package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes13.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136162d;

    public k1(w1 w1Var) {
        this.f136162d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View currentFocus;
        w1 w1Var = this.f136162d;
        w1Var.J1 = true;
        w1Var.f136262u1.requestFocus();
        Activity activity = w1Var.f136238d;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager != null && (currentFocus = activity.getCurrentFocus()) != null && currentFocus.getWindowToken() != null) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "showSoftInputMethod", null);
    }
}
