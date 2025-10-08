package com.tencent.mm.plugin.remittance.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class e0 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.r0 f148368a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.wallet_core.utils.k0 f148369b;

    /* renamed from: c */
    public final /* synthetic */ RemittanceAdapterUI f148370c;

    public e0(RemittanceAdapterUI remittanceAdapterUI, com.tencent.mm.plugin.remittance.model.r0 r0Var, com.tencent.mm.plugin.wallet_core.utils.k0 k0Var) {
        this.f148370c = remittanceAdapterUI;
        this.f148368a = r0Var;
        this.f148369b = k0Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        if (kt3Var.f403434e != 2) {
            this.f148369b.f170877a = true;
        } else {
            int i16 = RemittanceAdapterUI.f147797v;
            this.f148370c.L6(this.f148368a);
        }
    }
}
