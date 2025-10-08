package com.tencent.mm.plugin.topstory.ui.home;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes9.dex */
public class e2 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ TopStoryUploadUI f164981d;

    public e2(TopStoryUploadUI topStoryUploadUI) {
        this.f164981d = topStoryUploadUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        wu0.g gVar = TopStoryUploadUI.E;
        TopStoryUploadUI topStoryUploadUI = this.f164981d;
        topStoryUploadUI.N6();
        if (topStoryUploadUI.f164951y.getText().toString().length() <= 200) {
            topStoryUploadUI.enableOptionMenu(0, true);
        } else {
            topStoryUploadUI.enableOptionMenu(0, false);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
