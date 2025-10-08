package com.tencent.mm.plugin.address.ui;

/* loaded from: classes.dex */
public final class k2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70199d;

    public k2(WalletAddAddressUI walletAddAddressUI) {
        this.f70199d = walletAddAddressUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WalletAddAddressUI walletAddAddressUI = this.f70199d;
        MMScrollView mMScrollView = walletAddAddressUI.f70102o;
        if (mMScrollView == null) {
            kotlin.jvm.internal.o.o("addrContainerSV");
            throw null;
        }
        int height = mMScrollView.getChildAt(0).getHeight();
        MMScrollView mMScrollView2 = walletAddAddressUI.f70102o;
        if (mMScrollView2 == null) {
            kotlin.jvm.internal.o.o("addrContainerSV");
            throw null;
        }
        int iMax = Math.max(0, height - mMScrollView2.getHeight());
        MMScrollView mMScrollView3 = walletAddAddressUI.f70102o;
        if (mMScrollView3 != null) {
            mMScrollView3.smoothScrollTo(0, iMax);
        } else {
            kotlin.jvm.internal.o.o("addrContainerSV");
            throw null;
        }
    }
}
