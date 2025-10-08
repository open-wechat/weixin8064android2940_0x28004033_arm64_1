package com.tencent.mm.plugin.luckymoney.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class mj implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNumInputView f138580d;

    public mj(LuckyMoneyNumInputView luckyMoneyNumInputView) {
        this.f138580d = luckyMoneyNumInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        LuckyMoneyNumInputView luckyMoneyNumInputView = this.f138580d;
        nj njVar = luckyMoneyNumInputView.f137837g;
        if (njVar != null) {
            njVar.E4(false, luckyMoneyNumInputView.getInputViewId());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(editable.toString())) {
            luckyMoneyNumInputView.f137834d.setContentDescription(((Object) luckyMoneyNumInputView.f137834d.getText()) + "0" + ((Object) luckyMoneyNumInputView.f137836f.getText()));
            return;
        }
        luckyMoneyNumInputView.f137834d.setContentDescription(((Object) luckyMoneyNumInputView.f137834d.getText()) + editable.toString() + ((Object) luckyMoneyNumInputView.f137836f.getText()));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
