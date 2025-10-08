package com.tencent.mm.plugin.teenmode.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import com.tencent.mm.ui.widget.MMClearEditText;

/* loaded from: classes7.dex */
public final class w5 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ Button f163275d;

    /* renamed from: e */
    public final /* synthetic */ TeenModeGuardianInfoUI f163276e;

    public w5(Button button, TeenModeGuardianInfoUI teenModeGuardianInfoUI) {
        this.f163275d = button;
        this.f163276e = teenModeGuardianInfoUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = TeenModeGuardianInfoUI.f162995h;
        TeenModeGuardianInfoUI teenModeGuardianInfoUI = this.f163276e;
        this.f163275d.setEnabled(((MMClearEditText) ((oh5.n) teenModeGuardianInfoUI.f162996f).getValue()).length() > 0 && ((MMClearEditText) ((oh5.n) teenModeGuardianInfoUI.f162997g).getValue()).length() > 0);
        TeenModeGuardianInfoUI.Q6(teenModeGuardianInfoUI, "");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
