package com.tencent.mm.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public class vg implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ xg f197771d;

    public vg(xg xgVar) {
        this.f197771d = xgVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        xg xgVar = this.f197771d;
        if (editable == null || editable.length() <= 0) {
            xgVar.f199197f.setVisibility(8);
        } else {
            xgVar.f199197f.setVisibility(0);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
