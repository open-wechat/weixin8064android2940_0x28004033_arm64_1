package androidx.camera.core;

import android.graphics.PointF;
import android.view.Display;
import androidx.camera.core.impl.CameraInfoInternal;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public final class DisplayOrientedMeteringPointFactory extends MeteringPointFactory {
    private final CameraInfo mCameraInfo;
    private final Display mDisplay;
    private final float mHeight;
    private final float mWidth;

    public DisplayOrientedMeteringPointFactory(Display display, CameraInfo cameraInfo, float f16, float f17) {
        this.mWidth = f16;
        this.mHeight = f17;
        this.mDisplay = display;
        this.mCameraInfo = cameraInfo;
    }

    private Integer getLensFacing() {
        CameraInfo cameraInfo = this.mCameraInfo;
        if (cameraInfo instanceof CameraInfoInternal) {
            return ((CameraInfoInternal) cameraInfo).getLensFacing();
        }
        return null;
    }

    private int getRelativeCameraOrientation(boolean z16) {
        try {
            int sensorRotationDegrees = this.mCameraInfo.getSensorRotationDegrees(this.mDisplay.getRotation());
            return z16 ? (360 - sensorRotationDegrees) % v2helper.VOIP_ENC_HEIGHT_LV1 : sensorRotationDegrees;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // androidx.camera.core.MeteringPointFactory
    public PointF convertPoint(float f16, float f17) {
        float f18 = this.mWidth;
        float f19 = this.mHeight;
        Integer lensFacing = getLensFacing();
        boolean z16 = lensFacing != null && lensFacing.intValue() == 0;
        int relativeCameraOrientation = getRelativeCameraOrientation(z16);
        if (relativeCameraOrientation != 90 && relativeCameraOrientation != 270) {
            f17 = f16;
            f16 = f17;
            f19 = f18;
            f18 = f19;
        }
        if (relativeCameraOrientation == 90) {
            f16 = f18 - f16;
        } else if (relativeCameraOrientation == 180) {
            f17 = f19 - f17;
            f16 = f18 - f16;
        } else if (relativeCameraOrientation == 270) {
            f17 = f19 - f17;
        }
        if (z16) {
            f17 = f19 - f17;
        }
        return new PointF(f17 / f19, f16 / f18);
    }
}
