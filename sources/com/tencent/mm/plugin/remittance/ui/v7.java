package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class v7 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ RemittanceResultNewUI f148681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(RemittanceResultNewUI remittanceResultNewUI) {
        super(false);
        this.f148681d = remittanceResultNewUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int[] iArr = RemittanceResultNewUI.B;
        this.f148681d.P6();
    }
}
