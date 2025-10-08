package com.tencent.mm.plugin.remittance.ui;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f148700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f148701e;

    public x(a0 a0Var, EditText editText) {
        this.f148701e = a0Var;
        this.f148700d = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditText editText = this.f148700d;
        editText.requestFocus();
        ((InputMethodManager) this.f148701e.f148304a.getSystemService("input_method")).showSoftInput(editText, 0);
    }
}
