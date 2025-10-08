package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import io.flutter.embedding.engine.renderer.SwapRenderSurface;

/* loaded from: classes12.dex */
public class SwapTextureViewRenderSurface extends TextureView implements SwapRenderSurface, TextureView.SurfaceTextureListener {
    private static final String TAG = "SwapTextureViewRenderSurface";
    private SwapSurfaceController controller;
    private Runnable nextSurfaceUpdateCallback;
    private Surface textureSurface;

    public SwapTextureViewRenderSurface(Context context) {
        super(context);
        this.nextSurfaceUpdateCallback = null;
    }

    @Override // io.flutter.embedding.engine.renderer.SwapRenderSurface
    public void attachToFlutterView(FlutterView flutterView) {
        this.controller = new SwapSurfaceController(flutterView, this);
        flutterView.addView(this, new ViewGroup.LayoutParams(1, 1));
        setSurfaceTextureListener(this);
    }

    @Override // io.flutter.embedding.engine.renderer.SwapRenderSurface
    public void onNextSurfaceUpdate(Runnable runnable) {
        this.nextSurfaceUpdateCallback = runnable;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        Surface surface = new Surface(surfaceTexture);
        this.textureSurface = surface;
        this.controller.surfaceAvailable(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.controller.surfaceDestroyed();
        this.textureSurface.release();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.controller.surfaceSizeChanged(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Runnable runnable = this.nextSurfaceUpdateCallback;
        if (runnable != null) {
            runnable.run();
            this.nextSurfaceUpdateCallback = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.SwapRenderSurface
    public void resumeSurface() {
        this.controller.resumeSurface();
    }

    @Override // io.flutter.embedding.engine.renderer.SwapRenderSurface
    public void swapSurface() {
        this.controller.swapSurface();
    }

    public SwapTextureViewRenderSurface(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.nextSurfaceUpdateCallback = null;
    }

    public SwapTextureViewRenderSurface(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.nextSurfaceUpdateCallback = null;
    }
}
