package com.tencent.mm.pluginsdk.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class v1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMPhoneNumberEditText f181567d;

    public v1(MMPhoneNumberEditText mMPhoneNumberEditText) {
        this.f181567d = mMPhoneNumberEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        boolean zK0 = x8.K0(charSequence.toString());
        MMPhoneNumberEditText mMPhoneNumberEditText = this.f181567d;
        if (zK0) {
            mMPhoneNumberEditText.f179488g = true;
        } else {
            mMPhoneNumberEditText.f179488g = false;
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        n2 n2Var;
        n2 n2Var2;
        n2 n2Var3;
        int i19 = MMPhoneNumberEditText.f179484m;
        MMPhoneNumberEditText mMPhoneNumberEditText = this.f181567d;
        mMPhoneNumberEditText.b();
        if (charSequence.toString().equals("") && !mMPhoneNumberEditText.f179488g) {
            if (mMPhoneNumberEditText.f179486e == null || !mMPhoneNumberEditText.isFocused()) {
                return;
            }
            ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) mMPhoneNumberEditText.f179486e;
            if (profileEditPhoneNumberView.f179515h.getChildCount() - 1 == 1 || (n2Var3 = profileEditPhoneNumberView.f179517m) == null) {
                return;
            }
            n2Var3.onChange();
            return;
        }
        if (charSequence.toString().equals("") || !mMPhoneNumberEditText.f179488g) {
            if (mMPhoneNumberEditText.f179486e == null || !mMPhoneNumberEditText.isFocused() || (n2Var = ((ProfileEditPhoneNumberView) mMPhoneNumberEditText.f179486e).f179517m) == null) {
                return;
            }
            n2Var.onChange();
            return;
        }
        if (mMPhoneNumberEditText.f179486e == null || !mMPhoneNumberEditText.isFocused() || (n2Var2 = ((ProfileEditPhoneNumberView) mMPhoneNumberEditText.f179486e).f179517m) == null) {
            return;
        }
        n2Var2.onChange();
    }
}
