package com.tencent.mm.ui.contact;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class w2 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194282d;

    public w2(ContactRemarkInfoModUI contactRemarkInfoModUI, g2 g2Var) {
        this.f194282d = contactRemarkInfoModUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = ContactRemarkInfoModUI.N1;
        this.f194282d.P6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
