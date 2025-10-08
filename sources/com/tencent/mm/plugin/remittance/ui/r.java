package com.tencent.mm.plugin.remittance.ui;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditText f148608d;

    /* renamed from: e */
    public final /* synthetic */ a0 f148609e;

    public r(a0 a0Var, EditText editText) {
        this.f148609e = a0Var;
        this.f148608d = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditText editText = this.f148608d;
        editText.requestFocus();
        ((InputMethodManager) this.f148609e.f148304a.getSystemService("input_method")).showSoftInput(editText, 0);
    }
}
