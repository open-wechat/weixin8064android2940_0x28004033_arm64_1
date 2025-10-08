package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class th extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138841d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2, boolean z16, long j16) {
        super(z16, j16);
        this.f138841d = luckyMoneyNewYearSendUIV2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138841d;
        boolean zIsChecked = luckyMoneyNewYearSendUIV2.Z.isChecked();
        h23.f fVar = h23.f.f258479a;
        if (zIsChecked) {
            luckyMoneyNewYearSendUIV2.Z.setChecked(false);
            com.tencent.mm.plugin.luckymoney.model.r4.l(luckyMoneyNewYearSendUIV2.S, 8, 300);
            fVar.b(luckyMoneyNewYearSendUIV2.f137737i2, luckyMoneyNewYearSendUIV2.f137738j2, 1, luckyMoneyNewYearSendUIV2.f137751p2, 0);
        } else {
            luckyMoneyNewYearSendUIV2.Z.setChecked(true);
            com.tencent.mm.plugin.luckymoney.model.r4.l(luckyMoneyNewYearSendUIV2.S, 0, 300);
            fVar.b(luckyMoneyNewYearSendUIV2.f137737i2, luckyMoneyNewYearSendUIV2.f137738j2, 1, luckyMoneyNewYearSendUIV2.f137751p2, 1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "click checkBoxLayout, and after check is %s", Boolean.valueOf(luckyMoneyNewYearSendUIV2.Z.isChecked()));
    }
}
