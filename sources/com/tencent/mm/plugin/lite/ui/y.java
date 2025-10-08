package com.tencent.mm.plugin.lite.ui;

/* loaded from: classes10.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135839d;

    public y(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        this.f135839d = wxaHalfScreenLiteAppView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = this.f135839d;
        wxaHalfScreenLiteAppView.l(false);
        ScrollableFrameLayout scrollContentView = wxaHalfScreenLiteAppView.getScrollContentView();
        if (scrollContentView != null) {
            scrollContentView.g();
        }
    }
}
