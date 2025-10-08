package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class go implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyTextInputView f138336d;

    public go(LuckyMoneyTextInputView luckyMoneyTextInputView) {
        this.f138336d = luckyMoneyTextInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        LuckyMoneyTextInputView luckyMoneyTextInputView = this.f138336d;
        nj njVar = luckyMoneyTextInputView.f138022i;
        if (njVar != null) {
            njVar.E4(true, luckyMoneyTextInputView.getInputViewId());
        }
    }
}
