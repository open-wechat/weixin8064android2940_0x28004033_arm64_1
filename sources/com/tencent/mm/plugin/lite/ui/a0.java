package com.tencent.mm.plugin.lite.ui;

/* loaded from: classes10.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135731d;

    public a0(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        this.f135731d = wxaHalfScreenLiteAppView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = this.f135731d;
        wxaHalfScreenLiteAppView.l(false);
        ScrollableFrameLayout scrollContentView = wxaHalfScreenLiteAppView.getScrollContentView();
        if (scrollContentView != null) {
            scrollContentView.i();
        }
    }
}
