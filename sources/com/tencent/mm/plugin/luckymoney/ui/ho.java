package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class ho extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyTextInputView f138388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho(LuckyMoneyTextInputView luckyMoneyTextInputView) {
        super(false);
        this.f138388d = luckyMoneyTextInputView;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        View.OnClickListener onClickListener = this.f138388d.f138023m;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
