package com.tencent.tav.decoder;

import android.graphics.PointF;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Surface;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.logger.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes13.dex */
public class RenderContext implements IDecoderTrack.SurfaceCreator {
    private static final int EGL_OPENGL_ES2_BIT = 4;
    private static final int EGL_RECORDABLE_ANDROID = 12610;
    private static final String TAG = "RenderContext";
    private EGLContext _eglContext;
    private HashMap<Surface, String> activeSurfaceCache;
    private EGLConfig eglConfig;
    private EGLDisplay eglDisplay;
    private EGLSurface eglSurface;
    private HashMap<String, Surface> freeSurfaceCache;
    private CGRect glViewportRect;
    private int height;
    private boolean isSharedContext;
    private boolean pBufferEnable;
    private RenderContextParams params;
    private volatile boolean released;
    private List<Surface> releasingSurfaceCache;
    private Surface surface;
    private HandlerThread textureProcessThread;
    private long threadId;
    private HashMap<Surface, VideoTexture> videoTextureMap;
    private int width;

    public RenderContext(int i16, int i17) {
        this(i16, i17, null);
    }

    public static boolean checkEglActionSuccess(String str) {
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = false;
        while (true) {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                break;
            }
            Logger.e(TAG, str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
            sb6.append(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
            z16 = true;
        }
        if (z16) {
            new RuntimeException("EGL error encountered (see log): " + sb6.toString());
        }
        return !z16;
    }

    public static void checkEglError(String str) {
        checkEglActionSuccess(str);
    }

    private void checkThread() {
        if (this.threadId != Thread.currentThread().getId()) {
            Logger.e(TAG, "\u7ebf\u7a0b\u4e0d\u5bf9\uff0c\u6ce8\u610fEGL\u76f8\u5173\u7684\u6cc4\u9732\u95ee\u9898\uff01threadId = " + this.threadId + ", Thread.currentThread() name = " + Thread.currentThread().getName(), new RuntimeException());
        }
    }

    private void createEGLSurface() {
        if (this.textureProcessThread == null) {
            HandlerThread handlerThread = new HandlerThread("RenderContext_TextureRenderThread");
            this.textureProcessThread = handlerThread;
            handlerThread.start();
        }
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.eglDisplay, eGLSurface);
            this.eglSurface = EGL14.EGL_NO_SURFACE;
        }
        Surface surface = this.surface;
        if (surface == null) {
            this.eglSurface = EGL14.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, this.width, 12374, this.height, 12344}, 0);
        } else {
            this.eglSurface = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, surface, new int[]{12344}, 0);
        }
    }

    public static int createTexture(int i16) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i17 = iArr[0];
        GLES20.glBindTexture(i16, i17);
        checkEglError("glBindTexture mTextureID");
        GLES20.glTexParameterf(i16, 10241, 9729.0f);
        GLES20.glTexParameterf(i16, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameteri(i16, 10242, 33071);
        GLES20.glTexParameteri(i16, 10243, 33071);
        checkEglError("glTexParameter");
        return i17;
    }

    private synchronized void eglSetup(EGLContext eGLContext) {
        EGLDisplay eGLDisplayEglGetDisplay;
        this.threadId = Thread.currentThread().getId();
        if (this.released) {
            return;
        }
        try {
            eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.eglDisplay = eGLDisplayEglGetDisplay;
        } catch (Error | Exception unused) {
        }
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            new RuntimeException("unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.eglDisplay = null;
            new RuntimeException("unable to initialize EGL14");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.eglDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            return;
        }
        int[] iArr2 = {12440, 2, 12344};
        if (eGLContext != null) {
            this.isSharedContext = true;
            this._eglContext = EGL14.eglCreateContext(this.eglDisplay, eGLConfigArr[0], eGLContext, iArr2, 0);
            checkEglError("eglCreateContext");
            if (this._eglContext == null) {
                new RuntimeException("null context");
                return;
            }
        } else {
            this._eglContext = EGL14.eglCreateContext(this.eglDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, iArr2, 0);
            checkEglError("eglCreateContext");
            if (this._eglContext == null) {
                new RuntimeException("null context");
                return;
            }
        }
        this.eglConfig = eGLConfigArr[0];
        createEGLSurface();
        if (checkEglActionSuccess("eglCreateWindowSurface")) {
            this.pBufferEnable = true;
        }
        if (this.eglSurface == null) {
            new RuntimeException("surface was null");
        }
    }

    private synchronized int loadShader(int i16, String str) {
        int i17 = 0;
        if (this.released) {
            return 0;
        }
        int iGlCreateShader = GLES20.glCreateShader(i16);
        checkEglError("glCreateShader type=" + i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            Logger.e(TAG, "Could not compile shader " + i16 + ":");
            StringBuilder sb6 = new StringBuilder(" ");
            sb6.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
            Logger.e(TAG, sb6.toString());
            GLES20.glDeleteShader(iGlCreateShader);
        } else {
            i17 = iGlCreateShader;
        }
        return i17;
    }

    private synchronized void release(Surface surface) {
        checkThread();
        if (surface == null) {
            return;
        }
        if (this.videoTextureMap.containsKey(surface)) {
            this.videoTextureMap.remove(surface).release();
        }
        surface.release();
    }

    private void releaseReleadingSurface() {
        checkThread();
        for (int i16 = 0; i16 < this.releasingSurfaceCache.size(); i16++) {
            release(this.releasingSurfaceCache.remove(i16));
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack.SurfaceCreator
    public synchronized Surface createOutputSurface(int i16, int i17, int i18) {
        Surface surfaceRemove;
        if (this.released) {
            return null;
        }
        checkThread();
        releaseReleadingSurface();
        String str = i16 + "*" + i17 + "-" + i18;
        if (this.freeSurfaceCache.containsKey(str) && (surfaceRemove = this.freeSurfaceCache.remove(str)) != null) {
            this.activeSurfaceCache.put(surfaceRemove, str);
            return surfaceRemove;
        }
        makeCurrent();
        VideoTexture videoTexture = new VideoTexture(i16, i17, 36197, i18, this.textureProcessThread);
        videoTexture.setRenderContext(this);
        Surface surface = new Surface(videoTexture.surfaceTexture());
        this.videoTextureMap.put(surface, videoTexture);
        this.activeSurfaceCache.put(surface, str);
        return surface;
    }

    public EGLContext eglContext() {
        return this._eglContext;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack.SurfaceCreator
    public synchronized void free(Surface surface) {
        Logger.i(TAG, "free " + Thread.currentThread().getId());
        if (surface == null) {
            return;
        }
        String strRemove = this.activeSurfaceCache.remove(surface);
        if (!TextUtils.isEmpty(strRemove)) {
            this.freeSurfaceCache.containsKey(strRemove);
        }
        this.releasingSurfaceCache.add(surface);
    }

    public long getEglSurfaceHandle() {
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != null) {
            return eGLSurface.getNativeHandle();
        }
        return 0L;
    }

    public CGRect getGlViewportRect() {
        return this.glViewportRect;
    }

    public RenderContextParams getParams() {
        return this.params;
    }

    public int height() {
        return this.height;
    }

    public boolean isPBufferEnable() {
        return this.pBufferEnable;
    }

    public synchronized void makeCurrent() {
        makeCurrent(false);
    }

    public void setHeight(int i16) {
        this.height = i16;
    }

    public void setParams(RenderContextParams renderContextParams) {
        this.params = renderContextParams;
    }

    public synchronized void setPresentationTime(long j16) {
        if (this.released) {
            return;
        }
        if (this.surface != null) {
            EGLExt.eglPresentationTimeANDROID(this.eglDisplay, this.eglSurface, j16 * 1000);
        }
    }

    public void setSurface(Surface surface) {
        this.surface = surface;
        createEGLSurface();
        makeCurrent();
    }

    public void setWidth(int i16) {
        this.width = i16;
    }

    public synchronized boolean swapBuffers() {
        checkThread();
        if (this.released) {
            return false;
        }
        return EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);
    }

    public String toString() {
        return "RenderContext{_eglContext=" + this._eglContext + ", isSharedContext=" + this.isSharedContext + ", released=" + this.released + '}';
    }

    public void updateViewport(CGRect cGRect) {
        PointF pointF;
        CGSize cGSize;
        if (cGRect == null || (pointF = cGRect.origin) == null || (cGSize = cGRect.size) == null) {
            return;
        }
        this.glViewportRect = cGRect;
        updateViewport((int) pointF.x, (int) pointF.y, (int) cGSize.width, (int) cGSize.height);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack.SurfaceCreator
    public synchronized VideoTexture videoTextureForSurface(Surface surface) {
        return this.videoTextureMap.get(surface);
    }

    public int width() {
        return this.width;
    }

    public RenderContext(int i16, int i17, Surface surface) {
        this(i16, i17, surface, null);
    }

    public RenderContext(int i16, int i17, Surface surface, EGLContext eGLContext) {
        this.eglSurface = EGL14.EGL_NO_SURFACE;
        this.isSharedContext = false;
        this.released = false;
        this.threadId = -1L;
        this.pBufferEnable = false;
        this.videoTextureMap = new HashMap<>();
        this.activeSurfaceCache = new HashMap<>();
        this.freeSurfaceCache = new HashMap<>();
        this.releasingSurfaceCache = new ArrayList();
        this.surface = surface;
        this.width = i16;
        this.height = i17;
        eglSetup(eGLContext);
        makeCurrent();
    }

    public synchronized void makeCurrent(boolean z16) {
        checkThread();
        if (this.released) {
            return;
        }
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglSurface;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this._eglContext)) {
            checkEglError("eglMakeCurrent failed");
            if (z16) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
        }
    }

    public void updateViewport(int i16, int i17, int i18, int i19) {
        makeCurrent();
        GLES20.glViewport(i16, i17, i18, i19);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[Catch: all -> 0x0097, TryCatch #1 {, blocks: (B:3:0x0001, B:7:0x000a, B:8:0x001d, B:10:0x0023, B:11:0x002d, B:12:0x0037, B:14:0x003d, B:15:0x0047, B:16:0x004c, B:18:0x0058, B:19:0x0061, B:21:0x006c, B:27:0x0085, B:29:0x0089, B:30:0x008c, B:24:0x0075, B:26:0x007e), top: B:36:0x0001, inners: #3 }] */
    @Override // com.tencent.tav.decoder.IDecoderTrack.SurfaceCreator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void release() {
        /*
            r3 = this;
            monitor-enter(r3)
            r3.checkThread()     // Catch: java.lang.Throwable -> L97
            boolean r0 = r3.released     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto La
            monitor-exit(r3)
            return
        La:
            r3.makeCurrent()     // Catch: java.lang.Throwable -> L97
            r0 = 1
            r3.released = r0     // Catch: java.lang.Throwable -> L97
            r3.releaseReleadingSurface()     // Catch: java.lang.Throwable -> L97
            java.util.HashMap<android.view.Surface, com.tencent.tav.decoder.VideoTexture> r0 = r3.videoTextureMap     // Catch: java.lang.Throwable -> L97
            java.util.Set r0 = r0.keySet()     // Catch: java.lang.Throwable -> L97
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L97
        L1d:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L97
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L97
            android.view.Surface r1 = (android.view.Surface) r1     // Catch: java.lang.Throwable -> L97
            r1.release()     // Catch: java.lang.Throwable -> L97
            goto L1d
        L2d:
            java.util.HashMap<android.view.Surface, com.tencent.tav.decoder.VideoTexture> r0 = r3.videoTextureMap     // Catch: java.lang.Throwable -> L97
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L97
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L97
        L37:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L97
            if (r1 == 0) goto L47
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L97
            com.tencent.tav.decoder.VideoTexture r1 = (com.tencent.tav.decoder.VideoTexture) r1     // Catch: java.lang.Throwable -> L97
            r1.release()     // Catch: java.lang.Throwable -> L97
            goto L37
        L47:
            java.util.HashMap<android.view.Surface, com.tencent.tav.decoder.VideoTexture> r0 = r3.videoTextureMap     // Catch: java.lang.Throwable -> L97
            r0.clear()     // Catch: java.lang.Throwable -> L97
            android.opengl.EGLContext r0 = android.opengl.EGL14.eglGetCurrentContext()     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGLContext r1 = r3._eglContext     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            if (r0 == 0) goto L61
            android.opengl.EGLDisplay r0 = r3.eglDisplay     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGLSurface r1 = android.opengl.EGL14.EGL_NO_SURFACE     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGLContext r2 = android.opengl.EGL14.EGL_NO_CONTEXT     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGL14.eglMakeCurrent(r0, r1, r1, r2)     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
        L61:
            android.opengl.EGLDisplay r0 = r3.eglDisplay     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGLSurface r1 = r3.eglSurface     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGL14.eglDestroySurface(r0, r1)     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            boolean r0 = r3.isSharedContext     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            if (r0 != 0) goto L85
            android.opengl.EGLDisplay r0 = r3.eglDisplay     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGLContext r1 = r3._eglContext     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            android.opengl.EGL14.eglDestroyContext(r0, r1)     // Catch: java.lang.Error -> L74 java.lang.Exception -> L7d java.lang.Throwable -> L97
            goto L85
        L74:
            r0 = move-exception
            java.lang.String r1 = "RenderContext"
            java.lang.String r2 = "release"
            com.tencent.tav.decoder.logger.Logger.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L97
            goto L85
        L7d:
            r0 = move-exception
            java.lang.String r1 = "RenderContext"
            java.lang.String r2 = "release"
            com.tencent.tav.decoder.logger.Logger.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L97
        L85:
            android.os.HandlerThread r0 = r3.textureProcessThread     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L8c
            r0.quitSafely()     // Catch: java.lang.Throwable -> L97
        L8c:
            r0 = 0
            r3.eglDisplay = r0     // Catch: java.lang.Throwable -> L97
            r3._eglContext = r0     // Catch: java.lang.Throwable -> L97
            r3.eglSurface = r0     // Catch: java.lang.Throwable -> L97
            r3.surface = r0     // Catch: java.lang.Throwable -> L97
            monitor-exit(r3)
            return
        L97:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.decoder.RenderContext.release():void");
    }
}
