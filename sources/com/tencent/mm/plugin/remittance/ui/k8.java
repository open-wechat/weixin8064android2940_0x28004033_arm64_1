package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.R;
import wq4.hv;

/* loaded from: classes4.dex */
public class k8 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.j f148472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceUI f148473b;

    public k8(RemittanceUI remittanceUI, com.tencent.mm.plugin.remittance.model.j jVar) {
        this.f148473b = remittanceUI;
        this.f148472a = jVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.plugin.remittance.model.j jVar = this.f148472a;
        hv hvVar = jVar.f147551r;
        RemittanceUI remittanceUI = this.f148473b;
        if (hvVar == null || com.tencent.mm.sdk.platformtools.x8.K0(hvVar.f401082i)) {
            remittanceUI.C1 = remittanceUI.getString(R.string.k2x);
        } else {
            remittanceUI.C1 = jVar.f147551r.f401082i;
        }
        remittanceUI.a7();
        hv hvVar2 = jVar.f147551r;
        if (hvVar2 == null || hvVar2.f401077d != 268492929) {
            return;
        }
        remittanceUI.g7(remittanceUI, hvVar2.f401078e, false);
    }
}
