package com.tencent.thumbplayer.tmediacodec.preload.glrender;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.hook.PreloadSurface;
import com.tencent.thumbplayer.tmediacodec.hook.PreloadSurfaceTexture;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes13.dex */
public class OutputSurface implements SurfaceTexture.OnFrameAvailableListener {
    static final int EGL_OPENGL_ES2_BIT = 4;
    static final String TAG = "OutputSurface";
    static final boolean VERBOSE = false;
    EGL10 mEGL;
    EGLContext mEGLContext;
    EGLDisplay mEGLDisplay;
    EGLSurface mEGLSurface;
    boolean mFrameAvailable;
    Object mFrameSyncObject = new Object();
    Surface mSurface;
    PreloadSurfaceTexture mSurfaceTexture;
    TextureRender mTextureRender;

    public OutputSurface(int i16, int i17) {
        if (i16 <= 0 || i17 <= 0) {
            throw new IllegalArgumentException();
        }
        eglSetup(i16, i17);
        makeCurrent();
        setup();
    }

    public void awaitNewImage() {
        synchronized (this.mFrameSyncObject) {
            while (!this.mFrameAvailable) {
                try {
                    this.mFrameSyncObject.wait(5000L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                if (!this.mFrameAvailable) {
                    throw new RuntimeException("Surface frame wait timed out");
                }
            }
            this.mFrameAvailable = false;
        }
        this.mTextureRender.checkGlError("before updateTexImage");
        this.mSurfaceTexture.updateTexImage();
    }

    public void changeFragmentShader(String str) {
        this.mTextureRender.changeFragmentShader(str);
    }

    public void checkEglError(String str) {
        boolean z16 = false;
        while (true) {
            int iEglGetError = this.mEGL.eglGetError();
            if (iEglGetError == 12288) {
                break;
            }
            Integer.toHexString(iEglGetError);
            z16 = true;
        }
        if (z16) {
            throw new RuntimeException("EGL error encountered (see log)");
        }
    }

    public void drawImage() {
        this.mTextureRender.drawFrame(this.mSurfaceTexture);
    }

    public void eglSetup(int i16, int i17) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.mEGL = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.mEGLDisplay = eGLDisplayEglGetDisplay;
        if (!this.mEGL.eglInitialize(eGLDisplayEglGetDisplay, null)) {
            throw new RuntimeException("unable to initialize EGL10");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.mEGL.eglChooseConfig(this.mEGLDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12339, 1, 12352, 4, 12344}, eGLConfigArr, 1, new int[1])) {
            throw new RuntimeException("unable to find RGB888+pbuffer EGL config");
        }
        this.mEGLContext = this.mEGL.eglCreateContext(this.mEGLDisplay, eGLConfigArr[0], EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        checkEglError("eglCreateContext");
        if (this.mEGLContext == null) {
            throw new RuntimeException("null context");
        }
        this.mEGLSurface = this.mEGL.eglCreatePbufferSurface(this.mEGLDisplay, eGLConfigArr[0], new int[]{12375, i16, 12374, i17, 12344});
        checkEglError("eglCreatePbufferSurface");
        if (this.mEGLSurface == null) {
            throw new RuntimeException("surface was null");
        }
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    public void makeCurrent() {
        if (this.mEGL == null) {
            throw new RuntimeException("not configured for makeCurrent");
        }
        checkEglError("before makeCurrent");
        EGL10 egl10 = this.mEGL;
        EGLDisplay eGLDisplay = this.mEGLDisplay;
        EGLSurface eGLSurface = this.mEGLSurface;
        if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.mEGLContext)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.mFrameSyncObject) {
            if (this.mFrameAvailable) {
                throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
            }
            this.mFrameAvailable = true;
            this.mFrameSyncObject.notifyAll();
        }
    }

    public void release() {
        EGL10 egl10 = this.mEGL;
        if (egl10 != null) {
            if (egl10.eglGetCurrentContext().equals(this.mEGLContext)) {
                EGL10 egl102 = this.mEGL;
                EGLDisplay eGLDisplay = this.mEGLDisplay;
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                egl102.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            }
            this.mEGL.eglDestroySurface(this.mEGLDisplay, this.mEGLSurface);
            this.mEGL.eglDestroyContext(this.mEGLDisplay, this.mEGLContext);
        }
        this.mSurface.release();
        this.mEGLDisplay = null;
        this.mEGLContext = null;
        this.mEGLSurface = null;
        this.mEGL = null;
        this.mTextureRender = null;
        this.mSurface = null;
        this.mSurfaceTexture = null;
    }

    public void setup() {
        TextureRender textureRender = new TextureRender();
        this.mTextureRender = textureRender;
        textureRender.surfaceCreated();
        PreloadSurfaceTexture preloadSurfaceTexture = new PreloadSurfaceTexture(this.mTextureRender.getTextureId());
        this.mSurfaceTexture = preloadSurfaceTexture;
        preloadSurfaceTexture.setActionCallback(new PreloadSurfaceTexture.ActionCallback() { // from class: com.tencent.thumbplayer.tmediacodec.preload.glrender.OutputSurface.1
            @Override // com.tencent.thumbplayer.tmediacodec.hook.PreloadSurfaceTexture.ActionCallback
            public void onReleased() {
                LogUtils.d(OutputSurface.TAG, "mSurfaceTexture:" + OutputSurface.this.mSurfaceTexture + " onReleased, release OutputSurface");
                OutputSurface.this.release();
            }
        });
        this.mSurfaceTexture.setOnFrameAvailableListener(this);
        this.mSurface = new PreloadSurface(this.mSurfaceTexture);
    }

    public OutputSurface() {
        setup();
    }
}
