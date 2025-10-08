package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class k0 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148462a;

    public k0(RemittanceBaseUI remittanceBaseUI) {
        this.f148462a = remittanceBaseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        RemittanceBaseUI remittanceBaseUI = this.f148462a;
        if (z16) {
            remittanceBaseUI.scrollToFormEditPosAfterShowTenPay(remittanceBaseUI.C, remittanceBaseUI.f147827r, 30);
        } else {
            remittanceBaseUI.C.scrollTo(0, 0);
        }
    }
}
