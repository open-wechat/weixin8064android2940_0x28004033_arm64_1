package com.tencent.mm.plugin.finder.webview;

import android.os.Looper;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f128714d;

    public p(di5.a aVar) {
        this.f128714d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.myQueue().addIdleHandler(new o(this.f128714d));
    }
}
