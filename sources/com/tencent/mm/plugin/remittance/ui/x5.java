package com.tencent.mm.plugin.remittance.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class x5 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148708a;

    public x5(RemittanceDetailUI remittanceDetailUI) {
        this.f148708a = remittanceDetailUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        if (kt3Var.f403434e == 1) {
            this.f148708a.finish();
        }
    }
}
