package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class gj extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        super(false);
        this.f138325d = luckyMoneyNotHookReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = LuckyMoneyNotHookReceiveUI.F1;
        this.f138325d.V6(true);
    }
}
