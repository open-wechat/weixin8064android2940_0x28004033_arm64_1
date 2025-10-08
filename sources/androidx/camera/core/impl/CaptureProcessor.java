package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.utils.futures.Futures;
import ma.a;

/* loaded from: classes13.dex */
public interface CaptureProcessor {
    default void close() {
    }

    default a getCloseFuture() {
        return Futures.immediateFuture(null);
    }

    void onOutputSurface(Surface surface, int i16);

    void onResolutionUpdate(Size size);

    void process(ImageProxyBundle imageProxyBundle);
}
