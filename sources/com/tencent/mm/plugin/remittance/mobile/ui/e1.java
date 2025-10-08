package com.tencent.mm.plugin.remittance.mobile.ui;

/* loaded from: classes10.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147355d;

    public e1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147355d = mobileRemittanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MobileRemittanceUI mobileRemittanceUI = this.f147355d;
        if (mobileRemittanceUI.f147314p0 == 2 && mobileRemittanceUI.isHandleAutoShowNormalStWcKb()) {
            mobileRemittanceUI.showNormalStWcKb();
        }
    }
}
