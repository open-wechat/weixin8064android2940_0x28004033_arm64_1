package com.tencent.mm.ui;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes9.dex */
public final class cd implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        return new Thread(new bd(runnable), "MMLayoutPrefetcher");
    }
}
