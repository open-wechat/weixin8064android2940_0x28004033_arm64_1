package androidx.camera.core.impl.utils;

import android.os.Looper;
import f4.h;

/* loaded from: classes13.dex */
public final class Threads {
    private Threads() {
    }

    public static void checkBackgroundThread() {
        h.e(isBackgroundThread(), "In application's main thread");
    }

    public static void checkMainThread() {
        h.e(isMainThread(), "Not in application's main thread");
    }

    public static boolean isBackgroundThread() {
        return !isMainThread();
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
