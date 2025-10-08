package com.tencent.mm.plugin.remittance.mobile.ui;

/* loaded from: classes10.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147348d;

    public c1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147348d = mobileRemittanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MobileRemittanceUI mobileRemittanceUI = this.f147348d;
        mobileRemittanceUI.f147319u = mobileRemittanceUI.G.getWidth();
        mobileRemittanceUI.I.setVisibility(8);
        int i16 = mobileRemittanceUI.f147319u;
    }
}
