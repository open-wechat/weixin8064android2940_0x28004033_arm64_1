package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class ei implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f69512d;

    /* renamed from: e */
    public final /* synthetic */ VerifyPwdUI f69513e;

    public ei(VerifyPwdUI verifyPwdUI, int i16) {
        this.f69513e = verifyPwdUI;
        this.f69512d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        VerifyPwdUI verifyPwdUI = this.f69513e;
        Integer numValueOf = Integer.valueOf(verifyPwdUI.f69372m.getHeight());
        int i16 = this.f69512d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VerifyPwdUI", "inputContainer.height: %d, screenHeight: %d", numValueOf, Integer.valueOf(i16));
        if (verifyPwdUI.f69372m.getHeight() > i16) {
            verifyPwdUI.f69371i.scrollBy(0, verifyPwdUI.f69372m.getHeight() - i16);
        }
    }
}
