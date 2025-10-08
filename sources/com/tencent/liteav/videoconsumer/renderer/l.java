package com.tencent.liteav.videoconsumer.renderer;

import android.view.TextureView;

/* loaded from: classes13.dex */
final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final j f28511a;

    /* renamed from: b, reason: collision with root package name */
    private final TextureView f28512b;

    private l(j jVar, TextureView textureView) {
        this.f28511a = jVar;
        this.f28512b = textureView;
    }

    public static Runnable a(j jVar, TextureView textureView) {
        return new l(jVar, textureView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28511a.a(this.f28512b);
    }
}
