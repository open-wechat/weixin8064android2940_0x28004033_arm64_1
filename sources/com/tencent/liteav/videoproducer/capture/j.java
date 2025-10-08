package com.tencent.liteav.videoproducer.capture;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
final /* synthetic */ class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final VirtualDisplayManager f28619a;

    private j(VirtualDisplayManager virtualDisplayManager) {
        this.f28619a = virtualDisplayManager;
    }

    public static Runnable a(VirtualDisplayManager virtualDisplayManager) {
        return new j(virtualDisplayManager);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        VirtualDisplayManager.c(this.f28619a);
    }
}
