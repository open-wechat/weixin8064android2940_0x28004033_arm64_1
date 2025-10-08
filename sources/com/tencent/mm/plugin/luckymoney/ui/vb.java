package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class vb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138918d;

    public vb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138918d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138918d;
        LuckyMoneyTextInputView luckyMoneyTextInputView = luckyMoneyNewPrepareUI.f137573m;
        if (luckyMoneyTextInputView != null) {
            luckyMoneyTextInputView.setHintText(luckyMoneyNewPrepareUI.f137589s1);
        }
    }
}
