package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* loaded from: classes14.dex */
public final class CameraUnavailableExceptionHelper {
    private CameraUnavailableExceptionHelper() {
    }

    public static CameraUnavailableException createFrom(CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int reason = cameraAccessExceptionCompat.getReason();
        int i16 = 1;
        if (reason != 1) {
            i16 = 2;
            if (reason != 2) {
                i16 = 3;
                if (reason != 3) {
                    i16 = 4;
                    if (reason != 4) {
                        i16 = 5;
                        if (reason != 5) {
                            i16 = reason != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i16, cameraAccessExceptionCompat);
    }
}
