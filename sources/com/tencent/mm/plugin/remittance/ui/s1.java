package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes8.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBusiResultUI f148632d;

    public s1(RemittanceBusiResultUI remittanceBusiResultUI) {
        this.f148632d = remittanceBusiResultUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemittanceBusiResultUI remittanceBusiResultUI = this.f148632d;
        if (remittanceBusiResultUI.G == 65) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "mPayScene == WalletConstantsProtocal.MMPAY_PAY_SCENE_PERSONAL_PAYMENT_PROCESS,do not doNetSceneBusiF2fSucpage", null);
            return;
        }
        int i16 = remittanceBusiResultUI.P + 1;
        remittanceBusiResultUI.P = i16;
        remittanceBusiResultUI.doSceneProgress(new com.tencent.mm.plugin.remittance.model.r(remittanceBusiResultUI.V, remittanceBusiResultUI.H, remittanceBusiResultUI.N.f416193d, i16 - 1, System.currentTimeMillis()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "retryFetchData() mRetryTime:%s mBusiF2FFaultConfig.succpage_retry_waiting_ms", Integer.valueOf(remittanceBusiResultUI.P), Integer.valueOf(remittanceBusiResultUI.N.f416196g));
        if (remittanceBusiResultUI.N.f416195f <= remittanceBusiResultUI.P) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.i(remittanceBusiResultUI.U, r1.f416196g);
    }
}
