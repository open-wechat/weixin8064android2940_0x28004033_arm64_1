package com.tencent.rtmp.ui;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.g;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class TXCloudVideoView extends FrameLayout implements ScaleGestureDetector.OnScaleGestureListener {
    private static final int FOCUS_AREA_SIZE_IN_DP = 70;
    private WeakReference<b> mCallback;
    private final Rect mDashMargin;
    private final Dashboard mDashboard;
    private final a mDelayedTapRunnable;
    private final HashSet<TextureView> mDeprecatedTextureViewSet;
    private boolean mEnableShowLog;
    private boolean mEnableTouchToFocus;
    private boolean mEnableZoom;
    private FocusIndicatorView mFocusIndicatorView;
    protected Object mGLContext;
    private final Runnable mHideIndicatorViewRunnable;
    private float mLastScaleFactor;
    private float mScaleFactor;
    private ScaleGestureDetector mScaleGestureDetector;
    private WeakReference<Surface> mSurface;
    private final WeakReference<SurfaceView> mSurfaceView;
    private final String mTAG;
    private TextureView mTopTextureView;
    private String mUserId;
    private TextureView mVideoViewSetByUser;
    private AndroidViewEventListener mViewEventListener;

    /* renamed from: com.tencent.rtmp.ui.TXCloudVideoView$1 */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ float f201895a;

        /* renamed from: b */
        final /* synthetic */ float f201896b;

        /* renamed from: c */
        final /* synthetic */ float f201897c;

        /* renamed from: d */
        final /* synthetic */ float f201898d;

        public AnonymousClass1(float f16, float f17, float f18, float f19) {
            f = f16;
            f = f17;
            f = f18;
            f = f19;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TXCloudVideoView.this.setDashBoardMarginInPx((int) (r0.getWidth() * f), (int) (TXCloudVideoView.this.getWidth() * f), (int) (TXCloudVideoView.this.getHeight() * f), (int) (TXCloudVideoView.this.getHeight() * f));
        }
    }

    public interface b {
        void onShowLog(boolean z16);
    }

    public TXCloudVideoView(Context context) {
        this(context, null, null);
    }

    private void addViewInternal(TextureView textureView) {
        if (textureView == null) {
            LiteavLog.w(this.mTAG, "addViewInternal,TextureView is null.");
            return;
        }
        if (textureView.getParent() == null) {
            addView(textureView);
            updateTopTextureView();
        } else if (textureView.getParent() == this) {
            LiteavLog.i(this.mTAG, "view has been added.");
        } else {
            LiteavLog.w(this.mTAG, "view has been added to other parent view. parent=" + textureView.getParent());
        }
        this.mDeprecatedTextureViewSet.remove(textureView);
    }

    private TextureView getTextureViewSetByUser() {
        return this.mVideoViewSetByUser;
    }

    public void hideIndicatorView() {
        FocusIndicatorView focusIndicatorView = this.mFocusIndicatorView;
        if (focusIndicatorView != null) {
            focusIndicatorView.setVisibility(8);
        }
    }

    private boolean isShowLogEnabled() {
        return this.mEnableShowLog;
    }

    private static int px2dip(Context context, float f16) {
        return (int) ((f16 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void removeDeprecatedViews(TextureView textureView) {
        Iterator<TextureView> it = this.mDeprecatedTextureViewSet.iterator();
        while (it.hasNext()) {
            TextureView next = it.next();
            if (next != null && next != textureView) {
                try {
                    removeView(next);
                } catch (Exception e16) {
                    LiteavLog.e(this.mTAG, "removeView view error: ", e16);
                }
                it.remove();
            }
        }
        updateTopTextureView();
    }

    private void removeViewInternal(TextureView textureView, boolean z16) {
        if (textureView == null) {
            return;
        }
        if (z16) {
            try {
                removeView(textureView);
            } catch (Exception e16) {
                LiteavLog.e(this.mTAG, "removeView view error: ", e16);
            }
            updateTopTextureView();
            this.mDeprecatedTextureViewSet.remove(textureView);
            return;
        }
        if (textureView.getParent() == this) {
            removeDeprecatedViews(textureView);
            this.mDeprecatedTextureViewSet.add(textureView);
        } else if (textureView.getParent() == null) {
            LiteavLog.i(this.mTAG, "current view has been removed from the parent view. view=".concat(String.valueOf(textureView)));
        } else if (textureView.getParent() != this) {
            LiteavLog.w(this.mTAG, "current view is not a child view of this view. parent=" + textureView.getParent());
        }
    }

    private void repositionDashBoard() {
        try {
            removeView(this.mDashboard);
        } catch (Exception e16) {
            LiteavLog.e(this.mTAG, "removeView dashboard view error: ", e16);
        }
        addView(this.mDashboard);
    }

    private void setAndroidViewEventListener(AndroidViewEventListener androidViewEventListener) {
        this.mViewEventListener = androidViewEventListener;
    }

    private void setBackgroundColorForInternalView(int i16) {
        LiteavLog.i(this.mTAG, "setBackgroundColorForInternalView color:".concat(String.valueOf(i16)));
        if (this.mSurface == null && this.mSurfaceView == null) {
            int i17 = (i16 >> 16) & 255;
            post(com.tencent.rtmp.ui.b.a(this, i16 & 255, (i16 >> 24) & 255, i17, (i16 >> 8) & 255));
        }
    }

    private void setShowLogCallback(WeakReference<b> weakReference) {
        this.mCallback = weakReference;
    }

    private void setTouchToFocusEnabled(boolean z16) {
        this.mEnableTouchToFocus = z16;
    }

    private void setZoomEnabled(boolean z16) {
        LiteavLog.i(this.mTAG, "setZoomEnabled: ".concat(String.valueOf(z16)));
        this.mEnableZoom = z16;
    }

    private void showFocusView(int i16, int i17, int i18, int i19) {
        post(c.a(this, i16, i17, i18, i19));
    }

    public void showFocusViewInternal(int i16, int i17, int i18, int i19) {
        if ((i18 != 0 && i18 != getWidth()) || (i19 != 0 && i19 != getHeight())) {
            LiteavLog.i(this.mTAG, "ignore show indicator view when view size changed");
            return;
        }
        LiteavLog.v(this.mTAG, "show indicator view at (%d,%d)", Integer.valueOf(i16), Integer.valueOf(i17));
        removeCallbacks(this.mHideIndicatorViewRunnable);
        int i26 = (int) ((getResources().getDisplayMetrics().density * 70.0f) + 0.5f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i26, i26);
        int i27 = i26 / 2;
        layoutParams.leftMargin = g.a(i16 - i27, 0, getWidth() - i26);
        layoutParams.topMargin = g.a(i17 - i27, 0, getHeight() - i26);
        View view = this.mFocusIndicatorView;
        if (view == null) {
            FocusIndicatorView focusIndicatorView = new FocusIndicatorView(getContext());
            this.mFocusIndicatorView = focusIndicatorView;
            addView(focusIndicatorView, layoutParams);
        } else if (indexOfChild(view) != getChildCount() - 1) {
            try {
                removeView(this.mFocusIndicatorView);
            } catch (Exception e16) {
                LiteavLog.e(this.mTAG, "removeView focus indicator view error: ", e16);
            }
            addView(this.mFocusIndicatorView, layoutParams);
        } else {
            this.mFocusIndicatorView.setLayoutParams(layoutParams);
        }
        this.mFocusIndicatorView.setVisibility(0);
        FocusIndicatorView focusIndicatorView2 = this.mFocusIndicatorView;
        focusIndicatorView2.startAnimation(focusIndicatorView2.f201891a);
        postDelayed(this.mHideIndicatorViewRunnable, TimeUnit.SECONDS.toMillis(1L));
    }

    private void updateTopTextureView() {
        TextureView textureView;
        int childCount = getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                textureView = null;
                break;
            }
            View childAt = getChildAt(childCount);
            if (childAt instanceof TextureView) {
                textureView = (TextureView) childAt;
                break;
            }
            childCount--;
        }
        if (this.mTopTextureView != textureView) {
            this.mTopTextureView = textureView;
        }
    }

    public void addVideoView(TextureView textureView) {
        removeViewInternal(this.mVideoViewSetByUser, true);
        addViewInternal(textureView);
        this.mVideoViewSetByUser = textureView;
        repositionDashBoard();
    }

    public void clearLastFrame(boolean z16) {
        if (z16) {
            setVisibility(8);
        }
    }

    public void clearLog() {
        Dashboard dashboard = this.mDashboard;
        if (dashboard != null) {
            dashboard.f201884a.setLength(0);
            TextView textView = dashboard.f201885b;
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = dashboard.f201886c;
            if (textView2 != null) {
                textView2.setText("");
            }
        }
    }

    public void disableLog(boolean z16) {
    }

    @Deprecated
    public TextureView getHWVideoView() {
        return getVideoView();
    }

    public Object getOpenGLContext() {
        return this.mGLContext;
    }

    public Surface getSurface() {
        WeakReference<Surface> weakReference = this.mSurface;
        if (weakReference == null) {
            return null;
        }
        Surface surface = weakReference.get();
        if (surface == null) {
            LiteavLog.w(this.mTAG, "surface is null.");
        }
        return surface;
    }

    /* renamed from: getSurfaceView */
    public SurfaceView getF64624g() {
        WeakReference<SurfaceView> weakReference = this.mSurfaceView;
        if (weakReference == null) {
            return null;
        }
        SurfaceView surfaceView = weakReference.get();
        if (surfaceView == null) {
            LiteavLog.w(this.mTAG, "surfaceView is null.");
        }
        return surfaceView;
    }

    public String getUserId() {
        return this.mUserId;
    }

    @Deprecated
    public TextureView getVideoView() {
        TextureView textureView = this.mVideoViewSetByUser;
        return textureView != null ? textureView : this.mTopTextureView;
    }

    public void onDestroy() {
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        Dashboard dashboard = this.mDashboard;
        Rect rect = this.mDashMargin;
        dashboard.a(rect.left, rect.top, rect.right, rect.bottom);
        this.mDashboard.setStatusTextSize((float) (px2dip(getContext(), getWidth()) / 30.0d));
        this.mDashboard.setEventTextSize((float) (px2dip(getContext(), getWidth()) / 25.0d));
    }

    public void onPause() {
    }

    public void onResume() {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (!this.mEnableZoom) {
            return false;
        }
        float scaleFactor = scaleGestureDetector.getScaleFactor() - this.mLastScaleFactor;
        this.mLastScaleFactor = scaleGestureDetector.getScaleFactor();
        float fA = g.a(this.mScaleFactor + scaleFactor, 0.0f);
        this.mScaleFactor = fA;
        AndroidViewEventListener androidViewEventListener = this.mViewEventListener;
        if (androidViewEventListener != null) {
            androidViewEventListener.onZoom(fA);
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.mLastScaleFactor = scaleGestureDetector.getScaleFactor();
        return this.mEnableZoom;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        AndroidViewEventListener androidViewEventListener = this.mViewEventListener;
        if (androidViewEventListener != null) {
            androidViewEventListener.onSizeChanged(i16, i17, i18, i19);
        }
        super.onSizeChanged(i16, i17, i18, i19);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1 && motionEvent.getAction() == 0) {
            if (this.mEnableTouchToFocus) {
                a aVar = this.mDelayedTapRunnable;
                int x16 = (int) motionEvent.getX();
                int y16 = (int) motionEvent.getY();
                int width = getWidth();
                int height = getHeight();
                Point point = aVar.f201900a;
                point.x = x16;
                point.y = y16;
                aVar.f201901b = width;
                aVar.f201902c = height;
                removeCallbacks(this.mDelayedTapRunnable);
                postDelayed(this.mDelayedTapRunnable, 100L);
            }
        } else if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2 && this.mEnableZoom) {
            removeCallbacks(this.mDelayedTapRunnable);
            hideIndicatorView();
            if (this.mScaleGestureDetector == null) {
                this.mScaleGestureDetector = new ScaleGestureDetector(getContext(), this);
            }
            this.mScaleGestureDetector.onTouchEvent(motionEvent);
        }
        if (!this.mEnableZoom) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            performClick();
        }
        return true;
    }

    public void removeVideoView() {
        removeViewInternal(this.mVideoViewSetByUser, true);
        this.mVideoViewSetByUser = null;
    }

    public void setDashBoardMarginInPx(int i16, int i17, int i18, int i19) {
        Rect rect = this.mDashMargin;
        rect.left = i16;
        rect.right = i17;
        rect.top = i18;
        rect.bottom = i19;
        this.mDashboard.a(i16, i18, i17, i19);
    }

    public void setDashBoardMarginInRatio(float f16, float f17, float f18, float f19) {
        postDelayed(new Runnable() { // from class: com.tencent.rtmp.ui.TXCloudVideoView.1

            /* renamed from: a */
            final /* synthetic */ float f201895a;

            /* renamed from: b */
            final /* synthetic */ float f201896b;

            /* renamed from: c */
            final /* synthetic */ float f201897c;

            /* renamed from: d */
            final /* synthetic */ float f201898d;

            public AnonymousClass1(float f162, float f172, float f182, float f192) {
                f = f162;
                f = f172;
                f = f182;
                f = f192;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TXCloudVideoView.this.setDashBoardMarginInPx((int) (r0.getWidth() * f), (int) (TXCloudVideoView.this.getWidth() * f), (int) (TXCloudVideoView.this.getHeight() * f), (int) (TXCloudVideoView.this.getHeight() * f));
            }
        }, 100L);
    }

    public void setLogMargin(float f16, float f17, float f18, float f19) {
        setDashBoardMarginInPx((int) f16, (int) f17, (int) f18, (int) f19);
    }

    public void setOpenGLContext(Object obj) {
        this.mGLContext = obj;
    }

    public void setUserId(String str) {
        this.mUserId = str;
    }

    public void showLog(boolean z16) {
        this.mEnableShowLog = z16;
        WeakReference<b> weakReference = this.mCallback;
        b bVar = weakReference == null ? null : weakReference.get();
        if (bVar != null) {
            bVar.onShowLog(z16);
        }
    }

    public TXCloudVideoView(SurfaceView surfaceView) {
        this(surfaceView.getContext(), null, surfaceView);
    }

    public TXCloudVideoView(Context context, Surface surface) {
        this(context, null, null);
        this.mSurface = surface != null ? new WeakReference<>(surface) : null;
    }

    public class a implements Runnable {

        /* renamed from: a */
        final Point f201900a;

        /* renamed from: b */
        int f201901b;

        /* renamed from: c */
        int f201902c;

        private a() {
            this.f201900a = new Point();
            this.f201901b = 0;
            this.f201902c = 0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TXCloudVideoView.this.mViewEventListener != null) {
                AndroidViewEventListener androidViewEventListener = TXCloudVideoView.this.mViewEventListener;
                Point point = this.f201900a;
                androidViewEventListener.onTap(point.x, point.y, this.f201901b, this.f201902c);
            }
        }

        public /* synthetic */ a(TXCloudVideoView tXCloudVideoView, byte b16) {
            this();
        }
    }

    public TXCloudVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null);
    }

    public TXCloudVideoView(Context context, AttributeSet attributeSet, SurfaceView surfaceView) {
        super(context, attributeSet);
        this.mTAG = "TXCloudVideoView_" + hashCode();
        this.mDashMargin = new Rect();
        this.mDeprecatedTextureViewSet = new HashSet<>();
        this.mEnableTouchToFocus = false;
        this.mDelayedTapRunnable = new a(this, (byte) 0);
        this.mEnableZoom = false;
        this.mUserId = "";
        this.mHideIndicatorViewRunnable = com.tencent.rtmp.ui.a.a(this);
        this.mDashboard = new Dashboard(context);
        this.mSurfaceView = surfaceView != null ? new WeakReference<>(surfaceView) : null;
    }
}
