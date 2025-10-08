package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;

/* loaded from: classes3.dex */
public final class z4 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ y5 f177462d;

    public z4(y5 y5Var) {
        this.f177462d = y5Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        y5 y5Var = this.f177462d;
        Button button = y5Var.f177452z;
        Editable text = y5Var.A.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        button.setEnabled(text.length() > 0);
    }
}
