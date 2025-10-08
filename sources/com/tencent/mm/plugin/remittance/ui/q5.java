package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class q5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148598d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        super(false);
        this.f148598d = o3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f148598d.z();
    }
}
