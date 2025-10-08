package com.tencent.mm.rfx.inner;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public class RfxVideoSurface implements SurfaceTexture.OnFrameAvailableListener {
    private static int HandlerThreadCount;
    private static final Object handlerLock = new Object();
    private static HandlerThread handlerThread;
    private Surface outputSurface;
    private SurfaceTexture surfaceTexture;
    private int width = 0;
    private int height = 0;
    private final Object frameSyncObject = new Object();
    private boolean frameAvailable = false;
    private boolean released = false;
    private int retainCount = 1;

    private static RfxVideoSurface Make(int i16, int i17) {
        RfxVideoSurface rfxVideoSurface = new RfxVideoSurface();
        rfxVideoSurface.width = i16;
        rfxVideoSurface.height = i17;
        synchronized (handlerLock) {
            StartHandlerThread();
            if (Build.VERSION.SDK_INT >= 26) {
                rfxVideoSurface.surfaceTexture = new SurfaceTexture(false);
            } else {
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                rfxVideoSurface.surfaceTexture = surfaceTexture;
                surfaceTexture.detachFromGLContext();
            }
            rfxVideoSurface.surfaceTexture.setOnFrameAvailableListener(rfxVideoSurface, new Handler(handlerThread.getLooper()));
        }
        rfxVideoSurface.outputSurface = new Surface(rfxVideoSurface.surfaceTexture);
        return rfxVideoSurface;
    }

    private static synchronized void StartHandlerThread() {
        HandlerThreadCount++;
        if (handlerThread == null) {
            HandlerThread handlerThread2 = new HandlerThread("rfxpag_VideoSurface");
            handlerThread = handlerThread2;
            handlerThread2.start();
        }
    }

    private boolean attachToGLContext(int i16) {
        try {
            this.surfaceTexture.attachToGLContext(i16);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void reflectLooper() throws IllegalAccessException, NoSuchFieldException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        Class<?>[] declaredClasses = SurfaceTexture.class.getDeclaredClasses();
        int length = declaredClasses.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                cls = null;
                break;
            }
            cls = declaredClasses[i16];
            if (cls.getName().toLowerCase().contains("handler")) {
                break;
            } else {
                i16++;
            }
        }
        if (cls == null) {
            return;
        }
        try {
            Object objNewInstance = cls.getConstructor(SurfaceTexture.class, Looper.class).newInstance(this.surfaceTexture, handlerThread.getLooper());
            Field declaredField = this.surfaceTexture.getClass().getDeclaredField("mEventHandler");
            declaredField.setAccessible(true);
            declaredField.set(this.surfaceTexture, objNewInstance);
        } catch (Exception unused) {
        }
    }

    private boolean updateTexImage() {
        synchronized (this.frameSyncObject) {
            int i16 = 10;
            while (!this.frameAvailable && i16 > 0) {
                i16--;
                try {
                    this.frameSyncObject.wait(50L);
                } catch (InterruptedException unused) {
                }
            }
            this.frameAvailable = false;
            if (i16 == 0) {
                return false;
            }
            try {
                this.surfaceTexture.updateTexImage();
                return true;
            } catch (Exception unused2) {
                return false;
            }
        }
    }

    private int videoHeight() {
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        float fAbs = Math.abs(fArr[5]);
        return fAbs > 0.0f ? Math.round(this.height / (fAbs + ((fArr[13] - fAbs) * 2.0f))) : this.height;
    }

    private int videoWidth() {
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        float fAbs = Math.abs(fArr[0]);
        return fAbs > 0.0f ? Math.round(this.width / (fAbs + (fArr[12] * 2.0f))) : this.width;
    }

    public Surface getOutputSurface() {
        return this.outputSurface;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.frameSyncObject) {
            if (this.frameAvailable) {
                new RuntimeException("frameAvailable already set, frame could be dropped");
            } else {
                this.frameAvailable = true;
                this.frameSyncObject.notifyAll();
            }
        }
    }

    public void release() {
        int i16 = this.retainCount - 1;
        this.retainCount = i16;
        if (this.released || i16 > 0) {
            return;
        }
        this.released = true;
        synchronized (handlerLock) {
            int i17 = HandlerThreadCount - 1;
            HandlerThreadCount = i17;
            if (i17 == 0) {
                handlerThread.quit();
                handlerThread = null;
            }
        }
        Surface surface = this.outputSurface;
        if (surface != null) {
            surface.release();
            this.outputSurface = null;
        }
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.surfaceTexture = null;
        }
    }

    public void retain() {
        this.retainCount++;
    }
}
