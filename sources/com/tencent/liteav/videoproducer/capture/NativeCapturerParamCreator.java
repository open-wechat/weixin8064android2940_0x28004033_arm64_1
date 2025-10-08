package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class NativeCapturerParamCreator {
    public static Boolean createBooleanWithValue(boolean z16) {
        return Boolean.valueOf(z16);
    }

    public static CameraCaptureParams createCameraParams(Boolean bool, int i16, int i17, int i18) {
        CameraCaptureParams cameraCaptureParams = new CameraCaptureParams();
        cameraCaptureParams.f28522a = bool;
        cameraCaptureParams.f28528b = i16;
        cameraCaptureParams.f28529c = i17;
        cameraCaptureParams.f28530d = i18;
        return cameraCaptureParams;
    }
}
