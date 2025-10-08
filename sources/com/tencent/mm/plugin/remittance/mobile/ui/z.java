package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.yb6;

/* loaded from: classes10.dex */
public class z extends al3.a {

    /* renamed from: a */
    public final /* synthetic */ yb6 f147440a;

    /* renamed from: b */
    public final /* synthetic */ MobileRemitNumberInputUI f147441b;

    public z(MobileRemitNumberInputUI mobileRemitNumberInputUI, yb6 yb6Var) {
        this.f147441b = mobileRemitNumberInputUI;
        this.f147440a = yb6Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "jump_win dialog click jumpItem.action:continue", null);
        al3.b.a(this.f147441b.getContext(), this.f147440a);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "jump_win dialog click jumpItem.action:exit", null);
        this.f147441b.L6();
    }
}
