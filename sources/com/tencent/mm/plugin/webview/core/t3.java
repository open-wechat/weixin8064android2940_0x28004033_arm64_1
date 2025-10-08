package com.tencent.mm.plugin.webview.core;

import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class t3 implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollView f171955a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMWebView f171956b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f171957c;

    public t3(ScrollView scrollView, MMWebView mMWebView, float f16) {
        this.f171955a = scrollView;
        this.f171956b = mMWebView;
        this.f171957c = f16;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ScrollView scrollView = this.f171955a;
        int scrollX = scrollView.getScrollX();
        int scrollY = scrollView.getScrollY() + 2;
        MMWebView mMWebView = this.f171956b;
        if (mMWebView.isXWalkKernel()) {
            mMWebView.evaluateJavascript(x8.z1("window.document.scrollingElement.scrollTop = %d;", Integer.valueOf((int) (scrollY / this.f171957c))), null);
        } else {
            mMWebView.getView().scrollTo(scrollX, scrollY);
        }
    }
}
