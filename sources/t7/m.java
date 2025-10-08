package t7;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes8.dex */
public class m implements ThreadFactory {
    public m(o oVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "native_image_decode_net");
    }
}
