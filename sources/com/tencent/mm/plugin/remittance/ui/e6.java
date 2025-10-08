package com.tencent.mm.plugin.remittance.ui;

import wq4.et;

/* loaded from: classes8.dex */
public class e6 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.v f148383a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fDynamicCodeUI f148384b;

    public e6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI, com.tencent.mm.plugin.remittance.model.v vVar) {
        this.f148384b = remittanceF2fDynamicCodeUI;
        this.f148383a = vVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        et etVar = this.f148383a.f147725r;
        String str2 = etVar.f398493g;
        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = this.f148384b;
        remittanceF2fDynamicCodeUI.f148091t = str2;
        int i19 = etVar.f398495i;
        if (i19 != 0) {
            i18 = 1;
            if (i19 != 1) {
                i18 = 2;
                if (i19 != 2) {
                    i18 = 3;
                }
            }
        } else {
            i18 = 0;
        }
        remittanceF2fDynamicCodeUI.f148092u = i18;
        remittanceF2fDynamicCodeUI.f148093v = etVar.f398492f;
        remittanceF2fDynamicCodeUI.f148094w = etVar.f398494h;
        RemittanceF2fDynamicCodeUI.L6(remittanceF2fDynamicCodeUI);
    }
}
