package io.flutter.plugin.platform;

import android.view.Surface;

/* loaded from: classes12.dex */
public interface PlatformViewRenderTarget {
    int getHeight();

    long getId();

    Surface getSurface();

    int getWidth();

    boolean isReleased();

    void release();

    void resize(int i16, int i17);

    default void scheduleFrame() {
    }
}
