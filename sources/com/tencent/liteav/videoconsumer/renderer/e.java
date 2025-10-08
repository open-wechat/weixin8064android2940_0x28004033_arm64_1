package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface;

/* loaded from: classes13.dex */
public final class e extends RenderViewHelperInterface {

    /* renamed from: a, reason: collision with root package name */
    private final String f28476a;

    /* renamed from: b, reason: collision with root package name */
    private final CustomHandler f28477b;

    /* renamed from: c, reason: collision with root package name */
    private final RenderViewHelperInterface.RenderViewListener f28478c;

    /* renamed from: d, reason: collision with root package name */
    private SurfaceView f28479d;

    /* renamed from: e, reason: collision with root package name */
    private final Size f28480e;

    /* renamed from: f, reason: collision with root package name */
    private final Size f28481f;

    /* renamed from: g, reason: collision with root package name */
    private GLConstants.GLScaleType f28482g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f28483h;

    /* renamed from: i, reason: collision with root package name */
    private final SurfaceHolder.Callback f28484i;

    /* renamed from: j, reason: collision with root package name */
    private final View.OnLayoutChangeListener f28485j;

    public e(SurfaceView surfaceView, RenderViewHelperInterface.RenderViewListener renderViewListener) {
        String str = "SurfaceViewRenderHelper_" + hashCode();
        this.f28476a = str;
        CustomHandler customHandler = new CustomHandler(Looper.getMainLooper());
        this.f28477b = customHandler;
        this.f28480e = new Size();
        this.f28481f = new Size();
        this.f28482g = null;
        this.f28483h = false;
        this.f28484i = new SurfaceHolder.Callback() { // from class: com.tencent.liteav.videoconsumer.renderer.e.1
            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
                if (surfaceHolder != null) {
                    LiteavLog.i(e.this.f28476a, "surfaceChanged,format=%d,Size(%dx%d)", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
                    e.this.a(surfaceHolder.getSurface());
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                if (surfaceHolder != null) {
                    Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                    LiteavLog.i(e.this.f28476a, "surfaceCreated,Size(%dx%d)", Integer.valueOf(surfaceFrame.width()), Integer.valueOf(surfaceFrame.height()));
                    e.this.a(surfaceHolder.getSurface());
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                LiteavLog.i(e.this.f28476a, "surfaceDestroyed");
                e.this.a();
            }
        };
        this.f28485j = new View.OnLayoutChangeListener() { // from class: com.tencent.liteav.videoconsumer.renderer.e.2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
                if (e.this.f28483h) {
                    if (e.this.f28481f.width == view.getWidth() && e.this.f28481f.height == view.getHeight()) {
                        return;
                    }
                    e.this.b();
                }
            }
        };
        this.f28478c = renderViewListener;
        if (surfaceView == null) {
            LiteavLog.w(str, "surfaceView is null.");
        } else {
            this.f28479d = surfaceView;
            customHandler.post(f.a(this, surfaceView));
        }
    }

    public static /* synthetic */ void b(e eVar) {
        SurfaceView surfaceView = eVar.f28479d;
        if (surfaceView == null) {
            LiteavLog.i(eVar.f28476a, "view is not available when surfaceView is null");
            return;
        }
        Surface surface = surfaceView.getHolder().getSurface();
        boolean z16 = surface != null && surface.isValid();
        if (z16 && eVar.f28479d.getWidth() != 0 && eVar.f28479d.getHeight() != 0 && eVar.f28479d.isShown()) {
            return;
        }
        String str = eVar.f28476a;
        SurfaceView surfaceView2 = eVar.f28479d;
        LiteavLog.i(str, "%s is not available when isShown:%b, surface isValid:%b", surfaceView2, Boolean.valueOf(surfaceView2.isShown()), Boolean.valueOf(z16));
    }

    public static /* synthetic */ void c(e eVar) {
        LiteavLog.i(eVar.f28476a, "release,mSurfaceView=" + eVar.f28479d);
        if (eVar.f28479d == null) {
            return;
        }
        eVar.a();
        eVar.f28479d.getHolder().removeCallback(eVar.f28484i);
        eVar.f28479d = null;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void checkViewAvailability() {
        this.f28477b.post(h.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final Matrix getTransformMatrix(int i16, int i17) {
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f, -1.0f, i16 / 2.0f, i17 / 2.0f);
        return matrix;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final boolean isUsingTextureView() {
        return false;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void release(boolean z16) {
        this.f28477b.post(g.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void updateVideoFrameInfo(GLConstants.GLScaleType gLScaleType, int i16, int i17, boolean z16) {
        if (this.f28482g == gLScaleType && this.f28483h == z16) {
            Size size = this.f28480e;
            if (size.width == i16 && size.height == i17) {
                return;
            }
        }
        this.f28483h = z16;
        this.f28482g = gLScaleType;
        this.f28480e.set(i16, i17);
        if (this.f28483h) {
            this.f28477b.runOrPost(i.a(this));
        }
    }

    public static /* synthetic */ void a(e eVar, SurfaceView surfaceView) {
        SurfaceHolder holder = surfaceView.getHolder();
        if (holder.getSurface().isValid()) {
            Surface surface = holder.getSurface();
            Rect surfaceFrame = holder.getSurfaceFrame();
            LiteavLog.i(eVar.f28476a, "construct,surface=%s,Size(%dx%d)", surface, Integer.valueOf(surfaceFrame.width()), Integer.valueOf(surfaceFrame.height()));
            eVar.a(surface);
        } else {
            LiteavLog.i(eVar.f28476a, "construct,surfaceView not valid.");
        }
        holder.addCallback(eVar.f28484i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r9 = this;
            android.view.SurfaceView r0 = r9.f28479d
            if (r0 == 0) goto Lb1
            android.view.ViewParent r0 = r0.getParent()
            boolean r0 = r0 instanceof com.tencent.rtmp.ui.TXCloudVideoView
            if (r0 != 0) goto Le
            goto Lb1
        Le:
            android.view.SurfaceView r0 = r9.f28479d
            android.view.ViewParent r0 = r0.getParent()
            com.tencent.rtmp.ui.TXCloudVideoView r0 = (com.tencent.rtmp.ui.TXCloudVideoView) r0
            com.tencent.liteav.base.util.Size r1 = new com.tencent.liteav.base.util.Size
            int r2 = r0.getWidth()
            int r3 = r0.getHeight()
            r1.<init>(r2, r3)
            com.tencent.liteav.base.util.Size r2 = r9.f28480e
            boolean r2 = r2.isValid()
            if (r2 == 0) goto Lb1
            boolean r2 = r1.isValid()
            if (r2 != 0) goto L33
            goto Lb1
        L33:
            com.tencent.liteav.base.util.Size r2 = r9.f28481f
            boolean r2 = r2.isValid()
            if (r2 != 0) goto L40
            android.view.View$OnLayoutChangeListener r2 = r9.f28485j
            r0.addOnLayoutChangeListener(r2)
        L40:
            com.tencent.liteav.base.util.Size r0 = r9.f28481f
            r0.set(r1)
            double r2 = r1.aspectRatio()
            com.tencent.liteav.base.util.Size r0 = r9.f28480e
            double r4 = r0.aspectRatio()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r0 >= 0) goto L64
            com.tencent.liteav.videobase.base.GLConstants$GLScaleType r0 = r9.f28482g
            com.tencent.liteav.videobase.base.GLConstants$GLScaleType r8 = com.tencent.liteav.videobase.base.GLConstants.GLScaleType.FIT_CENTER
            if (r0 != r8) goto L5f
        L5b:
            double r4 = r4 / r2
            r2 = r6
            r6 = r4
            goto L72
        L5f:
            com.tencent.liteav.videobase.base.GLConstants$GLScaleType r8 = com.tencent.liteav.videobase.base.GLConstants.GLScaleType.CENTER_CROP
            if (r0 != r8) goto L71
            goto L6a
        L64:
            com.tencent.liteav.videobase.base.GLConstants$GLScaleType r0 = r9.f28482g
            com.tencent.liteav.videobase.base.GLConstants$GLScaleType r8 = com.tencent.liteav.videobase.base.GLConstants.GLScaleType.FIT_CENTER
            if (r0 != r8) goto L6c
        L6a:
            double r2 = r2 / r4
            goto L72
        L6c:
            com.tencent.liteav.videobase.base.GLConstants$GLScaleType r8 = com.tencent.liteav.videobase.base.GLConstants.GLScaleType.CENTER_CROP
            if (r0 != r8) goto L71
            goto L5b
        L71:
            r2 = r6
        L72:
            android.view.SurfaceView r0 = r9.f28479d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            int r4 = r1.getWidth()
            double r4 = (double) r4
            double r4 = r4 * r6
            int r4 = (int) r4
            r0.width = r4
            int r1 = r1.getHeight()
            double r4 = (double) r1
            double r4 = r4 * r2
            int r1 = (int) r4
            r0.height = r1
            boolean r1 = r0 instanceof android.widget.FrameLayout.LayoutParams
            if (r1 == 0) goto L95
            r1 = r0
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            r2 = 17
            r1.gravity = r2
        L95:
            android.view.SurfaceView r1 = r9.f28479d
            r1.setLayoutParams(r0)
            java.lang.String r1 = r9.f28476a
            int r2 = r0.width
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r0 = r0.height
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r2 = "adjust view size to %d*%d"
            com.tencent.liteav.base.util.LiteavLog.i(r1, r2, r0)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoconsumer.renderer.e.b():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Surface surface) {
        RenderViewHelperInterface.RenderViewListener renderViewListener = this.f28478c;
        if (renderViewListener != null) {
            renderViewListener.onSurfaceChanged(surface, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        RenderViewHelperInterface.RenderViewListener renderViewListener = this.f28478c;
        if (renderViewListener != null) {
            renderViewListener.onSurfaceDestroy();
        }
    }
}
