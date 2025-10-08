package com.tencent.mm.plugin.aa.ui;

/* loaded from: classes10.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AARemittanceUI f68496d;

    public j0(AARemittanceUI aARemittanceUI) {
        this.f68496d = aARemittanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AARemittanceUI aARemittanceUI = this.f68496d;
        if (aARemittanceUI.f68273J == 2 && aARemittanceUI.isHandleAutoShowNormalStWcKb()) {
            aARemittanceUI.showNormalStWcKb();
        }
    }
}
