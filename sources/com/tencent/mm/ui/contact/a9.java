package com.tencent.mm.ui.contact;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class a9 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public boolean f193660d = false;

    public a9(w8 w8Var) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (this.f193660d) {
            return;
        }
        this.f193660d = true;
        xc3.r.INSTANCE.j6(3, 2, 10);
    }
}
