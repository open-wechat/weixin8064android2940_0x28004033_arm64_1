package io.flutter.embedding.engine.renderer;

import android.view.Surface;

/* loaded from: classes12.dex */
public interface RenderSurface {
    void attachToRenderer(FlutterRenderer flutterRenderer);

    void detachFromRenderer();

    FlutterRenderer getAttachedRenderer();

    Surface getRenderSurface();

    boolean isAvailableForRendering();

    void markSurfaceIsSwapOut(boolean z16);

    void onRenderSurfaceNextUpdate(Runnable runnable);

    void pause();

    void resume();
}
