package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class r0 extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f147402a;

    public r0(s0 s0Var) {
        this.f147402a = s0Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "notice click jumpItem.action:continue", null);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "notice click jumpItem.action:exit", null);
        this.f147402a.f147408e.L6();
    }
}
