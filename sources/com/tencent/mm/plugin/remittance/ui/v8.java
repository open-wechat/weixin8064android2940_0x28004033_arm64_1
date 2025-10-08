package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class v8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletMerchantPayUI f148682d;

    public v8(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148682d = walletMerchantPayUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "delay finish", null);
        this.f148682d.finish();
    }
}
