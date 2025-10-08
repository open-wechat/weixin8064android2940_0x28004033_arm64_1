package com.tencent.mm.plugin.sns.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class mg implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SnsEditText f159923d;

    public mg(SnsEditText snsEditText) {
        this.f159923d = snsEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (charSequence != null) {
            this.f159923d.f157394J = charSequence.length();
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsEditText snsEditText = this.f159923d;
        try {
            if (snsEditText.I) {
                if (charSequence == null || charSequence.length() < Integer.MAX_VALUE) {
                    snsEditText.H = 0;
                } else if (charSequence.length() - snsEditText.f157394J > Integer.MAX_VALUE) {
                    snsEditText.H = charSequence.length() - snsEditText.f157394J;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsEditText", e16, "", new Object[0]);
        }
    }
}
