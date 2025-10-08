package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class y0 implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148714a;

    public y0(RemittanceBaseUI remittanceBaseUI) {
        this.f148714a = remittanceBaseUI;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.z
    public void onCancel() {
        RemittanceBaseUI remittanceBaseUI = this.f148714a;
        remittanceBaseUI.getClass();
        remittanceBaseUI.showNormalStWcKb();
    }

    @Override // com.tencent.mm.plugin.remittance.ui.z
    public void onINputName(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "onDialogClick  %s", str);
        RemittanceBaseUI remittanceBaseUI = this.f148714a;
        remittanceBaseUI.getClass();
        if (remittanceBaseUI.f147821o == 33) {
            remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, remittanceBaseUI.N, "", null);
        } else {
            remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, null, "", null);
        }
    }
}
