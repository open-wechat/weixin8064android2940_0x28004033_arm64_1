package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes8.dex */
public class f0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ QrRewardSelectMoneyUI f90882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(QrRewardSelectMoneyUI qrRewardSelectMoneyUI) {
        super(false);
        this.f90882d = qrRewardSelectMoneyUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        QrRewardSelectMoneyUI.L6(this.f90882d, 0, 2);
    }
}
