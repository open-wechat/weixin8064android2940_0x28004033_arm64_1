package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class ac implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePrecheckLicenseUI f103933d;

    /* renamed from: e */
    public final /* synthetic */ String f103934e;

    public ac(FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI, String str) {
        this.f103933d = finderLivePrecheckLicenseUI;
        this.f103934e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMWebView mMWebView = this.f103933d.f103613s;
        if (mMWebView != null) {
            mMWebView.loadUrl(this.f103934e);
        }
    }
}
