package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class h0 extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f147365a;

    public h0(i0 i0Var) {
        this.f147365a = i0Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "notice click jumpItem.action:continue", null);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "notice click jumpItem.action:exit", null);
        this.f147365a.f147369d.L6();
    }
}
