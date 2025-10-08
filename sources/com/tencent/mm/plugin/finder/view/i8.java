package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes2.dex */
public final class i8 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendReadingEditView f124339d;

    public i8(FinderExtendReadingEditView finderExtendReadingEditView) {
        this.f124339d = finderExtendReadingEditView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f124339d.a();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
