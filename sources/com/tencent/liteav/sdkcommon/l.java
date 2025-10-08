package com.tencent.liteav.sdkcommon;

import android.widget.ScrollView;

/* loaded from: classes14.dex */
final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final g f28096a;

    private l(g gVar) {
        this.f28096a = gVar;
    }

    public static Runnable a(g gVar) {
        return new l(gVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView = this.f28096a.f28080k;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }
}
