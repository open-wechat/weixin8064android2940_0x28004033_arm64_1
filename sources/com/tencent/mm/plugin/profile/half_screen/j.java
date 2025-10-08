package com.tencent.mm.plugin.profile.half_screen;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public final class j implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ModDescriptionUI f144705d;

    public j(ModDescriptionUI modDescriptionUI) {
        this.f144705d = modDescriptionUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        this.f144705d.onChange();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
