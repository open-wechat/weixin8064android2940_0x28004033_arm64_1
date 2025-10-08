package t7;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes8.dex */
public class n implements ThreadFactory {
    public n(o oVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "native_image_decode_local");
    }
}
