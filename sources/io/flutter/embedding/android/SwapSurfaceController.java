package io.flutter.embedding.android;

import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import io.flutter.Log;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.RenderSurface;
import io.flutter.embedding.engine.renderer.SwapRenderSurface;

/* loaded from: classes12.dex */
public class SwapSurfaceController {
    private static final String TAG = "SwapSurfaceController";
    private boolean firstTimeSwap;
    private FlutterView flutterView;
    private Surface surface;
    private SwapRenderSurface swapSurface;
    private View swapView;
    private boolean surfaceAvailable = false;
    private boolean swappingSurface = false;
    private boolean isInSwapSurface = false;
    private boolean isResumingSurface = false;
    boolean isFullScreenSize = false;

    /* JADX WARN: Multi-variable type inference failed */
    public SwapSurfaceController(FlutterView flutterView, SwapRenderSurface swapRenderSurface) {
        this.firstTimeSwap = false;
        this.flutterView = flutterView;
        this.swapSurface = swapRenderSurface;
        this.swapView = (View) swapRenderSurface;
        this.firstTimeSwap = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeSurface$2() {
        Log.i(TAG, "resumeSurface on onRenderSurfaceNextUpdate, isResumingSurface:" + this.isResumingSurface);
        if (this.isResumingSurface) {
            makeSmallSize();
        }
        this.isResumingSurface = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeSurface$3(RenderSurface renderSurface) {
        Log.i(TAG, "resumeSurface onNextFrameDisplayed");
        renderSurface.onRenderSurfaceNextUpdate(new Runnable() { // from class: io.flutter.embedding.android.SwapSurfaceController$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f271270d.lambda$resumeSurface$2();
            }
        });
        renderSurface.markSurfaceIsSwapOut(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$swapSurfaceAfterReachFullScreenSize$0() {
        Log.i(TAG, "swapSurface onNextSurfaceUpdate, hide current renderSurface, isResumingSurface:" + this.isResumingSurface);
        if (this.isResumingSurface) {
            return;
        }
        this.flutterView.toggleHideCurrentRenderSurface(true);
        this.swapView.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$swapSurfaceAfterReachFullScreenSize$1() {
        this.swapSurface.onNextSurfaceUpdate(new Runnable() { // from class: io.flutter.embedding.android.SwapSurfaceController$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f271271d.lambda$swapSurfaceAfterReachFullScreenSize$0();
            }
        });
        Log.i(TAG, "swapSurface onNextFrameDisplayed, markSurfaceIsSwapOut");
        RenderSurface renderSurface = this.flutterView.renderSurface;
        if (renderSurface != null) {
            renderSurface.markSurfaceIsSwapOut(true);
        }
    }

    private void makeFullScreen() {
        Log.i(TAG, "makeFullScreen");
        ViewGroup.LayoutParams layoutParams = this.swapView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.swapView.setLayoutParams(layoutParams);
    }

    private void makeSmallSize() {
        Log.i(TAG, "makeSmallSize");
        ViewGroup.LayoutParams layoutParams = this.swapView.getLayoutParams();
        layoutParams.width = 1;
        layoutParams.height = 1;
        this.swapView.setLayoutParams(layoutParams);
        this.isFullScreenSize = false;
    }

    private void swapSurfaceAfterReachFullScreenSize() {
        FlutterView flutterView = this.flutterView;
        if (flutterView == null || flutterView.getAttachedRenderer() == null) {
            return;
        }
        FlutterRenderer attachedRenderer = this.flutterView.getAttachedRenderer();
        Log.i(TAG, "swapSurfaceAfterReachFullScreenSize");
        attachedRenderer.swapSurface(this.surface);
        attachedRenderer.onNextFrameDisplayed(new Runnable() { // from class: io.flutter.embedding.android.SwapSurfaceController$$d
            @Override // java.lang.Runnable
            public final void run() {
                this.f271274d.lambda$swapSurfaceAfterReachFullScreenSize$1();
            }
        });
        attachedRenderer.requestDrawLastFrame();
        this.swappingSurface = false;
        this.isInSwapSurface = true;
        this.isResumingSurface = false;
    }

    public void resumeSurface() {
        FlutterView flutterView = this.flutterView;
        if (flutterView == null || flutterView.getAttachedRenderer() == null || this.flutterView.renderSurface == null) {
            return;
        }
        Log.i(TAG, "resumeSurface, swappingSurface:" + this.swappingSurface);
        this.isResumingSurface = true;
        this.swappingSurface = false;
        FlutterRenderer attachedRenderer = this.flutterView.getAttachedRenderer();
        final RenderSurface renderSurface = this.flutterView.renderSurface;
        if (renderSurface == null || !renderSurface.isAvailableForRendering()) {
            Log.i(TAG, "resume surface originRenderSurfacenot not available" + renderSurface);
        } else {
            Log.i(TAG, "show current renderSurface");
            attachedRenderer.onNextFrameDisplayed(new Runnable() { // from class: io.flutter.embedding.android.SwapSurfaceController$$c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f271272d.lambda$resumeSurface$3(renderSurface);
                }
            });
            attachedRenderer.swapSurface(renderSurface.getRenderSurface());
            attachedRenderer.requestDrawLastFrame();
            this.flutterView.toggleHideCurrentRenderSurface(false);
            this.isInSwapSurface = false;
        }
    }

    public void surfaceAvailable(Surface surface) {
        Log.i(TAG, "surfaceCreated, swappingSurface:" + this.swappingSurface + ", isInSwapSurface: " + this.isInSwapSurface);
        this.surface = surface;
        this.surfaceAvailable = true;
        if (this.swappingSurface) {
            makeFullScreen();
            return;
        }
        if (this.isInSwapSurface) {
            FlutterView flutterView = this.flutterView;
            if (flutterView != null && flutterView.getAttachedRenderer() != null) {
                this.flutterView.getAttachedRenderer().startRenderingToSurface(surface, false);
            }
            this.isInSwapSurface = true;
        }
    }

    public void surfaceDestroyed() {
        FlutterView flutterView;
        Log.i(TAG, "surfaceDestroyed, isInSwapSurface:" + this.isInSwapSurface);
        this.surfaceAvailable = false;
        this.isFullScreenSize = false;
        if (!this.isInSwapSurface || (flutterView = this.flutterView) == null || flutterView.getAttachedRenderer() == null) {
            return;
        }
        Log.i(TAG, "stopRenderingToSurface");
        this.flutterView.getAttachedRenderer().stopRenderingToSurface(this.surface);
        this.flutterView.getAttachedRenderer().clearNextFrameDisplayedListener();
    }

    public void surfaceSizeChanged(int i16, int i17) {
        this.isFullScreenSize = i16 > 1 && i17 > 1;
        Log.i(TAG, "surfaceSizeChanged: " + i16 + " , " + i17 + ", swappingSurface: " + this.swappingSurface + ", isFullScreenSize:" + this.isFullScreenSize);
        FlutterView flutterView = this.flutterView;
        if (flutterView == null || flutterView.getAttachedRenderer() == null) {
            return;
        }
        FlutterRenderer attachedRenderer = this.flutterView.getAttachedRenderer();
        if (this.isInSwapSurface) {
            attachedRenderer.surfaceChanged(i16, i17);
        } else if (this.isFullScreenSize) {
            if (this.swappingSurface) {
                swapSurfaceAfterReachFullScreenSize();
            } else {
                makeSmallSize();
            }
        }
    }

    public void swapSurface() {
        Log.i(TAG, "swapSurface, surfaceAvailable:" + this.surfaceAvailable + ", isFullScreenSize:" + this.isFullScreenSize);
        this.swappingSurface = true;
        this.isResumingSurface = false;
        if (!this.surfaceAvailable) {
            Log.w(TAG, "swapSurface not is not available!");
        } else if (this.isFullScreenSize) {
            swapSurfaceAfterReachFullScreenSize();
        } else {
            makeFullScreen();
        }
    }
}
