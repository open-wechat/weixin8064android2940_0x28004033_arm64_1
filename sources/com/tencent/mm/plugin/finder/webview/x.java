package com.tencent.mm.plugin.finder.webview;

/* loaded from: classes6.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128739d;

    public x(FinderWebViewHelper finderWebViewHelper) {
        this.f128739d = finderWebViewHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f128739d.onError();
    }
}
