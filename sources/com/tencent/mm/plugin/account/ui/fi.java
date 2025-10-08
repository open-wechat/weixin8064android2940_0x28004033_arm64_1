package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class fi implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VerifyPwdUI f69542d;

    public fi(VerifyPwdUI verifyPwdUI) {
        this.f69542d = verifyPwdUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        VerifyPwdUI verifyPwdUI = this.f69542d;
        verifyPwdUI.hideVKB();
        verifyPwdUI.finish();
    }
}
