package com.tencent.liteav.videoconsumer.renderer;

import android.view.TextureView;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
final /* synthetic */ class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final j f28508a;

    /* renamed from: b, reason: collision with root package name */
    private final TXCloudVideoView f28509b;

    /* renamed from: c, reason: collision with root package name */
    private final TextureView f28510c;

    private k(j jVar, TXCloudVideoView tXCloudVideoView, TextureView textureView) {
        this.f28508a = jVar;
        this.f28509b = tXCloudVideoView;
        this.f28510c = textureView;
    }

    public static Runnable a(j jVar, TXCloudVideoView tXCloudVideoView, TextureView textureView) {
        return new k(jVar, tXCloudVideoView, textureView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.a(this.f28508a, this.f28509b, this.f28510c);
    }
}
