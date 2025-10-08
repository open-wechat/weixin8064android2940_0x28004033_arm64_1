package com.tencent.mm.pluginsdk.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class k4 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceInputUI f180474d;

    public k4(VoiceInputUI voiceInputUI) {
        this.f180474d = voiceInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        VoiceInputUI voiceInputUI = this.f180474d;
        boolean z16 = voiceInputUI.f179589q;
        boolean z17 = voiceInputUI.f179590r;
        if (voiceInputUI.f179589q) {
            voiceInputUI.f179589q = false;
        } else {
            voiceInputUI.f179590r = true;
            voiceInputUI.f179580e.requestLayout();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
