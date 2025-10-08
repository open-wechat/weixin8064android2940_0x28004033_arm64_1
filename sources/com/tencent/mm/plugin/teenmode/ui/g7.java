package com.tencent.mm.plugin.teenmode.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class g7 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ TeenModeVerifyPwdUI f163112d;

    public g7(TeenModeVerifyPwdUI teenModeVerifyPwdUI) {
        this.f163112d = teenModeVerifyPwdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zK0 = x8.K0(editable.toString());
        TeenModeVerifyPwdUI teenModeVerifyPwdUI = this.f163112d;
        if (!zK0) {
            teenModeVerifyPwdUI.f163012h.setEnabled(true);
        } else {
            teenModeVerifyPwdUI.f163012h.setEnabled(false);
            teenModeVerifyPwdUI.Q6("");
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
