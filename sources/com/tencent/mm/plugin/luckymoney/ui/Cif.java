package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.view.MMPAGView;

/* renamed from: com.tencent.mm.plugin.luckymoney.ui.if */
/* loaded from: classes10.dex */
public class Cif implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138406d;

    public Cif(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138406d = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138406d;
        MMPAGView mMPAGView2 = luckyMoneyNewYearReceiveUIV2.T;
        if (mMPAGView2 != null) {
            mMPAGView2.post(new kf(luckyMoneyNewYearReceiveUIV2, "loop"));
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
