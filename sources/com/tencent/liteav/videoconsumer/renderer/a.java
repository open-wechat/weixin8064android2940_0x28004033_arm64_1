package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Matrix;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface;

/* loaded from: classes13.dex */
public final class a extends RenderViewHelperInterface {

    /* renamed from: a, reason: collision with root package name */
    private final String f28468a;

    /* renamed from: b, reason: collision with root package name */
    private final CustomHandler f28469b;

    /* renamed from: c, reason: collision with root package name */
    private final RenderViewHelperInterface.RenderViewListener f28470c;

    /* renamed from: d, reason: collision with root package name */
    private Surface f28471d;

    public a(Surface surface, RenderViewHelperInterface.RenderViewListener renderViewListener) {
        String str = "SurfaceRenderHelper_" + hashCode();
        this.f28468a = str;
        CustomHandler customHandler = new CustomHandler(Looper.getMainLooper());
        this.f28469b = customHandler;
        this.f28470c = renderViewListener;
        if (surface == null) {
            LiteavLog.w(str, "surface is null.");
        } else {
            this.f28471d = surface;
            customHandler.post(b.a(this, surface));
        }
    }

    public static /* synthetic */ void a(a aVar, Surface surface) {
        LiteavLog.i(aVar.f28468a, "construct,surface=".concat(String.valueOf(surface)));
        RenderViewHelperInterface.RenderViewListener renderViewListener = aVar.f28470c;
        if (renderViewListener != null) {
            renderViewListener.onSurfaceChanged(surface, false);
        }
    }

    public static /* synthetic */ void b(a aVar) {
        LiteavLog.i(aVar.f28468a, "release,mSurface=" + aVar.f28471d);
        if (aVar.f28471d == null) {
            return;
        }
        RenderViewHelperInterface.RenderViewListener renderViewListener = aVar.f28470c;
        if (renderViewListener != null) {
            renderViewListener.onSurfaceDestroy();
        }
        aVar.f28471d = null;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void checkViewAvailability() {
        this.f28469b.post(d.a(this));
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
        this.f28469b.post(c.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void updateVideoFrameInfo(GLConstants.GLScaleType gLScaleType, int i16, int i17, boolean z16) {
    }

    public static /* synthetic */ void a(a aVar) {
        Surface surface = aVar.f28471d;
        if (surface == null) {
            LiteavLog.i(aVar.f28468a, "view is not available when surface is null");
        } else {
            if (surface.isValid()) {
                return;
            }
            LiteavLog.i(aVar.f28468a, "view is not available when %s is not valid", aVar.f28471d);
        }
    }
}
