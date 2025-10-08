package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes7.dex */
public class k7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f163152d;

    /* renamed from: e */
    public final /* synthetic */ TeenModeVerifyPwdUI f163153e;

    public k7(TeenModeVerifyPwdUI teenModeVerifyPwdUI, int i16) {
        this.f163153e = teenModeVerifyPwdUI;
        this.f163152d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        TeenModeVerifyPwdUI teenModeVerifyPwdUI = this.f163153e;
        Integer numValueOf = Integer.valueOf(teenModeVerifyPwdUI.f163015n.getHeight());
        int i16 = this.f163152d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VerifyPwdUI", "inputContainer.height: %d, screenHeight: %d", numValueOf, Integer.valueOf(i16));
        if (teenModeVerifyPwdUI.f163015n.getHeight() > i16) {
            teenModeVerifyPwdUI.f163014m.scrollBy(0, teenModeVerifyPwdUI.f163015n.getHeight() - i16);
        }
    }
}
