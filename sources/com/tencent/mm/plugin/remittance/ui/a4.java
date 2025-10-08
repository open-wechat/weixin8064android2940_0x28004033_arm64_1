package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148311d;

    public a4(RemittanceDetailUI remittanceDetailUI) {
        this.f148311d = remittanceDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f148311d.f148034e.sendAccessibilityEvent(128);
    }
}
