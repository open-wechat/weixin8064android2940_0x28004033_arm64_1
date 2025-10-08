package androidx.camera.core;

import java.util.List;

/* loaded from: classes13.dex */
public interface CameraProvider {
    List<CameraInfo> getAvailableCameraInfos();

    boolean hasCamera(CameraSelector cameraSelector);
}
