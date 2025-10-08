package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class uh implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyNameUI f152068d;

    public uh(SettingsModifyNameUI settingsModifyNameUI) {
        this.f152068d = settingsModifyNameUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f152068d.enableOptionMenu(true);
    }
}
