package com.tencent.liteav.device;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.device.TXDeviceManager;

@JNINamespace("liteav::manager")
/* loaded from: classes14.dex */
public class TXDeviceManagerImpl implements TXDeviceManager {
    private long mNativeDeviceMgr;

    public static class CameraCaptureParam {
        private TXDeviceManager.TXCameraCaptureParam mParams;

        public CameraCaptureParam(TXDeviceManager.TXCameraCaptureParam tXCameraCaptureParam) {
            this.mParams = tXCameraCaptureParam;
        }

        public int getHeight() {
            return this.mParams.height;
        }

        public int getMode() {
            return TXDeviceManagerImpl.cameraCaptureModeAsInt(this.mParams.mode);
        }

        public int getWidth() {
            return this.mParams.width;
        }
    }

    public TXDeviceManagerImpl(long j16) {
        this.mNativeDeviceMgr = j16;
    }

    public static int audioRouteAsInt(TXDeviceManager.TXAudioRoute tXAudioRoute) {
        return (tXAudioRoute != TXDeviceManager.TXAudioRoute.TXAudioRouteSpeakerphone && tXAudioRoute == TXDeviceManager.TXAudioRoute.TXAudioRouteEarpiece) ? 1 : 0;
    }

    public static TXDeviceManager.TXAudioRoute audioRouteFromInt(int i16) {
        if (i16 != 0 && i16 == 1) {
            return TXDeviceManager.TXAudioRoute.TXAudioRouteEarpiece;
        }
        return TXDeviceManager.TXAudioRoute.TXAudioRouteSpeakerphone;
    }

    public static int cameraCaptureModeAsInt(TXDeviceManager.TXCameraCaptureMode tXCameraCaptureMode) {
        if (tXCameraCaptureMode == TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyAuto) {
            return 0;
        }
        if (tXCameraCaptureMode == TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyPerformance) {
            return 1;
        }
        if (tXCameraCaptureMode == TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyHighQuality) {
            return 2;
        }
        return tXCameraCaptureMode == TXDeviceManager.TXCameraCaptureMode.TXCameraCaptureManual ? 3 : 0;
    }

    public static TXDeviceManager.TXCameraCaptureMode cameraCaptureModeFromInt(int i16) {
        return i16 == 0 ? TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyAuto : i16 == 1 ? TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyPerformance : i16 == 2 ? TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyHighQuality : i16 == 3 ? TXDeviceManager.TXCameraCaptureMode.TXCameraCaptureManual : TXDeviceManager.TXCameraCaptureMode.TXCameraResolutionStrategyAuto;
    }

    private static native void nativeDestroy(long j16);

    private static native int nativeEnableCameraAutoFocus(long j16, boolean z16);

    private static native boolean nativeEnableCameraTorch(long j16, boolean z16);

    private static native float nativeGetCameraZoomMaxRatio(long j16);

    private static native boolean nativeIsAutoFocusEnabled(long j16);

    private static native boolean nativeIsCameraAutoFocusFaceModeSupported(long j16);

    private static native boolean nativeIsCameraFocusPositionInPreviewSupported(long j16);

    private static native boolean nativeIsCameraTorchSupported(long j16);

    private static native boolean nativeIsCameraZoomSupported(long j16);

    private static native boolean nativeIsFrontCamera(long j16);

    private static native boolean nativeIsLowLatencyEarMonitorSupported(long j16);

    private static native int nativeSetAudioRoute(long j16, int i16);

    private static native void nativeSetCameraCapturerParam(long j16, CameraCaptureParam cameraCaptureParam);

    private static native int nativeSetCameraFocusPosition(long j16, int i16, int i17);

    private static native int nativeSetCameraZoomRatio(long j16, float f16);

    private static native int nativeSetExposureCompensation(long j16, float f16);

    private static native int nativeSetSystemVolumeType(long j16, int i16);

    private static native int nativeSwitchCamera(long j16, boolean z16);

    public static int systemVolumeTypeAsInt(TXDeviceManager.TXSystemVolumeType tXSystemVolumeType) {
        if (tXSystemVolumeType == TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeAuto) {
            return 0;
        }
        if (tXSystemVolumeType == TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeMedia) {
            return 1;
        }
        return tXSystemVolumeType == TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeVOIP ? 2 : 0;
    }

    public static TXDeviceManager.TXSystemVolumeType systemVolumeTypefromInt(int i16) {
        return i16 == 0 ? TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeAuto : i16 == 1 ? TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeMedia : i16 == 2 ? TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeVOIP : TXDeviceManager.TXSystemVolumeType.TXSystemVolumeTypeAuto;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int enableCameraAutoFocus(boolean z16) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeEnableCameraAutoFocus(j16, z16);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public boolean enableCameraTorch(boolean z16) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeEnableCameraTorch(j16, z16);
        }
        return false;
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.mNativeDeviceMgr = 0L;
        }
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public float getCameraZoomMaxRatio() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeGetCameraZoomMaxRatio(j16);
        }
        return 0.0f;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public boolean isAutoFocusEnabled() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeIsAutoFocusEnabled(j16);
        }
        return false;
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 == 0) {
            return false;
        }
        return nativeIsCameraAutoFocusFaceModeSupported(j16);
    }

    public boolean isCameraFocusPositionInPreviewSupported() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 == 0) {
            return false;
        }
        return nativeIsCameraFocusPositionInPreviewSupported(j16);
    }

    public boolean isCameraTorchSupported() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 == 0) {
            return false;
        }
        return nativeIsCameraTorchSupported(j16);
    }

    public boolean isCameraZoomSupported() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeIsCameraZoomSupported(j16);
        }
        return false;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public boolean isFrontCamera() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeIsFrontCamera(j16);
        }
        return false;
    }

    public boolean isLowLatencyEarMonitorSupported() {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeIsLowLatencyEarMonitorSupported(j16);
        }
        return false;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setAudioRoute(TXDeviceManager.TXAudioRoute tXAudioRoute) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeSetAudioRoute(j16, audioRouteAsInt(tXAudioRoute));
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public void setCameraCapturerParam(TXDeviceManager.TXCameraCaptureParam tXCameraCaptureParam) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 == 0 || tXCameraCaptureParam == null) {
            return;
        }
        nativeSetCameraCapturerParam(j16, new CameraCaptureParam(tXCameraCaptureParam));
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setCameraFocusPosition(int i16, int i17) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeSetCameraFocusPosition(j16, i16, i17);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setCameraZoomRatio(float f16) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeSetCameraZoomRatio(j16, f16);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setExposureCompensation(float f16) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeSetExposureCompensation(j16, f16);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setSystemVolumeType(TXDeviceManager.TXSystemVolumeType tXSystemVolumeType) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeSetSystemVolumeType(j16, systemVolumeTypeAsInt(tXSystemVolumeType));
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int switchCamera(boolean z16) {
        long j16 = this.mNativeDeviceMgr;
        if (j16 != 0) {
            return nativeSwitchCamera(j16, z16);
        }
        return 0;
    }
}
