package com.tencent.maas.camstudio;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.facebook.jni.HybridData;
import com.tencent.maas.base.Vec2;
import io.clipworks.corekit.NativeLogger;
import ls0.w2;

/* loaded from: classes6.dex */
public class MJCaptureSession {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29421a;
    private final HybridData mHybridData = initHybrid();

    public MJCaptureSession(boolean z16, yf.c cVar, t0 t0Var) {
        this.f29421a = false;
        if (t0Var != null) {
            nativeOpenCamera(z16, cVar.f435278d);
            boolean zNativeCanUseNativeCamera = nativeCanUseNativeCamera();
            this.f29421a = zNativeCanUseNativeCamera;
            NativeLogger.info("MJCaptureSession", "canUseNativeCamera: " + zNativeCanUseNativeCamera);
            if (zNativeCanUseNativeCamera) {
                Vec2 vec2NativeGetCaptureSize = nativeGetCaptureSize();
                int i16 = (int) vec2NativeGetCaptureSize.f29312x;
                int i17 = (int) vec2NativeGetCaptureSize.f29313y;
                if (i16 <= 0 || i17 <= 0) {
                    NativeLogger.error("MJCaptureSession", "Invalid capture size: " + i16 + "x" + i17);
                    this.f29421a = false;
                    return;
                }
                w2.f300115t = i16;
                w2.f300116u = i17;
                SurfaceTexture surfaceTexture = w2.f300107i;
                if (surfaceTexture != null) {
                    surfaceTexture.setDefaultBufferSize(i16, i17);
                }
                NativeLogger.info("MJCaptureSession", "captureWidth " + i16 + " capture height " + i17);
                boolean zNativeCameraAddOutput = zNativeCanUseNativeCamera & nativeCameraAddOutput(w2.f300112q);
                this.f29421a = zNativeCameraAddOutput;
                nativeStartRunning();
                this.f29421a = zNativeCameraAddOutput & nativeCanUseNativeCamera();
            }
        }
    }

    private native HybridData initHybrid();

    private native boolean nativeCameraAddOutput(Surface surface);

    private native boolean nativeCanUseNativeCamera();

    private native Vec2 nativeGetCaptureSize();

    private native boolean nativeOpenCamera(boolean z16, int i16);

    private native void nativeStartRunning();

    public void a() {
        this.mHybridData.resetNative();
    }

    public void b() {
        nativeStartRunning();
    }
}
