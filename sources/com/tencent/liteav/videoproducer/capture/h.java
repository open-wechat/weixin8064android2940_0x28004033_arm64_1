package com.tencent.liteav.videoproducer.capture;

import android.view.Surface;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final VirtualDisplayManager f28615a;

    /* renamed from: b, reason: collision with root package name */
    private final Surface f28616b;

    private h(VirtualDisplayManager virtualDisplayManager, Surface surface) {
        this.f28615a = virtualDisplayManager;
        this.f28616b = surface;
    }

    public static Runnable a(VirtualDisplayManager virtualDisplayManager, Surface surface) {
        return new h(virtualDisplayManager, surface);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        VirtualDisplayManager.a(this.f28615a, this.f28616b);
    }
}
