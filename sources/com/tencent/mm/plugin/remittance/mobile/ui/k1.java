package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.gc6;

/* loaded from: classes10.dex */
public class k1 extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gc6 f147377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147378b;

    public k1(MobileRemittanceUI mobileRemittanceUI, gc6 gc6Var) {
        this.f147378b = mobileRemittanceUI;
        this.f147377a = gc6Var;
    }

    @Override // al3.a, com.tencent.mm.wallet_core.model.e0
    public void a(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "dialog click action:continue", null);
        String str = this.f147377a.f399808p;
        int i16 = MobileRemittanceUI.f147303l1;
        this.f147378b.P6(8, str);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "dialog click action:continue", null);
        int i16 = MobileRemittanceUI.f147303l1;
        this.f147378b.S6((String) obj);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "dialog click action:exit", null);
        this.f147378b.L6();
    }
}
