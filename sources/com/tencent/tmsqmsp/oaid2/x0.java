package com.tencent.tmsqmsp.oaid2;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes6.dex */
public final class x0 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "oaid2-thread");
    }
}
