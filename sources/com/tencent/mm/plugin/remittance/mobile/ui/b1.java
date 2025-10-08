package com.tencent.mm.plugin.remittance.mobile.ui;

/* loaded from: classes10.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147335d;

    public b1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147335d = mobileRemittanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f147335d.F.getContentEt().requestFocus();
    }
}
