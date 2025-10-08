package com.tencent.mm.plugin.fav.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public final class o0 implements TextWatcher {
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String strValueOf = String.valueOf(editable);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavChangeTagUI", "afterTextChanged = ".concat(strValueOf), null);
        if (strValueOf.length() <= 18 || editable == null) {
            return;
        }
        editable.delete(18, strValueOf.length());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
