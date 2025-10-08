package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.yb6;

/* loaded from: classes10.dex */
public class q extends al3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yb6 f147397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147398b;

    public q(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI, yb6 yb6Var) {
        this.f147398b = mobileRemitHistoryRecodUI;
        this.f147397a = yb6Var;
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void c(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "jump_win dialog click jumpItem.action:continue", null);
        al3.b.a(this.f147398b.getContext(), this.f147397a);
    }

    @Override // com.tencent.mm.wallet_core.model.e0
    public void f(Object obj) {
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "jump_win dialog click jumpItem.action:exit", null);
        this.f147398b.L6();
    }
}
