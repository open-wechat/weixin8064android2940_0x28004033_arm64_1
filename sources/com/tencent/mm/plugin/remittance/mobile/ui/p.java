package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.yb6;

/* loaded from: classes10.dex */
public class p extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yb6 f147393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147394b;

    public p(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI, yb6 yb6Var) {
        this.f147394b = mobileRemitHistoryRecodUI;
        this.f147393a = yb6Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "wxname_chg_win dialog click jumpItem.action:continue", null);
        al3.b.a(this.f147394b.getContext(), this.f147393a);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "wxname_chg_win dialog click jumpItem.action:exit", null);
        this.f147394b.L6();
    }
}
