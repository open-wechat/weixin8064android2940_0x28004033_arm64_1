package com.tencent.liteav.videoproducer.capture.a;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.g;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface;
import com.tencent.liteav.videoproducer.capture.CameraEventCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class a extends CameraControllerInterface implements Camera.ErrorCallback {

    /* renamed from: b, reason: collision with root package name */
    private Camera f28548b;

    /* renamed from: f, reason: collision with root package name */
    private SurfaceTexture f28552f;

    /* renamed from: g, reason: collision with root package name */
    private Size f28553g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f28554h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f28555i;

    /* renamed from: l, reason: collision with root package name */
    private CameraEventCallback f28558l;

    /* renamed from: n, reason: collision with root package name */
    private float f28560n;

    /* renamed from: a, reason: collision with root package name */
    private boolean f28547a = true;

    /* renamed from: c, reason: collision with root package name */
    private k f28549c = k.NORMAL;

    /* renamed from: d, reason: collision with root package name */
    private k f28550d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f28551e = true;

    /* renamed from: j, reason: collision with root package name */
    private boolean f28556j = true;

    /* renamed from: k, reason: collision with root package name */
    private int f28557k = 0;

    /* renamed from: m, reason: collision with root package name */
    private boolean f28559m = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f28561o = false;

    /* renamed from: p, reason: collision with root package name */
    private float f28562p = 0.0f;

    /* renamed from: q, reason: collision with root package name */
    private final Camera.AutoFocusCallback f28563q = b.a();

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableCameraFpsCorrectionLogic(boolean z16) {
        this.f28551e = z16;
        LiteavLog.i("CameraController", "set enable camera fps correction logic value is:".concat(String.valueOf(z16)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableTapToFocus(boolean z16) {
        Camera.Parameters parametersA;
        this.f28556j = z16;
        if (this.f28548b == null || (parametersA = a()) == null) {
            return;
        }
        try {
            a(parametersA, z16);
            this.f28548b.setParameters(parametersA);
        } catch (Throwable th6) {
            LiteavLog.e("CameraController", "enableTapToFocus failed.", th6);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final k getCameraSystemRotation() {
        return this.f28549c;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getCameraSystemRotationValue() {
        return this.f28549c.mValue;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getMaxZoom() {
        int i16 = this.f28557k;
        if (i16 != 0) {
            return i16;
        }
        if (this.f28548b != null) {
            Camera.Parameters parametersA = a();
            if (parametersA == null) {
                return this.f28557k;
            }
            if (parametersA.getMaxZoom() > 0 && parametersA.isZoomSupported()) {
                this.f28557k = parametersA.getMaxZoom();
            }
        }
        return this.f28557k;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final Size getPreviewSize() {
        return this.f28553g;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCameraAutoFocusFaceModeSupported() {
        Camera.Parameters parametersA;
        return (this.f28548b == null || (parametersA = a()) == null || parametersA.getMaxNumDetectedFaces() <= 0) ? false : true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCameraFocusPositionInPreviewSupported() {
        return this.f28554h;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCurrentPreviewSizeAspectRatioMatch(int i16, int i17, boolean z16) {
        if (this.f28548b != null) {
            Camera.Parameters parametersA = a();
            if (parametersA == null) {
                return true;
            }
            k kVar = this.f28550d;
            if (kVar == null) {
                kVar = this.f28549c;
            }
            Size sizeA = a(parametersA, kVar, i16, i17);
            if (sizeA != null) {
                int i18 = sizeA.width * sizeA.height;
                Size size = this.f28553g;
                z = i18 <= size.height * size.width;
                if (z16 && Math.abs(sizeA.aspectRatio() - this.f28553g.aspectRatio()) > 0.001d) {
                    z = false;
                }
            }
        }
        LiteavLog.i("CameraController", "isCurrentPreviewSizeAspectRatioMatch : ".concat(String.valueOf(z)));
        return z;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isTorchSupported() {
        Camera.Parameters parametersA;
        List<String> supportedFlashModes;
        return (this.f28548b == null || (parametersA = a()) == null || (supportedFlashModes = parametersA.getSupportedFlashModes()) == null || !supportedFlashModes.contains("torch")) ? false : true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isZoomSupported() {
        Camera.Parameters parametersA;
        return this.f28548b != null && (parametersA = a()) != null && parametersA.getMaxZoom() > 0 && parametersA.isZoomSupported();
    }

    @Override // android.hardware.Camera.ErrorCallback
    public final void onError(int i16, Camera camera) {
        LiteavLog.e("CameraController", "onError, error:".concat(String.valueOf(i16)));
        if (i16 == 1 || i16 == 2 || i16 == 100) {
            int i17 = i16 != 2 ? i16 == 100 ? 3 : 0 : 1;
            CameraEventCallback cameraEventCallback = this.f28558l;
            if (cameraEventCallback != null) {
                cameraEventCallback.onCameraError(this, i17);
            }
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setCameraRotationCorrectionValue(int i16) {
        this.f28550d = k.b(i16) ? k.a(i16) : null;
        LiteavLog.i("CameraController", "camera rotation correction is " + this.f28550d);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setExposureCompensation(float f16) {
        this.f28560n = f16;
        this.f28559m = true;
        if (this.f28548b == null) {
            return;
        }
        this.f28559m = false;
        Camera.Parameters parametersA = a();
        if (parametersA == null) {
            return;
        }
        parametersA.setExposureCompensation(a(parametersA, f16));
        try {
            this.f28548b.setParameters(parametersA);
        } catch (Throwable th6) {
            LiteavLog.e("CameraController", "set exposure compensation failed.", th6);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setZoom(float f16) {
        this.f28562p = f16;
        this.f28561o = true;
        if (this.f28548b == null) {
            return;
        }
        this.f28561o = false;
        Camera.Parameters parametersA = a();
        if (parametersA == null) {
            return;
        }
        if (parametersA.getMaxZoom() <= 0 || !parametersA.isZoomSupported()) {
            LiteavLog.i("CameraController", "camera doesn't support zoom!");
            return;
        }
        int maxZoom = parametersA.getMaxZoom();
        try {
            parametersA.setZoom(g.a(Math.round(f16 * maxZoom), 0, maxZoom));
            this.f28548b.setParameters(parametersA);
        } catch (Throwable th6) {
            LiteavLog.e("CameraController", "set zoom failed.", th6);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void startAutoFocusAtPosition(int i16, int i17) {
        if (!this.f28556j || this.f28548b == null) {
            return;
        }
        if (i16 >= 0) {
            Size size = this.f28553g;
            if (i16 < size.width && i17 >= 0 && i17 < size.height) {
                LiteavLog.i("CameraController", "Start auto focus at (%d, %d)", Integer.valueOf(i16), Integer.valueOf(i17));
                try {
                    this.f28548b.cancelAutoFocus();
                    Camera.Parameters parametersA = a();
                    if (parametersA == null) {
                        return;
                    }
                    if (this.f28554h) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new Camera.Area(a(i16, i17, 2.0f), 1000));
                        parametersA.setFocusAreas(arrayList);
                    }
                    if (this.f28555i) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new Camera.Area(a(i16, i17, 3.0f), 1000));
                        parametersA.setMeteringAreas(arrayList2);
                    }
                    try {
                        this.f28548b.setParameters(parametersA);
                        this.f28548b.autoFocus(this.f28563q);
                        return;
                    } catch (Throwable th6) {
                        LiteavLog.e("CameraController", "auto focus failed.", th6);
                        return;
                    }
                } catch (Throwable th7) {
                    LiteavLog.e("CameraController", "cancel auto focus failed.", th7);
                    return;
                }
            }
        }
        LiteavLog.w("CameraController", "Start auto focus at (%d, %d) invalid ", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0161 A[Catch: all -> 0x01a6, TryCatch #0 {all -> 0x01a6, blocks: (B:5:0x0013, B:7:0x0017, B:8:0x001e, B:11:0x0073, B:15:0x00a1, B:19:0x00ac, B:21:0x00b7, B:23:0x00c1, B:25:0x00c7, B:26:0x00da, B:28:0x00de, B:29:0x00e9, B:31:0x0106, B:37:0x014e, B:38:0x0157, B:40:0x0161, B:42:0x0178, B:41:0x016f, B:32:0x0116, B:34:0x0137, B:36:0x0146, B:43:0x019e, B:44:0x01a5), top: B:48:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016f A[Catch: all -> 0x01a6, TryCatch #0 {all -> 0x01a6, blocks: (B:5:0x0013, B:7:0x0017, B:8:0x001e, B:11:0x0073, B:15:0x00a1, B:19:0x00ac, B:21:0x00b7, B:23:0x00c1, B:25:0x00c7, B:26:0x00da, B:28:0x00de, B:29:0x00e9, B:31:0x0106, B:37:0x014e, B:38:0x0157, B:40:0x0161, B:42:0x0178, B:41:0x016f, B:32:0x0116, B:34:0x0137, B:36:0x0146, B:43:0x019e, B:44:0x01a5), top: B:48:0x000f }] */
    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startCapture(com.tencent.liteav.videoproducer.capture.CameraCaptureParams r19, android.graphics.SurfaceTexture r20, com.tencent.liteav.videoproducer.capture.CameraEventCallback r21) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.capture.a.a.startCapture(com.tencent.liteav.videoproducer.capture.CameraCaptureParams, android.graphics.SurfaceTexture, com.tencent.liteav.videoproducer.capture.CameraEventCallback):boolean");
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void stopCapture() {
        LiteavLog.i("CameraController", "stopCapture");
        try {
            Camera camera = this.f28548b;
            if (camera != null) {
                camera.setErrorCallback(null);
                this.f28548b.stopPreview();
                ie0.a.j(this.f28548b, "com/tencent/liteav/videoproducer/capture/a/a", "stopCapture", "()V", "android/hardware/Camera", "release", "()V");
                this.f28548b = null;
            }
        } catch (Throwable th6) {
            LiteavLog.e("CameraController", "closeCamera fail, Exception:".concat(String.valueOf(th6)));
        }
        this.f28552f = null;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void turnOnTorch(boolean z16) {
        List<String> supportedFlashModes;
        if (this.f28548b == null) {
            return;
        }
        String str = z16 ? "torch" : "off";
        Camera.Parameters parametersA = a();
        if (parametersA == null || (supportedFlashModes = parametersA.getSupportedFlashModes()) == null || !supportedFlashModes.contains(str)) {
            return;
        }
        try {
            parametersA.setFlashMode(str);
            this.f28548b.setParameters(parametersA);
        } catch (Throwable th6) {
            LiteavLog.e("CameraController", "enable torch failed.", th6);
        }
    }

    private Rect a(float f16, float f17, float f18) {
        int i16 = (int) (f18 * 200.0f);
        Size size = this.f28553g;
        int i17 = (int) (((f16 / size.width) * 2000.0f) - 1000.0f);
        int i18 = (int) (((f17 / size.height) * 2000.0f) - 1000.0f);
        int i19 = i16 / 2;
        int iA = g.a(i17 - i19, -1000, 1000);
        int iA2 = g.a(iA + i16, -1000, 1000);
        int iA3 = g.a(i18 - i19, -1000, 1000);
        return new Rect(iA, iA3, iA2, g.a(i16 + iA3, -1000, 1000));
    }

    private static int a(Camera.Parameters parameters, float f16) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        if (minExposureCompensation == 0 && maxExposureCompensation == 0) {
            LiteavLog.i("CameraController", "camera doesn't support exposure compensation");
            return minExposureCompensation;
        }
        com.tencent.liteav.base.a.a.a();
        return g.a((int) (g.a(f16, -1.0f) * maxExposureCompensation), minExposureCompensation, maxExposureCompensation);
    }

    private static int a(boolean z16, Camera.CameraInfo cameraInfo) {
        int i16 = -1;
        int i17 = -1;
        for (int i18 = 0; i18 < Camera.getNumberOfCameras(); i18++) {
            Camera.getCameraInfo(i18, cameraInfo);
            LiteavLog.i("CameraController", "get camera info, index: " + i18 + ", facing: " + cameraInfo.facing);
            if (i16 == -1 && cameraInfo.facing == 1) {
                i16 = i18;
            } else if (i17 == -1 && cameraInfo.facing == 0) {
                i17 = i18;
            }
        }
        if (!z16 ? i17 != -1 : i16 == -1) {
            i16 = i17;
        }
        Camera.getCameraInfo(i16, cameraInfo);
        return i16;
    }

    private static Size a(Camera.Parameters parameters, k kVar, int i16, int i17) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes != null) {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new Size(size.width, size.height));
            }
        }
        return com.tencent.liteav.videoproducer.capture.b.a(arrayList, kVar, i16, i17);
    }

    private static void a(Camera.Parameters parameters, boolean z16) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            return;
        }
        if (z16 && supportedFocusModes.contains("auto")) {
            parameters.setFocusMode("auto");
            LiteavLog.i("CameraController", "set focus mode to auto");
        } else if (supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
            LiteavLog.i("CameraController", "set focus mode to continuous-video");
        }
    }

    private int a(int i16) {
        Camera.Parameters parametersA = a();
        if (parametersA == null) {
            return 1;
        }
        List<Integer> supportedPreviewFrameRates = parametersA.getSupportedPreviewFrameRates();
        if (supportedPreviewFrameRates != null && !supportedPreviewFrameRates.isEmpty()) {
            int iIntValue = supportedPreviewFrameRates.get(0).intValue();
            Iterator<Integer> it = supportedPreviewFrameRates.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (Math.abs(i16 - iIntValue2) < Math.abs(i16 - iIntValue)) {
                    iIntValue = iIntValue2;
                }
            }
            LiteavLog.i("CameraController", "best matched frame rate: %d", Integer.valueOf(iIntValue));
            return iIntValue;
        }
        LiteavLog.e("CameraController", "supported preview frame rates is empty");
        return 1;
    }

    private Camera.Parameters a() {
        try {
            Camera camera = this.f28548b;
            if (camera != null) {
                return camera.getParameters();
            }
            return null;
        } catch (Throwable th6) {
            LiteavLog.e("CameraController", "getCameraParameters failed.", th6);
            return null;
        }
    }

    private static com.tencent.liteav.videoproducer.a.a[] a(List<int[]> list) {
        if (list == null || list.size() <= 0) {
            return new com.tencent.liteav.videoproducer.a.a[0];
        }
        com.tencent.liteav.videoproducer.a.a[] aVarArr = new com.tencent.liteav.videoproducer.a.a[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            int[] iArr = list.get(i16);
            if (iArr != null && iArr.length >= 2) {
                aVarArr[i16] = new com.tencent.liteav.videoproducer.a.a(iArr[0], iArr[1]);
            }
        }
        return aVarArr;
    }
}
