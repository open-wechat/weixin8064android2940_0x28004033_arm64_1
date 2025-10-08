package com.tencent.mm.plugin.account.ui;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes7.dex */
public class cd implements InputFilter {
    public cd(MobileVerifyUI mobileVerifyUI) {
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        return com.tencent.mm.sdk.platformtools.x8.r(charSequence);
    }
}
