package com.tencent.mm.pluginsdk.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class b2 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ f2 f179616d;

    public b2(f2 f2Var, MultiSelectContactView multiSelectContactView) {
        this.f179616d = f2Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        f2 f2Var = this.f179616d;
        MultiSelectContactView multiSelectContactView = f2Var.f180405e;
        int i19 = MultiSelectContactView.f179491x;
        multiSelectContactView.b();
        h2 h2Var = f2Var.f180405e.f179497i;
        if (h2Var != null) {
            h2Var.U4(charSequence.toString());
        }
    }
}
