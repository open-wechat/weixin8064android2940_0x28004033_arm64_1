package com.tencent.mm.plugin.finder.live.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class a6 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ c6 f109777d;

    public a6(c6 c6Var) {
        this.f109777d = c6Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextView textView;
        boolean z16 = String.valueOf(editable).length() == 0;
        c6 c6Var = this.f109777d;
        if (!z16 && (textView = c6Var.L) != null) {
            textView.setVisibility(4);
        }
        c6Var.Q();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
