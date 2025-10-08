package com.tencent.mm.ui.base.preference;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes3.dex */
public class a implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ AutoHintSizeEditText f186200d;

    public a(AutoHintSizeEditText autoHintSizeEditText) {
        this.f186200d = autoHintSizeEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        AutoHintSizeEditText autoHintSizeEditText = this.f186200d;
        CharSequence hint = autoHintSizeEditText.getHint();
        int width = (autoHintSizeEditText.getWidth() - autoHintSizeEditText.getPaddingLeft()) - autoHintSizeEditText.getPaddingRight();
        int i16 = AutoHintSizeEditText.f186148i;
        autoHintSizeEditText.a(editable, hint, width);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
