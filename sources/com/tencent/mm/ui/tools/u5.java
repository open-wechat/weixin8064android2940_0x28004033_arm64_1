package com.tencent.mm.ui.tools;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class u5 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMTextInputUI f197443d;

    public u5(MMTextInputUI mMTextInputUI) {
        this.f197443d = mMTextInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable.toString();
        MMTextInputUI mMTextInputUI = this.f197443d;
        if (!mMTextInputUI.f196860m) {
            if (string.trim().length() > 0) {
                mMTextInputUI.enableOptionMenu(true);
            } else {
                mMTextInputUI.enableOptionMenu(false);
            }
        }
        if (mMTextInputUI.f196857g > 0) {
            mMTextInputUI.f196859i = 0;
            for (int i16 = 0; i16 < string.length(); i16++) {
                if (com.tencent.mm.sdk.platformtools.x8.z0(string.charAt(i16))) {
                    mMTextInputUI.f196859i += 2;
                } else {
                    mMTextInputUI.f196859i++;
                }
            }
            int i17 = mMTextInputUI.f196859i;
            if (i17 >= mMTextInputUI.f196858h && i17 <= mMTextInputUI.f196857g) {
                mMTextInputUI.enableOptionMenu(true);
                mMTextInputUI.f196856f.setVisibility(0);
                mMTextInputUI.f196856f.setTextColor(mMTextInputUI.getResources().getColor(R.color.a8m));
                mMTextInputUI.f196856f.setText(mMTextInputUI.getString(R.string.jue, Integer.valueOf((mMTextInputUI.f196857g - mMTextInputUI.f196859i) >> 1)));
                return;
            }
            if (i17 <= mMTextInputUI.f196857g) {
                mMTextInputUI.enableOptionMenu(mMTextInputUI.f196860m || i17 > 0);
                mMTextInputUI.f196856f.setVisibility(8);
            } else {
                mMTextInputUI.enableOptionMenu(false);
                mMTextInputUI.f196856f.setVisibility(0);
                mMTextInputUI.f196856f.setTextColor(mMTextInputUI.getResources().getColor(R.color.a8n));
                mMTextInputUI.f196856f.setText(mMTextInputUI.getString(R.string.juf, Integer.valueOf(((mMTextInputUI.f196859i - mMTextInputUI.f196857g) >> 1) + 1)));
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
