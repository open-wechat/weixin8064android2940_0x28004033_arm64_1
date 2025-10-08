package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.Log;
import io.flutter.embedding.android.AndroidTouchProcessor;
import io.flutter.view.TextureRegistry;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public class l extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f83712d;

    /* renamed from: e, reason: collision with root package name */
    public int f83713e;

    /* renamed from: f, reason: collision with root package name */
    public int f83714f;

    /* renamed from: g, reason: collision with root package name */
    public int f83715g;

    /* renamed from: h, reason: collision with root package name */
    public int f83716h;

    /* renamed from: i, reason: collision with root package name */
    public int f83717i;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceTexture f83718m;

    /* renamed from: n, reason: collision with root package name */
    public Surface f83719n;

    /* renamed from: o, reason: collision with root package name */
    public AndroidTouchProcessor f83720o;

    /* renamed from: p, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalFocusChangeListener f83721p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicLong f83722q;

    /* renamed from: r, reason: collision with root package name */
    public final TextureRegistry.OnFrameConsumedListener f83723r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f83724s;

    public l(Context context, SurfaceTexture surfaceTexture) {
        super(context);
        this.f83722q = new AtomicLong(0L);
        j jVar = new j(this);
        this.f83723r = jVar;
        this.f83724s = false;
        setWillNotDraw(false);
        if (surfaceTexture instanceof re.b) {
            re.b bVar = (re.b) surfaceTexture;
            bVar.getClass();
            bVar.f344557d = jVar;
        }
        setTexture(surfaceTexture);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Surface surface = this.f83719n;
        if (surface == null) {
            super.draw(canvas);
            Log.e("PlatformViewWrapper", "Platform view cannot be composed without a surface.");
            return;
        }
        if (!surface.isValid()) {
            Log.e("PlatformViewWrapper", "Invalid surface. The platform view cannot be displayed.");
            return;
        }
        SurfaceTexture surfaceTexture = this.f83718m;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            Log.e("PlatformViewWrapper", "Invalid texture. The platform view cannot be displayed.");
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        AtomicLong atomicLong = this.f83722q;
        if (!(i16 != 29 || atomicLong.get() <= 0)) {
            invalidate();
            return;
        }
        if (this.f83724s) {
            Surface surface2 = this.f83719n;
            if (surface2 != null) {
                surface2.release();
            }
            this.f83719n = new Surface(this.f83718m);
            this.f83724s = false;
        }
        Canvas canvasLockHardwareCanvas = this.f83719n.lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super.draw(canvasLockHardwareCanvas);
            if (i16 == 29) {
                atomicLong.incrementAndGet();
            }
        } finally {
            this.f83719n.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }

    public int getBufferHeight() {
        return this.f83717i;
    }

    public int getBufferWidth() {
        return this.f83716h;
    }

    public SurfaceTexture getTexture() {
        return this.f83718m;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f83720o == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i16 = this.f83714f;
            this.f83712d = i16;
            int i17 = this.f83715g;
            this.f83713e = i17;
            matrix.postTranslate(i16, i17);
        } else if (action != 2) {
            matrix.postTranslate(this.f83714f, this.f83715g);
        } else {
            matrix.postTranslate(this.f83712d, this.f83713e);
            this.f83712d = this.f83714f;
            this.f83713e = this.f83715g;
        }
        return this.f83720o.onTouchEvent(motionEvent, matrix);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setLayoutParams(FrameLayout.LayoutParams layoutParams) {
        setLayoutParams((ViewGroup.LayoutParams) layoutParams);
        this.f83714f = layoutParams.leftMargin;
        this.f83715g = layoutParams.topMargin;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (onGlobalFocusChangeListener = this.f83721p) != null) {
            this.f83721p = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f83721p == null) {
            k kVar = new k(this, onFocusChangeListener);
            this.f83721p = kVar;
            viewTreeObserver2.addOnGlobalFocusChangeListener(kVar);
        }
    }

    public void setTexture(SurfaceTexture surfaceTexture) {
        int i16;
        this.f83718m = surfaceTexture;
        int i17 = this.f83716h;
        if (i17 > 0 && (i16 = this.f83717i) > 0) {
            surfaceTexture.setDefaultBufferSize(i17, i16);
        }
        Surface surface = this.f83719n;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.f83719n = surface2;
        Canvas canvasLockHardwareCanvas = surface2.lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            if (Build.VERSION.SDK_INT == 29) {
                this.f83722q.incrementAndGet();
            }
        } finally {
            this.f83719n.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }

    public void setTouchProcessor(AndroidTouchProcessor androidTouchProcessor) {
        this.f83720o = androidTouchProcessor;
    }
}
