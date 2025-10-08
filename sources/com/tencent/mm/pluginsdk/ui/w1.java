package com.tencent.mm.pluginsdk.ui;

import android.view.View;

/* loaded from: classes.dex */
public class w1 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMPhoneNumberEditText f181573d;

    public w1(MMPhoneNumberEditText mMPhoneNumberEditText) {
        this.f181573d = mMPhoneNumberEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        MMPhoneNumberEditText mMPhoneNumberEditText = this.f181573d;
        View.OnFocusChangeListener onFocusChangeListener = mMPhoneNumberEditText.f179490i;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
        mMPhoneNumberEditText.b();
    }
}
