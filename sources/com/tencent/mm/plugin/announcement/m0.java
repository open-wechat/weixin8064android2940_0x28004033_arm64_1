package com.tencent.mm.plugin.announcement;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class m0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70365d;

    public m0(RoomCardUI roomCardUI, c0 c0Var) {
        this.f70365d = roomCardUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int i19 = RoomCardUI.f70320y;
        this.f70365d.L6();
    }
}
