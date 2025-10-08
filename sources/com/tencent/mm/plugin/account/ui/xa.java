package com.tencent.mm.plugin.account.ui;

/* loaded from: classes13.dex */
public class xa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69951d;

    public xa(MobileInputUI mobileInputUI) {
        this.f69951d = mobileInputUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = MobileInputUI.T;
        MobileInputUI mobileInputUI = this.f69951d;
        mobileInputUI.hideVKB();
        mobileInputUI.f69178J.b(gb.GoNext);
    }
}
