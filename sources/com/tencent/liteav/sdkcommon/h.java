package com.tencent.liteav.sdkcommon;

import android.widget.ScrollView;

/* loaded from: classes14.dex */
final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final g f28091a;

    private h(g gVar) {
        this.f28091a = gVar;
    }

    public static Runnable a(g gVar) {
        return new h(gVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView = this.f28091a.f28080k;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }
}
