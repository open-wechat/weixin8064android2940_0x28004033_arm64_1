package com.tencent.liteav.videoproducer.capture;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final VirtualDisplayManager f28608a;

    private f(VirtualDisplayManager virtualDisplayManager) {
        this.f28608a = virtualDisplayManager;
    }

    public static Runnable a(VirtualDisplayManager virtualDisplayManager) {
        return new f(virtualDisplayManager);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f28608a.a(false);
    }
}
