package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f1 extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147358a;

    public f1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147358a = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "checkNameResp.jump_win dialog click jumpItem.action:continue", null);
        int i16 = MobileRemittanceUI.f147303l1;
        this.f147358a.O6(true, true);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "checkNameResp.jump_win dialog click jumpItem.action:exit", null);
        this.f147358a.L6();
    }
}
