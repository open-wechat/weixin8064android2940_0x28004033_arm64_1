package com.tencent.mm.chatroom.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class na implements TextWatcher {

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.e4 f61419d = new com.tencent.mm.sdk.platformtools.e4(rg0.j1.e().a(), (com.tencent.mm.sdk.platformtools.d4) new ma(this), false);

    /* renamed from: e */
    public final /* synthetic */ SelectMemberUI f61420e;

    public na(SelectMemberUI selectMemberUI) {
        this.f61420e = selectMemberUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f61419d;
        e4Var.d();
        e4Var.c(500L, 500L);
    }
}
