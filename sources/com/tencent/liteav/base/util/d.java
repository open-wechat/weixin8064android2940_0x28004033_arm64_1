package com.tencent.liteav.base.util;

import android.os.MessageQueue;

/* loaded from: classes13.dex */
final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final CustomHandler f27963a;

    /* renamed from: b, reason: collision with root package name */
    private final MessageQueue.IdleHandler f27964b;

    private d(CustomHandler customHandler, MessageQueue.IdleHandler idleHandler) {
        this.f27963a = customHandler;
        this.f27964b = idleHandler;
    }

    public static Runnable a(CustomHandler customHandler, MessageQueue.IdleHandler idleHandler) {
        return new d(customHandler, idleHandler);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomHandler.lambda$quitLooper$3(this.f27963a, this.f27964b);
    }
}
