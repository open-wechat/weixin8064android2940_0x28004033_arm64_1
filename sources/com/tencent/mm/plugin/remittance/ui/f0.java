package com.tencent.mm.plugin.remittance.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class f0 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.wallet_core.utils.k0 f148388a;

    /* renamed from: b */
    public final /* synthetic */ RemittanceAdapterUI f148389b;

    public f0(RemittanceAdapterUI remittanceAdapterUI, com.tencent.mm.plugin.wallet_core.utils.k0 k0Var) {
        this.f148389b = remittanceAdapterUI;
        this.f148388a = k0Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        if (i16 == 0 || i16 == 1) {
            this.f148389b.finish();
        } else if (i16 == 3 || i16 == 4) {
            this.f148388a.f170877a = true;
        }
    }
}
