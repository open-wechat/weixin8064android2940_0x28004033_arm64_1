package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.videobase.TXCCloudVideoViewMethodInvoker;
import com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public final class j extends RenderViewHelperInterface {

    /* renamed from: a, reason: collision with root package name */
    private final String f28493a;

    /* renamed from: b, reason: collision with root package name */
    private final CustomHandler f28494b;

    /* renamed from: c, reason: collision with root package name */
    private final com.tencent.liteav.base.b.b f28495c;

    /* renamed from: d, reason: collision with root package name */
    private final RenderViewHelperInterface.RenderViewListener f28496d;

    /* renamed from: e, reason: collision with root package name */
    private final TXCloudVideoView f28497e;

    /* renamed from: f, reason: collision with root package name */
    private final Size f28498f;

    /* renamed from: g, reason: collision with root package name */
    private GLConstants.GLScaleType f28499g;

    /* renamed from: h, reason: collision with root package name */
    private TextureView f28500h;

    /* renamed from: i, reason: collision with root package name */
    private SurfaceTexture f28501i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f28502j;

    /* renamed from: k, reason: collision with root package name */
    private Matrix f28503k;

    /* renamed from: l, reason: collision with root package name */
    private SurfaceTexture f28504l;

    /* renamed from: m, reason: collision with root package name */
    private final Size f28505m;

    /* renamed from: n, reason: collision with root package name */
    private final TextureView.SurfaceTextureListener f28506n;

    /* renamed from: com.tencent.liteav.videoconsumer.renderer.j$1, reason: invalid class name */
    public class AnonymousClass1 implements TextureView.SurfaceTextureListener {
        public AnonymousClass1() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
            LiteavLog.i(j.this.f28495c.a("surfaceCreate"), j.this.f28493a, "onSurfaceTextureAvailable, size:" + i16 + "x" + i17 + " surfaceTexture:" + surfaceTexture + " mSavedSurfaceTexture:" + j.this.f28501i, new Object[0]);
            j.this.b(j.this.a(surfaceTexture));
            j jVar = j.this;
            jVar.b(jVar.f28500h);
            j.this.f28505m.width = i16;
            j.this.f28505m.height = i17;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            LiteavLog.i(j.this.f28493a, "onSurfaceTextureDestroyed surface:" + surfaceTexture + " mTextureView:" + j.this.f28500h);
            j.this.a();
            if (j.this.f28500h == null) {
                return true;
            }
            j.this.f28501i = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
            LiteavLog.i(j.this.f28495c.a("surfaceSizeChanged"), j.this.f28493a, "onSurfaceTextureSizeChanged, size: %dx%d", Integer.valueOf(i16), Integer.valueOf(i17));
            j.this.b(surfaceTexture);
            j jVar = j.this;
            jVar.b(jVar.f28500h);
            if ((j.this.f28505m.width > j.this.f28505m.height) != (i16 > i17)) {
                j.h(j.this);
            }
            j.this.f28505m.width = i16;
            j.this.f28505m.height = i17;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            if (j.this.f28502j) {
                return;
            }
            j.k(j.this);
            j.this.f28494b.post(p.a(this));
        }
    }

    public j(TXCloudVideoView tXCloudVideoView, RenderViewHelperInterface.RenderViewListener renderViewListener) {
        String str = "TextureViewRenderHelper_" + hashCode();
        this.f28493a = str;
        CustomHandler customHandler = new CustomHandler(Looper.getMainLooper());
        this.f28494b = customHandler;
        this.f28495c = new com.tencent.liteav.base.b.b();
        this.f28498f = new Size();
        this.f28499g = null;
        this.f28501i = null;
        this.f28502j = false;
        this.f28503k = new Matrix();
        this.f28505m = new Size();
        this.f28506n = new AnonymousClass1();
        this.f28496d = renderViewListener;
        this.f28497e = tXCloudVideoView;
        if (tXCloudVideoView == null) {
            LiteavLog.w(str, "txCloudVideoView is null.");
            return;
        }
        LiteavLog.i(str, "construct,txCloudVideoView=".concat(String.valueOf(tXCloudVideoView)));
        TextureView textureView = new TextureView(tXCloudVideoView.getContext());
        this.f28500h = textureView;
        customHandler.post(k.a(this, tXCloudVideoView, textureView));
    }

    public static /* synthetic */ void h(j jVar) {
        TextureView textureView;
        Bitmap bitmap;
        if (jVar.f28496d == null || (textureView = jVar.f28500h) == null || (bitmap = textureView.getBitmap()) == null) {
            return;
        }
        jVar.f28496d.onRequestRedraw(bitmap);
    }

    public static /* synthetic */ boolean k(j jVar) {
        jVar.f28502j = true;
        return true;
    }

    public static /* synthetic */ void m(j jVar) {
        TextureView textureView;
        TXCloudVideoView tXCloudVideoView = jVar.f28497e;
        if (tXCloudVideoView == null || (textureView = jVar.f28500h) == null) {
            return;
        }
        TXCCloudVideoViewMethodInvoker.removeDeprecatedViews(tXCloudVideoView, textureView);
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void checkViewAvailability() {
        this.f28494b.post(n.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final Matrix getTransformMatrix(int i16, int i17) {
        Matrix matrix = new Matrix(this.f28503k);
        matrix.postScale(1.0f, -1.0f, i16 / 2.0f, i17 / 2.0f);
        return matrix;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final boolean isUsingTextureView() {
        return true;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void release(boolean z16) {
        this.f28494b.post(m.a(this, z16));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final synchronized void updateVideoFrameInfo(GLConstants.GLScaleType gLScaleType, int i16, int i17, boolean z16) {
        if (this.f28499g == gLScaleType) {
            Size size = this.f28498f;
            if (i16 == size.width && i17 == size.height) {
                return;
            }
        }
        this.f28499g = gLScaleType;
        this.f28498f.set(i16, i17);
        this.f28494b.runOrPost(o.a(this));
    }

    public static /* synthetic */ void a(j jVar, TXCloudVideoView tXCloudVideoView, TextureView textureView) {
        TXCCloudVideoViewMethodInvoker.addView(tXCloudVideoView, textureView);
        jVar.a(textureView);
    }

    public static /* synthetic */ void b(j jVar) {
        TextureView textureView = jVar.f28500h;
        if (textureView == null) {
            LiteavLog.i(jVar.f28493a, "view is not available when textureView is null");
            return;
        }
        if (textureView.isAvailable() && jVar.f28500h.getWidth() != 0 && jVar.f28500h.getHeight() != 0 && jVar.f28500h.isShown()) {
            return;
        }
        String str = jVar.f28493a;
        TextureView textureView2 = jVar.f28500h;
        LiteavLog.i(str, "%s is not available when surface available:%b, isShown:%b", textureView2, Boolean.valueOf(textureView2.isAvailable()), Boolean.valueOf(jVar.f28500h.isShown()));
    }

    public static /* synthetic */ void a(j jVar, boolean z16) {
        LiteavLog.i(jVar.f28493a, "release,mTextureView=" + jVar.f28500h);
        if (jVar.f28500h == null) {
            return;
        }
        jVar.a();
        if (jVar.f28500h.getSurfaceTextureListener() == jVar.f28506n) {
            jVar.f28500h.setSurfaceTextureListener(null);
        }
        SurfaceTexture surfaceTexture = jVar.f28501i;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            jVar.f28501i = null;
        }
        if (jVar.f28497e != null) {
            LiteavLog.i(jVar.f28493a, "clearLastImage=" + z16 + ",mHasFirstFrameRendered=" + jVar.f28502j);
            TXCCloudVideoViewMethodInvoker.removeView(jVar.f28497e, jVar.f28500h, z16 | (jVar.f28502j ^ true));
        }
        jVar.f28500h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(TextureView textureView) {
        double d16;
        if (textureView == null) {
            return;
        }
        Size size = new Size(textureView.getWidth(), textureView.getHeight());
        if (this.f28498f.isValid() && size.isValid()) {
            double dAspectRatio = size.aspectRatio();
            double dAspectRatio2 = this.f28498f.aspectRatio();
            double d17 = 1.0d;
            if (dAspectRatio2 < dAspectRatio) {
                GLConstants.GLScaleType gLScaleType = this.f28499g;
                if (gLScaleType != GLConstants.GLScaleType.FIT_CENTER) {
                    if (gLScaleType == GLConstants.GLScaleType.CENTER_CROP) {
                        d16 = dAspectRatio / dAspectRatio2;
                    }
                    d16 = 1.0d;
                }
                double d18 = dAspectRatio2 / dAspectRatio;
                d16 = 1.0d;
                d17 = d18;
            } else {
                GLConstants.GLScaleType gLScaleType2 = this.f28499g;
                if (gLScaleType2 != GLConstants.GLScaleType.FIT_CENTER) {
                    if (gLScaleType2 == GLConstants.GLScaleType.CENTER_CROP) {
                        double d182 = dAspectRatio2 / dAspectRatio;
                        d16 = 1.0d;
                        d17 = d182;
                    }
                    d16 = 1.0d;
                }
                d16 = dAspectRatio / dAspectRatio2;
            }
            Matrix matrix = new Matrix();
            matrix.setScale((float) d17, (float) d16, size.width / 2.0f, size.height / 2.0f);
            if (!matrix.equals(textureView.getTransform(new Matrix()))) {
                textureView.setTransform(matrix);
                textureView.postInvalidate();
                LiteavLog.i(this.f28495c.a("updateTextureViewMatrix"), this.f28493a, "view: %s, scaleX: %.2f, scaleY: %.2f, frame: %s, view: %s", textureView, Double.valueOf(d17), Double.valueOf(d16), this.f28498f, size);
            }
            this.f28503k = matrix;
        }
    }

    public j(TextureView textureView, RenderViewHelperInterface.RenderViewListener renderViewListener) {
        String str = "TextureViewRenderHelper_" + hashCode();
        this.f28493a = str;
        CustomHandler customHandler = new CustomHandler(Looper.getMainLooper());
        this.f28494b = customHandler;
        this.f28495c = new com.tencent.liteav.base.b.b();
        this.f28498f = new Size();
        this.f28499g = null;
        this.f28501i = null;
        this.f28502j = false;
        this.f28503k = new Matrix();
        this.f28505m = new Size();
        this.f28506n = new AnonymousClass1();
        this.f28496d = renderViewListener;
        this.f28497e = null;
        if (textureView == null) {
            LiteavLog.w(str, "textureView is null.");
            return;
        }
        LiteavLog.i(str, "construct,textureView=".concat(String.valueOf(textureView)));
        this.f28500h = textureView;
        customHandler.post(l.a(this, textureView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TextureView textureView) {
        if (textureView == null) {
            LiteavLog.w(this.f28493a, "setup,textureView is null.");
            return;
        }
        if (textureView.isAvailable()) {
            Size size = new Size(textureView.getWidth(), textureView.getHeight());
            LiteavLog.i(this.f28493a, "setup,textureView=" + textureView + "," + size);
            b(textureView.getSurfaceTexture());
        } else {
            LiteavLog.i(this.f28493a, "setup,textureView not available.");
        }
        textureView.setSurfaceTextureListener(this.f28506n);
        b(textureView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SurfaceTexture a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f28501i;
        if (surfaceTexture2 != null && this.f28500h != null && !com.tencent.liteav.base.util.h.a(surfaceTexture, surfaceTexture2)) {
            try {
                this.f28500h.setSurfaceTexture(this.f28501i);
                surfaceTexture = this.f28501i;
            } catch (Throwable th6) {
                LiteavLog.e(this.f28493a, "error setting saved SurfaceTexture.", th6);
            }
            this.f28501i = null;
        }
        return surfaceTexture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(SurfaceTexture surfaceTexture) {
        if (this.f28504l == surfaceTexture) {
            return;
        }
        this.f28504l = surfaceTexture;
        RenderViewHelperInterface.RenderViewListener renderViewListener = this.f28496d;
        if (renderViewListener != null) {
            renderViewListener.onSurfaceChanged(new Surface(surfaceTexture), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f28504l = null;
        RenderViewHelperInterface.RenderViewListener renderViewListener = this.f28496d;
        if (renderViewListener != null) {
            renderViewListener.onSurfaceDestroy();
        }
    }
}
