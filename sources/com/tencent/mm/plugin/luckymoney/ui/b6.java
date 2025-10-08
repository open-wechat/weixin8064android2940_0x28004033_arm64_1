package com.tencent.mm.plugin.luckymoney.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class b6 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyMoneyInputView f138101d;

    public b6(LuckyMoneyMoneyInputView luckyMoneyMoneyInputView) {
        this.f138101d = luckyMoneyMoneyInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(editable.toString());
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = this.f138101d;
        if (zK0) {
            luckyMoneyMoneyInputView.f137451d.setFixedLabelText("");
        } else {
            luckyMoneyMoneyInputView.f137451d.setFixedLabelText(luckyMoneyMoneyInputView.f137456i);
        }
        nj njVar = luckyMoneyMoneyInputView.f137454g;
        if (njVar != null) {
            njVar.E4(false, luckyMoneyMoneyInputView.getInputViewId());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(editable.toString())) {
            luckyMoneyMoneyInputView.f137452e.setContentDescription(((Object) luckyMoneyMoneyInputView.f137452e.getText()) + "0" + luckyMoneyMoneyInputView.f137456i);
            return;
        }
        luckyMoneyMoneyInputView.f137452e.setContentDescription(((Object) luckyMoneyMoneyInputView.f137452e.getText()) + editable.toString() + luckyMoneyMoneyInputView.f137456i);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
