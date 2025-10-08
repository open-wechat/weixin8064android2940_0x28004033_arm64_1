package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class h4 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ i4 f86216d;

    public h4(i4 i4Var) {
        this.f86216d = i4Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        i4 i4Var = this.f86216d;
        i4Var.f86233d.removeCallbacks(i4Var.f86236g);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
