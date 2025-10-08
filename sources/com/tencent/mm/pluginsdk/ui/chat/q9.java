package com.tencent.mm.pluginsdk.ui.chat;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class q9 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t9 f180194d;

    public q9(t9 t9Var) {
        this.f180194d = t9Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        t9 t9Var = this.f180194d;
        if (t9Var.T.size() < 2 || ((t9Var.f180243m.getText() != null && t9Var.f180243m.getText().length() > 0) || (t9Var.f180243m.getHint() != null && t9Var.f180243m.getHint().length() > 0))) {
            t9Var.f180240h.setVisibility(8);
        } else {
            t9Var.f180240h.setVisibility(0);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
