package androidx.camera.core.impl.utils;

import androidx.camera.core.Logger;
import com.tencent.wxmm.v2helper;

/* loaded from: classes11.dex */
public final class CameraOrientationUtil {
    private static final String TAG = "CameraOrientationUtil";

    private CameraOrientationUtil() {
    }

    public static int degreesToSurfaceRotation(int i16) {
        if (i16 == 0) {
            return 0;
        }
        if (i16 == 90) {
            return 1;
        }
        if (i16 == 180) {
            return 2;
        }
        if (i16 == 270) {
            return 3;
        }
        throw new IllegalStateException("Invalid sensor rotation: " + i16);
    }

    public static int getRelativeImageRotation(int i16, int i17, boolean z16) {
        int i18 = z16 ? ((i17 - i16) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1 : (i17 + i16) % v2helper.VOIP_ENC_HEIGHT_LV1;
        if (Logger.isDebugEnabled(TAG)) {
            Logger.d(TAG, String.format("getRelativeImageRotation: destRotationDegrees=%s, sourceRotationDegrees=%s, isOppositeFacing=%s, result=%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Integer.valueOf(i18)));
        }
        return i18;
    }

    public static int surfaceRotationToDegrees(int i16) {
        if (i16 == 0) {
            return 0;
        }
        if (i16 == 1) {
            return 90;
        }
        if (i16 == 2) {
            return 180;
        }
        if (i16 == 3) {
            return 270;
        }
        throw new IllegalArgumentException("Unsupported surface rotation: " + i16);
    }
}
