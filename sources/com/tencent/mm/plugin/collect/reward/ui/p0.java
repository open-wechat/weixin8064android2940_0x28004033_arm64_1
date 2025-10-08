package com.tencent.mm.plugin.collect.reward.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public class p0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ QrRewardSetMoneyUI f90909d;

    public p0(QrRewardSetMoneyUI qrRewardSetMoneyUI) {
        this.f90909d = qrRewardSetMoneyUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        if (iIndexOf >= 0 && length - iIndexOf > 3) {
            editable.delete(iIndexOf + 3, length);
        } else if (iIndexOf > 6) {
            editable.delete(6, iIndexOf);
        } else if (iIndexOf == -1 && length > 6) {
            editable.delete(6, length);
        }
        QrRewardSetMoneyUI qrRewardSetMoneyUI = this.f90909d;
        x3.l(qrRewardSetMoneyUI.f90868w);
        x3.i(qrRewardSetMoneyUI.f90868w, 50L);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
