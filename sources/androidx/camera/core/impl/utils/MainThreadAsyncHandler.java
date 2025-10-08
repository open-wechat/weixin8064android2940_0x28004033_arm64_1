package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import c4.k;

/* loaded from: classes11.dex */
public final class MainThreadAsyncHandler {
    private static volatile Handler sHandler;

    private MainThreadAsyncHandler() {
    }

    public static Handler getInstance() {
        if (sHandler != null) {
            return sHandler;
        }
        synchronized (MainThreadAsyncHandler.class) {
            if (sHandler == null) {
                sHandler = k.a(Looper.getMainLooper());
            }
        }
        return sHandler;
    }
}
