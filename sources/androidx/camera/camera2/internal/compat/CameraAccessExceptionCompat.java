package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public class CameraAccessExceptionCompat extends Exception {
    public static final int CAMERA_CHARACTERISTICS_CREATION_ERROR = 10002;
    public static final int CAMERA_DEPRECATED_HAL = 1000;
    public static final int CAMERA_DISABLED = 1;
    public static final int CAMERA_DISCONNECTED = 2;
    public static final int CAMERA_ERROR = 3;
    public static final int CAMERA_IN_USE = 4;
    public static final int CAMERA_UNAVAILABLE_DO_NOT_DISTURB = 10001;
    public static final int MAX_CAMERAS_IN_USE = 5;
    private final CameraAccessException mCameraAccessException;
    private final int mReason;
    static final Set<Integer> PLATFORM_ERRORS = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));
    static final Set<Integer> COMPAT_ERRORS = Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));

    @Retention(RetentionPolicy.SOURCE)
    public @interface AccessError {
    }

    public CameraAccessExceptionCompat(int i16) {
        super(getDefaultMessage(i16));
        this.mReason = i16;
        this.mCameraAccessException = PLATFORM_ERRORS.contains(Integer.valueOf(i16)) ? new CameraAccessException(i16) : null;
    }

    private static String getCombinedMessage(int i16, String str) {
        return String.format("%s (%d): %s", getProblemString(i16), Integer.valueOf(i16), str);
    }

    private static String getDefaultMessage(int i16) {
        if (i16 == 1) {
            return "The camera is disabled due to a device policy, and cannot be opened.";
        }
        if (i16 == 2) {
            return "The camera device is removable and has been disconnected from the Android device, or the camera service has shut down the connection due to a higher-priority access request for the camera device.";
        }
        if (i16 == 3) {
            return "The camera device is currently in the error state; no further calls to it will succeed.";
        }
        if (i16 == 4) {
            return "The camera device is in use already";
        }
        if (i16 == 5) {
            return "The system-wide limit for number of open cameras has been reached, and more camera devices cannot be opened until previous instances are closed.";
        }
        if (i16 == 10001) {
            return "Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.";
        }
        if (i16 != 10002) {
            return null;
        }
        return "Failed to create CameraCharacteristics.";
    }

    private static String getProblemString(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 1000 ? i16 != 10001 ? i16 != 10002 ? "<UNKNOWN ERROR>" : "CAMERA_CHARACTERISTICS_CREATION_ERROR" : "CAMERA_UNAVAILABLE_DO_NOT_DISTURB" : "CAMERA_DEPRECATED_HAL" : "MAX_CAMERAS_IN_USE" : "CAMERA_IN_USE" : "CAMERA_ERROR" : "CAMERA_DISCONNECTED" : "CAMERA_DISABLED";
    }

    public static CameraAccessExceptionCompat toCameraAccessExceptionCompat(CameraAccessException cameraAccessException) {
        if (cameraAccessException != null) {
            return new CameraAccessExceptionCompat(cameraAccessException);
        }
        throw new NullPointerException("cameraAccessException should not be null");
    }

    public final int getReason() {
        return this.mReason;
    }

    public CameraAccessException toCameraAccessException() {
        return this.mCameraAccessException;
    }

    public CameraAccessExceptionCompat(int i16, String str) {
        super(getCombinedMessage(i16, str));
        this.mReason = i16;
        this.mCameraAccessException = PLATFORM_ERRORS.contains(Integer.valueOf(i16)) ? new CameraAccessException(i16, str) : null;
    }

    public CameraAccessExceptionCompat(int i16, String str, Throwable th6) {
        super(getCombinedMessage(i16, str), th6);
        this.mReason = i16;
        this.mCameraAccessException = PLATFORM_ERRORS.contains(Integer.valueOf(i16)) ? new CameraAccessException(i16, str, th6) : null;
    }

    public CameraAccessExceptionCompat(int i16, Throwable th6) {
        super(getDefaultMessage(i16), th6);
        this.mReason = i16;
        this.mCameraAccessException = PLATFORM_ERRORS.contains(Integer.valueOf(i16)) ? new CameraAccessException(i16, null, th6) : null;
    }

    private CameraAccessExceptionCompat(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.mReason = cameraAccessException.getReason();
        this.mCameraAccessException = cameraAccessException;
    }
}
