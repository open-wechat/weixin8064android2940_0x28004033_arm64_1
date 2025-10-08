package com.tencent.mm.plugin.remittance.ui;

import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class r6 implements z95.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fLargeMoneyUI f148619a;

    public r6(RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI) {
        this.f148619a = remittanceF2fLargeMoneyUI;
    }

    @Override // z95.k0
    public void a(CharSequence charSequence) {
        RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI = this.f148619a;
        int i16 = remittanceF2fLargeMoneyUI.f148107q;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fLargeMoneyUI", "mAmountRemindBit == 0", null);
            remittanceF2fLargeMoneyUI.f148105o.setVisibility(8);
            return;
        }
        long jLongValue = new Double(com.tencent.mm.sdk.platformtools.x8.F(charSequence.toString(), 0.0d)).longValue();
        int i17 = 0;
        int i18 = 0;
        while (jLongValue != 0) {
            int i19 = (int) (jLongValue % 10);
            jLongValue /= 10;
            i17++;
            i18 = i19;
        }
        if (i17 < remittanceF2fLargeMoneyUI.f148107q) {
            remittanceF2fLargeMoneyUI.f148105o.setVisibility(8);
            return;
        }
        int iK = remittanceF2fLargeMoneyUI.f148101h.k(charSequence, remittanceF2fLargeMoneyUI.f148108r, i18) + remittanceF2fLargeMoneyUI.f148101h.getLeft();
        if (iK == 0) {
            remittanceF2fLargeMoneyUI.f148105o.setVisibility(8);
            return;
        }
        remittanceF2fLargeMoneyUI.f148105o.setVisibility(0);
        remittanceF2fLargeMoneyUI.f148104n.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceF2fLargeMoneyUI.f148103m.getLayoutParams();
        layoutParams.leftMargin = iK;
        remittanceF2fLargeMoneyUI.f148103m.setLayoutParams(layoutParams);
    }
}
