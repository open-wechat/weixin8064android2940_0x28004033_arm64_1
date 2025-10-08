package androidx.camera.core;

import ma.a;

/* loaded from: classes13.dex */
public interface CameraControl {

    /* loaded from: classes14.dex */
    public static final class OperationCanceledException extends Exception {
        public OperationCanceledException(String str) {
            super(str);
        }

        public OperationCanceledException(String str, Throwable th6) {
            super(str, th6);
        }
    }

    a cancelFocusAndMetering();

    a enableTorch(boolean z16);

    a setExposureCompensationIndex(int i16);

    a setLinearZoom(float f16);

    a setZoomRatio(float f16);

    a startFocusAndMetering(FocusMeteringAction focusMeteringAction);
}
