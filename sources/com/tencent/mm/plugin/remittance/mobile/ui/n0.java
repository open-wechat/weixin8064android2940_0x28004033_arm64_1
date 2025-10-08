package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.yb6;

/* loaded from: classes10.dex */
public class n0 extends al3.a {

    /* renamed from: a */
    public final /* synthetic */ yb6 f147386a;

    /* renamed from: b */
    public final /* synthetic */ MobileRemitNumberInputUI f147387b;

    public n0(MobileRemitNumberInputUI mobileRemitNumberInputUI, yb6 yb6Var) {
        this.f147387b = mobileRemitNumberInputUI;
        this.f147386a = yb6Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "wxname_chg_win dialog click jumpItem.action:continue", null);
        al3.b.a(this.f147387b.getContext(), this.f147386a);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "wxname_chg_win dialog click jumpItem.action:exit", null);
        this.f147387b.L6();
    }
}
