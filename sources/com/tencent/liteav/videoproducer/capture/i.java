package com.tencent.liteav.videoproducer.capture;

import android.media.projection.MediaProjection;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final VirtualDisplayManager f28617a;

    /* renamed from: b, reason: collision with root package name */
    private final MediaProjection f28618b;

    private i(VirtualDisplayManager virtualDisplayManager, MediaProjection mediaProjection) {
        this.f28617a = virtualDisplayManager;
        this.f28618b = mediaProjection;
    }

    public static Runnable a(VirtualDisplayManager virtualDisplayManager, MediaProjection mediaProjection) {
        return new i(virtualDisplayManager, mediaProjection);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        VirtualDisplayManager.a(this.f28617a, this.f28618b);
    }
}
