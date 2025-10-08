package org.libpag;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;

/* loaded from: classes12.dex */
public class PAGSurface {

    /* renamed from: a, reason: collision with root package name */
    private Surface f321623a = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f321624b = false;

    /* renamed from: c, reason: collision with root package name */
    private int f321625c = 0;
    long nativeSurface;

    static {
        fn5.a.a("pag");
        nativeInit();
    }

    private PAGSurface(long j16) {
        this.nativeSurface = j16;
    }

    public static PAGSurface FromSurface(Surface surface) {
        return FromSurface(surface, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture) {
        return FromSurfaceTexture(surfaceTexture, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromTexture(int i16, int i17, int i18) {
        return FromTexture(i16, i17, i18, false);
    }

    public static PAGSurface FromTextureForAsyncThread(int i16, int i17, int i18) {
        return FromTextureForAsyncThread(i16, i17, i18, false);
    }

    public static PAGSurface MakeOffscreen(int i16, int i17) {
        long jSetupOffscreen = SetupOffscreen(i16, i17);
        if (jSetupOffscreen == 0) {
            return null;
        }
        return new PAGSurface(jSetupOffscreen);
    }

    private static native long SetupFromSurfaceWithGLContext(Surface surface, long j16);

    public static native long SetupFromTexture(int i16, int i17, int i18, boolean z16, boolean z17);

    private static native long SetupOffscreen(int i16, int i17);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean clearAll();

    public native boolean copyPixelsTo(Bitmap bitmap);

    public void finalize() {
        nativeFinalize();
    }

    public native void freeCache();

    public native int height();

    public Bitmap makeSnapshot() {
        Pair pairA = a.a(width(), height(), true);
        if (pairA.first == null) {
            return null;
        }
        Object obj = pairA.second;
        if (obj != null && Build.VERSION.SDK_INT >= 26) {
            ((HardwareBuffer) obj).close();
        }
        if (copyPixelsTo((Bitmap) pairA.first)) {
            return (Bitmap) pairA.first;
        }
        return null;
    }

    public void release() {
        Surface surface;
        freeCache();
        if (this.f321624b && (surface = this.f321623a) != null) {
            surface.release();
        }
        nativeRelease();
    }

    public native void updateSize();

    public native int width();

    public static PAGSurface FromSurface(Surface surface, EGLContext eGLContext) {
        if (surface == null) {
            return null;
        }
        long jSetupFromSurfaceWithGLContext = SetupFromSurfaceWithGLContext(surface, (eGLContext == null || eGLContext == EGL14.EGL_NO_CONTEXT) ? 0L : eGLContext.getNativeHandle());
        if (jSetupFromSurfaceWithGLContext == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromSurfaceWithGLContext);
        pAGSurface.f321623a = surface;
        return pAGSurface;
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture, EGLContext eGLContext) {
        if (surfaceTexture == null) {
            return null;
        }
        PAGSurface pAGSurfaceFromSurface = FromSurface(new Surface(surfaceTexture), eGLContext);
        if (pAGSurfaceFromSurface != null) {
            pAGSurfaceFromSurface.f321624b = true;
        }
        return pAGSurfaceFromSurface;
    }

    public static PAGSurface FromTexture(int i16, int i17, int i18, boolean z16) {
        long jSetupFromTexture = SetupFromTexture(i16, i17, i18, z16, false);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.f321625c = i16;
        return pAGSurface;
    }

    public static PAGSurface FromTextureForAsyncThread(int i16, int i17, int i18, boolean z16) {
        long jSetupFromTexture = SetupFromTexture(i16, i17, i18, z16, true);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.f321625c = i16;
        return pAGSurface;
    }
}
