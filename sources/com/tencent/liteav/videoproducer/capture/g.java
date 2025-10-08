package com.tencent.liteav.videoproducer.capture;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.liteav.videoproducer.capture.VirtualDisplayManager;

/* loaded from: classes13.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final VirtualDisplayManager f28609a;

    /* renamed from: b, reason: collision with root package name */
    private final Surface f28610b;

    /* renamed from: c, reason: collision with root package name */
    private final int f28611c;

    /* renamed from: d, reason: collision with root package name */
    private final int f28612d;

    /* renamed from: e, reason: collision with root package name */
    private final MediaProjection f28613e;

    /* renamed from: f, reason: collision with root package name */
    private final VirtualDisplayManager.VirtualDisplayListener f28614f;

    private g(VirtualDisplayManager virtualDisplayManager, Surface surface, int i16, int i17, MediaProjection mediaProjection, VirtualDisplayManager.VirtualDisplayListener virtualDisplayListener) {
        this.f28609a = virtualDisplayManager;
        this.f28610b = surface;
        this.f28611c = i16;
        this.f28612d = i17;
        this.f28613e = mediaProjection;
        this.f28614f = virtualDisplayListener;
    }

    public static Runnable a(VirtualDisplayManager virtualDisplayManager, Surface surface, int i16, int i17, MediaProjection mediaProjection, VirtualDisplayManager.VirtualDisplayListener virtualDisplayListener) {
        return new g(virtualDisplayManager, surface, i16, i17, mediaProjection, virtualDisplayListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VirtualDisplayManager.a(this.f28609a, this.f28610b, this.f28611c, this.f28612d, this.f28613e, this.f28614f);
    }
}
