package com.tencent.mm.chatroom.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes9.dex */
public class fb implements TextWatcher {

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.e4 f61243d = new com.tencent.mm.sdk.platformtools.e4(rg0.j1.e().a(), (com.tencent.mm.sdk.platformtools.d4) new eb(this), false);

    /* renamed from: e */
    public final /* synthetic */ SelectServiceNotifySenderUI f61244e;

    public fb(SelectServiceNotifySenderUI selectServiceNotifySenderUI) {
        this.f61244e = selectServiceNotifySenderUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f61243d;
        e4Var.d();
        e4Var.c(500L, 500L);
    }
}
