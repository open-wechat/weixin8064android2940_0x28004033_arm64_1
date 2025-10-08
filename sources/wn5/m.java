package wn5;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes6.dex */
public final class m implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        throw new AssertionError("No threads allowed.");
    }
}
