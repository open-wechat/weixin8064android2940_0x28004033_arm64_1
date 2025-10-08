package com.tencent.mm.plugin.collect.reward.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class b implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardGrantUI f90872d;

    public b(QrRewardGrantUI qrRewardGrantUI) {
        this.f90872d = qrRewardGrantUI;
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
        int iRound = (int) Math.round(x8.F(editable.toString(), 0.0d) * 100.0d);
        QrRewardGrantUI qrRewardGrantUI = this.f90872d;
        QrRewardGrantUI.L6(qrRewardGrantUI, iRound);
        qrRewardGrantUI.f90803r = iRound;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
