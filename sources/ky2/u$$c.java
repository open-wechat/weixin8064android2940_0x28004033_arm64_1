package ky2;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes6.dex */
public final /* synthetic */ class u$$c implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "tinker-suicide-sync-check");
    }
}
