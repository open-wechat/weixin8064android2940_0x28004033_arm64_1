package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i1 extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147370a;

    public i1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147370a = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder jump_win dialog click action:continue", null);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder jump_win dialog click action:exit", null);
        this.f147370a.L6();
    }
}
