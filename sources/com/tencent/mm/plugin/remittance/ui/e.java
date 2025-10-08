package com.tencent.mm.plugin.remittance.ui;

import wq4.gt;

/* loaded from: classes10.dex */
public class e implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ gt f148366a;

    /* renamed from: b */
    public final /* synthetic */ F2FAppBrandRemittanceUI f148367b;

    public e(F2FAppBrandRemittanceUI f2FAppBrandRemittanceUI, gt gtVar) {
        this.f148367b = f2FAppBrandRemittanceUI;
        this.f148366a = gtVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        F2FAppBrandRemittanceUI f2FAppBrandRemittanceUI = this.f148367b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "go to remittaneUI\uff0cappid\uff1a%s", f2FAppBrandRemittanceUI.f147769e);
        f2FAppBrandRemittanceUI.f147775n.alive();
        ee4.a aVar = new ee4.a();
        aVar.f220763a = f2FAppBrandRemittanceUI.f147769e;
        mq4.z.h(f2FAppBrandRemittanceUI.getContext(), 1, this.f148366a.f400264g, 56, aVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 2, f2FAppBrandRemittanceUI.f147769e, 0);
    }
}
