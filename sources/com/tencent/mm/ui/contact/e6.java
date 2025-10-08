package com.tencent.mm.ui.contact;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class e6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f193756d;

    public e6(ModRemarkNameUI modRemarkNameUI, u5 u5Var) {
        this.f193756d = modRemarkNameUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        com.tencent.mm.ui.tools.q3.b(400, editable.toString());
        int i16 = ModRemarkNameUI.f193541s1;
        this.f193756d.O6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
