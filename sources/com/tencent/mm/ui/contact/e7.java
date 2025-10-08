package com.tencent.mm.ui.contact;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class e7 implements TextWatcher {

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.e4 f193757d = new com.tencent.mm.sdk.platformtools.e4(new d7(this), false);

    /* renamed from: e */
    public final /* synthetic */ OnlyChatContactMgrUI f193758e;

    public e7(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f193758e = onlyChatContactMgrUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f193757d;
        e4Var.d();
        e4Var.c(500L, 500L);
    }
}
