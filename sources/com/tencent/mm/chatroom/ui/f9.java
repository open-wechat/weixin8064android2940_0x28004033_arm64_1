package com.tencent.mm.chatroom.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class f9 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61241d;

    public f9(SeeRoomMemberUI seeRoomMemberUI) {
        this.f61241d = seeRoomMemberUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f61241d.f60997f.c(charSequence.toString());
    }
}
