package com.tencent.mm.plugin.remittance.ui;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f148644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f148645e;

    public t(a0 a0Var, EditText editText) {
        this.f148645e = a0Var;
        this.f148644d = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditText editText = this.f148644d;
        editText.requestFocus();
        ((InputMethodManager) this.f148645e.f148304a.getSystemService("input_method")).showSoftInput(editText, 0);
    }
}
