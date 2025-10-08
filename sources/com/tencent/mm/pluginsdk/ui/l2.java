package com.tencent.mm.pluginsdk.ui;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMPhoneNumberEditText f180476d;

    public l2(ProfileEditPhoneNumberView profileEditPhoneNumberView, MMPhoneNumberEditText mMPhoneNumberEditText) {
        this.f180476d = mMPhoneNumberEditText;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMPhoneNumberEditText mMPhoneNumberEditText = this.f180476d;
        mMPhoneNumberEditText.setSelection(mMPhoneNumberEditText.getText().length());
        ((InputMethodManager) mMPhoneNumberEditText.getContext().getSystemService("input_method")).showSoftInput(mMPhoneNumberEditText, 0);
    }
}
