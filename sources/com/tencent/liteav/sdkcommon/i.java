package com.tencent.liteav.sdkcommon;

import android.widget.ScrollView;

/* loaded from: classes14.dex */
final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final g f28092a;

    private i(g gVar) {
        this.f28092a = gVar;
    }

    public static Runnable a(g gVar) {
        return new i(gVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView = this.f28092a.f28080k;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }
}
