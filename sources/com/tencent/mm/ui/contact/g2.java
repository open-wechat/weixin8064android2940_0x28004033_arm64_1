package com.tencent.mm.ui.contact;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class g2 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f193797d;

    public g2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f193797d = contactRemarkInfoModUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int iF = com.tencent.mm.ui.tools.q3.f(editable.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "afterTextChanged() MAX_REMARK_NAME_LENGTH:%s curLength:%s", 64, Integer.valueOf(iF));
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f193797d;
        if (iF >= 64) {
            contactRemarkInfoModUI.B1.setVisibility(8);
        }
        int i16 = ContactRemarkInfoModUI.N1;
        contactRemarkInfoModUI.P6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
