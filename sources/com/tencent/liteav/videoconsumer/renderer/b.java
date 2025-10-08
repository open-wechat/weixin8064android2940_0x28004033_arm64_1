package com.tencent.liteav.videoconsumer.renderer;

import android.view.Surface;

/* loaded from: classes13.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a f28472a;

    /* renamed from: b, reason: collision with root package name */
    private final Surface f28473b;

    private b(a aVar, Surface surface) {
        this.f28472a = aVar;
        this.f28473b = surface;
    }

    public static Runnable a(a aVar, Surface surface) {
        return new b(aVar, surface);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.f28472a, this.f28473b);
    }
}
