package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fLargeMoneyUI f148599d;

    public q6(RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI) {
        this.f148599d = remittanceF2fLargeMoneyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI = this.f148599d;
        remittanceF2fLargeMoneyUI.f148108r = remittanceF2fLargeMoneyUI.f148103m.getWidth();
        remittanceF2fLargeMoneyUI.f148105o.setVisibility(8);
        int i16 = remittanceF2fLargeMoneyUI.f148108r;
    }
}
