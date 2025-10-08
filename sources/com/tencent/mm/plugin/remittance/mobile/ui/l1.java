package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class l1 extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147381a;

    public l1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147381a = mobileRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "dialog click action:continue", null);
        int i16 = MobileRemittanceUI.f147303l1;
        this.f147381a.S6((String) obj);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "dialog click action:exit", null);
        this.f147381a.L6();
    }
}
