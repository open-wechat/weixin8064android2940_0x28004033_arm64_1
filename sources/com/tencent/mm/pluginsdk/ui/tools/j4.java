package com.tencent.mm.pluginsdk.ui.tools;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.contact.ModRemarkNameUI;

/* loaded from: classes.dex */
public abstract class j4 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public y45.f1 f181279d = null;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        y45.f1 f1Var = this.f181279d;
        if (f1Var != null) {
            ModRemarkNameUI modRemarkNameUI = ((com.tencent.mm.ui.contact.v5) f1Var).f194268a;
            if (modRemarkNameUI.f193543e.getText().toString().trim().length() > 0) {
                modRemarkNameUI.enableOptionMenu(true);
            }
        }
    }
}
