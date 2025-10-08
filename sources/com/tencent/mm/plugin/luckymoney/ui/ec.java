package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public final class ec implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f138214e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f138215f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f138216g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ EditText f138217h;

    public ec(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, View.OnFocusChangeListener onFocusChangeListener, WcPayKeyboard wcPayKeyboard, boolean z16, EditText editText) {
        this.f138213d = luckyMoneyNewPrepareUI;
        this.f138214e = onFocusChangeListener;
        this.f138215f = wcPayKeyboard;
        this.f138216g = z16;
        this.f138217h = editText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v16, boolean z16) {
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        kotlin.jvm.internal.o.g(v16, "v");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        if (z16) {
            boolean zB = kotlin.jvm.internal.o.b("mAmountEt", v16.getTag());
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138213d;
            if (zB) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[5];
                objArr[0] = 4;
                objArr[1] = Integer.valueOf(luckyMoneyNewPrepareUI.X1);
                objArr[2] = Float.valueOf(luckyMoneyNewPrepareUI.W1);
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = luckyMoneyNewPrepareUI.f137567i;
                objArr[3] = (luckyMoneyMoneyInputView == null || (editText4 = luckyMoneyMoneyInputView.getEditText()) == null) ? null : editText4.getText();
                LuckyMoneyNumInputView luckyMoneyNumInputView = luckyMoneyNewPrepareUI.f137565h;
                objArr[4] = (luckyMoneyNumInputView == null || (editText3 = luckyMoneyNumInputView.getEditText()) == null) ? null : editText3.getText();
                g0Var.c(25925, objArr);
            } else if (kotlin.jvm.internal.o.b("mNumEt", v16.getTag())) {
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr2 = new Object[5];
                objArr2[0] = 5;
                objArr2[1] = Integer.valueOf(luckyMoneyNewPrepareUI.X1);
                objArr2[2] = Float.valueOf(luckyMoneyNewPrepareUI.W1);
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView2 = luckyMoneyNewPrepareUI.f137567i;
                objArr2[3] = (luckyMoneyMoneyInputView2 == null || (editText2 = luckyMoneyMoneyInputView2.getEditText()) == null) ? null : editText2.getText();
                LuckyMoneyNumInputView luckyMoneyNumInputView2 = luckyMoneyNewPrepareUI.f137565h;
                objArr2[4] = (luckyMoneyNumInputView2 == null || (editText = luckyMoneyNumInputView2.getEditText()) == null) ? null : editText.getText();
                g0Var2.c(25925, objArr2);
            }
            Object systemService = luckyMoneyNewPrepareUI.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(v16.getWindowToken(), 0);
            }
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new cc(this.f138215f, v16, this.f138216g, this.f138217h, this.f138213d), 300L);
        } else {
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new dc(this.f138215f), 200L);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f138214e;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(v16, z16);
        }
    }
}
