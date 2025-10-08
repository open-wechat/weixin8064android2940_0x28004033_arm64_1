package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.Region;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Size;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import io.flutter.Log;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import io.flutter.embedding.engine.renderer.RenderSurface;

/* loaded from: classes12.dex */
public class FlutterSurfaceView extends SurfaceView implements RenderSurface {
    private static final int MSG_SURFACE_CHANGED = 2;
    private static final int MSG_SURFACE_CREATED = 1;
    private static final int MSG_SURFACE_DESTROY = 3;
    private static final long SurfaceDestroyDelay = 300;
    private static final String TAG = "FlutterSurfaceView";
    private Handler eventHandler;
    private FlutterRenderer flutterRenderer;
    private final FlutterUiDisplayListener flutterUiDisplayListener;
    private boolean isPaused;
    private boolean isSurfaceAvailableForRendering;
    private boolean isSurfaceSwapOut;
    private Runnable nextSurfaceUpdateCallback;
    private final boolean renderTransparently;
    private final SurfaceHolder.Callback surfaceCallback;

    public FlutterSurfaceView(Context context) {
        this(context, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSurfaceSize(int i16, int i17) {
        if (this.flutterRenderer == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        if (this.isSurfaceSwapOut) {
            Log.i(TAG, "already swap out this surface, ignore change surface size");
            return;
        }
        Log.i(TAG, "Notifying FlutterRenderer that Android surface size has changed to " + i16 + " x " + i17);
        this.flutterRenderer.surfaceChanged(i16, i17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectSurfaceToRenderer() {
        Runnable runnable;
        if (this.flutterRenderer == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        if (this.isSurfaceSwapOut) {
            Log.i(TAG, "already swap out this surface, not connect to renderer");
            return;
        }
        Log.i(TAG, "connectSurfaceToRenderer");
        this.flutterRenderer.startRenderingToSurface(getHolder().getSurface(), this.isPaused);
        if (this.isSurfaceSwapOut || !this.isSurfaceAvailableForRendering || (runnable = this.nextSurfaceUpdateCallback) == null) {
            return;
        }
        runnable.run();
        this.nextSurfaceUpdateCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectSurfaceFromRenderer() {
        if (this.flutterRenderer == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        Log.i(TAG, "disconnectSurfaceFromRenderer, isSurfaceAvailableForRendering: " + this.isSurfaceAvailableForRendering);
        if (this.isSurfaceSwapOut) {
            Log.i(TAG, "already swap out this surface, ignore disconnect renderer");
        } else {
            this.flutterRenderer.stopRenderingToSurface(getRenderSurface());
        }
    }

    private void init() {
        if (this.renderTransparently) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(this.surfaceCallback);
        setAlpha(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldNotify() {
        return (this.flutterRenderer == null || this.isPaused) ? false : true;
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public void attachToRenderer(FlutterRenderer flutterRenderer) {
        Log.i(TAG, "Attaching to FlutterRenderer.");
        if (this.flutterRenderer != null) {
            Log.i(TAG, "Already connected to a FlutterRenderer. Detaching from old one and attaching to new one.");
            this.flutterRenderer.stopRenderingToSurface(getRenderSurface());
            this.flutterRenderer.removeIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        }
        this.flutterRenderer = flutterRenderer;
        resume();
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public void detachFromRenderer() {
        if (this.flutterRenderer == null) {
            Log.w(TAG, "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            Log.i(TAG, "Disconnecting FlutterRenderer from Android surface.");
            disconnectSurfaceFromRenderer();
        }
        setAlpha(0.0f);
        this.flutterRenderer.removeIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        this.flutterRenderer = null;
    }

    @Override // android.view.SurfaceView, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i16 = iArr[0];
        region.op(i16, iArr[1], (getRight() + i16) - getLeft(), (iArr[1] + getBottom()) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public FlutterRenderer getAttachedRenderer() {
        return this.flutterRenderer;
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public Surface getRenderSurface() {
        return getHolder().getSurface();
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public boolean isAvailableForRendering() {
        return this.isSurfaceAvailableForRendering && getHolder().getSurface() != null;
    }

    public boolean isSurfaceAvailableForRendering() {
        return this.isSurfaceAvailableForRendering;
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public void markSurfaceIsSwapOut(boolean z16) {
        Runnable runnable;
        Log.i(TAG, "markSurfaceIsSwapOut:" + z16);
        this.isSurfaceSwapOut = z16;
        if (z16 || !this.isSurfaceAvailableForRendering || (runnable = this.nextSurfaceUpdateCallback) == null) {
            return;
        }
        runnable.run();
        this.nextSurfaceUpdateCallback = null;
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public void onRenderSurfaceNextUpdate(final Runnable runnable) {
        if (this.isSurfaceSwapOut || !this.isSurfaceAvailableForRendering || runnable == null) {
            this.nextSurfaceUpdateCallback = runnable;
        } else {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: io.flutter.embedding.android.FlutterSurfaceView$$a
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j16) {
                    runnable.run();
                }
            });
        }
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public void pause() {
        if (this.flutterRenderer == null) {
            Log.w(TAG, "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.isPaused = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.RenderSurface
    public void resume() {
        FlutterRenderer flutterRenderer = this.flutterRenderer;
        if (flutterRenderer == null) {
            Log.w(TAG, "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        flutterRenderer.addIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        if (isSurfaceAvailableForRendering()) {
            Log.v(TAG, "Surface is available for rendering. Connecting FlutterRenderer to Android surface.");
            connectSurfaceToRenderer();
        }
        this.isPaused = false;
    }

    public FlutterSurfaceView(Context context, boolean z16) {
        this(context, null, z16);
    }

    public FlutterSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, false);
    }

    private FlutterSurfaceView(Context context, AttributeSet attributeSet, boolean z16) {
        super(context, attributeSet);
        this.isSurfaceAvailableForRendering = false;
        this.isPaused = false;
        this.isSurfaceSwapOut = false;
        this.nextSurfaceUpdateCallback = null;
        this.eventHandler = new Handler(Looper.getMainLooper()) { // from class: io.flutter.embedding.android.FlutterSurfaceView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Size size;
                int i16 = message.what;
                if (i16 == 1) {
                    if (FlutterSurfaceView.this.shouldNotify()) {
                        Log.i(FlutterSurfaceView.TAG, "start dispatch nativeSurfaceCreated");
                        FlutterSurfaceView.this.connectSurfaceToRenderer();
                        Log.i(FlutterSurfaceView.TAG, "finished dispatch nativeSurfaceCreated");
                        return;
                    }
                    return;
                }
                if (i16 != 2) {
                    if (i16 == 3 && FlutterSurfaceView.this.shouldNotify()) {
                        Log.i(FlutterSurfaceView.TAG, "start dispatch nativeSurfaceDestroyed");
                        FlutterSurfaceView.this.disconnectSurfaceFromRenderer();
                        Log.i(FlutterSurfaceView.TAG, "end dispatch nativeSurfaceDestroyed");
                        return;
                    }
                    return;
                }
                if (!FlutterSurfaceView.this.shouldNotify() || (size = (Size) message.obj) == null) {
                    return;
                }
                Log.i(FlutterSurfaceView.TAG, "start dispatch nativeSurfaceChanged");
                FlutterSurfaceView.this.changeSurfaceSize(size.getWidth(), size.getHeight());
                Log.i(FlutterSurfaceView.TAG, "end dispatch nativeSurfaceChanged");
            }
        };
        this.surfaceCallback = new SurfaceHolder.Callback() { // from class: io.flutter.embedding.android.FlutterSurfaceView.2
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
                Log.i(FlutterSurfaceView.TAG, "SurfaceHolder.Callback.surfaceChanged()");
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = new Size(i17, i18);
                FlutterSurfaceView.this.eventHandler.sendMessage(messageObtain);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                Log.i(FlutterSurfaceView.TAG, "SurfaceHolder.Callback.startRenderingToSurface()");
                FlutterSurfaceView.this.isSurfaceAvailableForRendering = true;
                FlutterSurfaceView.this.eventHandler.removeCallbacksAndMessages(null);
                FlutterSurfaceView.this.eventHandler.sendEmptyMessage(1);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                Log.i(FlutterSurfaceView.TAG, "SurfaceHolder.Callback.stopRenderingToSurface()");
                FlutterSurfaceView.this.isSurfaceAvailableForRendering = false;
                if (FlutterSurfaceView.this.shouldNotify() && !FlutterSurfaceView.this.isSurfaceSwapOut) {
                    FlutterSurfaceView.this.disconnectSurfaceFromRenderer();
                }
                Log.i(FlutterSurfaceView.TAG, "surfaceDestroyed remove all msg");
                FlutterSurfaceView.this.eventHandler.removeCallbacksAndMessages(null);
            }
        };
        this.flutterUiDisplayListener = new FlutterUiDisplayListener() { // from class: io.flutter.embedding.android.FlutterSurfaceView.3
            @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                Log.v(FlutterSurfaceView.TAG, "onFlutterUiDisplayed()");
                FlutterSurfaceView.this.setAlpha(1.0f);
                if (FlutterSurfaceView.this.flutterRenderer != null) {
                    FlutterSurfaceView.this.flutterRenderer.removeIsDisplayingFlutterUiListener(this);
                }
            }

            @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
            }
        };
        this.renderTransparently = z16;
        init();
    }
}
