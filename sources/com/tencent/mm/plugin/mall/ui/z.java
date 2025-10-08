package com.tencent.mm.plugin.mall.ui;

/* loaded from: classes10.dex */
public class z implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallIndexBaseUI f139741a;

    public z(MallIndexBaseUI mallIndexBaseUI) {
        this.f139741a = mallIndexBaseUI;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        MallIndexBaseUI mallIndexBaseUI = this.f139741a;
        if (i17 != 0) {
            if (i17 != 1) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11458, 3);
            mq4.z.j(mallIndexBaseUI, 2);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11458, 2);
        if (nt0.w1.J()) {
            com.tencent.mm.wallet_core.a.k(mallIndexBaseUI.getContext(), "wallet_payu", "PayURemittanceProcess", null, null);
        } else {
            com.tencent.mm.wallet_core.a.k(mallIndexBaseUI.getContext(), "remittance", "RemittanceProcess", null, null);
        }
    }
}
