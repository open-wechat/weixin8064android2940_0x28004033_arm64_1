package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class gg implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyAliasUI f151612d;

    public gg(SettingsModifyAliasUI settingsModifyAliasUI) {
        this.f151612d = settingsModifyAliasUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z16 = (editable == null || com.tencent.mm.sdk.platformtools.x8.K0(editable.toString())) ? false : true;
        SettingsModifyAliasUI settingsModifyAliasUI = this.f151612d;
        settingsModifyAliasUI.f151132h.setEnabled(z16);
        if (z16) {
            return;
        }
        settingsModifyAliasUI.Q6("");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
