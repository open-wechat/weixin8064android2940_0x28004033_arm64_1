package xl0;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public CaptureRequest.Builder f424651a;

    /* renamed from: b, reason: collision with root package name */
    public CameraCharacteristics f424652b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f424653c;

    public final boolean a(boolean z16) {
        Rect rect;
        if (this.f424653c) {
            m2.j("MicroMsg.Camera.Camera2ZoomHelper", "when zoomIn isZooming", null);
            return false;
        }
        CaptureRequest.Builder builder = this.f424651a;
        if (builder == null || this.f424652b == null) {
            m2.e("MicroMsg.Camera.Camera2ZoomHelper", "when zoomIn but res is ready", null);
            return false;
        }
        this.f424653c = true;
        if (builder != null) {
            try {
                try {
                    rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
                } catch (Exception e16) {
                    m2.n("MicroMsg.Camera.Camera2ZoomHelper", e16, "onZoomIn error:", new Object[0]);
                    this.f424653c = false;
                    return false;
                }
            } catch (Throwable th6) {
                this.f424653c = false;
                throw th6;
            }
        } else {
            rect = null;
        }
        CameraCharacteristics cameraCharacteristics = this.f424652b;
        Rect rect2 = cameraCharacteristics != null ? (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE) : null;
        kotlin.jvm.internal.o.d(rect2);
        float fWidth = rect2.width();
        kotlin.jvm.internal.o.d(rect);
        float fWidth2 = fWidth / rect.width();
        CameraCharacteristics cameraCharacteristics2 = this.f424652b;
        kotlin.jvm.internal.o.d(cameraCharacteristics2);
        Float fValueOf = (Float) cameraCharacteristics2.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (fValueOf == null) {
            fValueOf = Float.valueOf(0.0f);
        }
        float fFloatValue = fValueOf.floatValue();
        if (fWidth2 >= fFloatValue) {
            this.f424653c = false;
            return false;
        }
        if (z16) {
            float f16 = fWidth2 + 0.1f;
            if (f16 < fFloatValue) {
                fFloatValue = f16;
            }
        } else {
            fFloatValue = 1.0f;
            if (fWidth2 == 1.0f) {
                this.f424653c = false;
                return false;
            }
            float f17 = fWidth2 - 0.1f;
            if (f17 > 1.0f) {
                fFloatValue = f17;
            }
        }
        float fWidth3 = rect2.width() / fFloatValue;
        float fHeight = rect2.height() / fFloatValue;
        float f18 = 2;
        float fWidth4 = (rect2.width() - fWidth3) / f18;
        float fHeight2 = (rect2.height() - fHeight) / f18;
        Rect rect3 = new Rect((int) fWidth4, (int) fHeight2, (int) (fWidth4 + fWidth3), (int) (fHeight2 + fHeight));
        CaptureRequest.Builder builder2 = this.f424651a;
        if (builder2 != null) {
            builder2.set(CaptureRequest.SCALER_CROP_REGION, rect3);
        }
        this.f424653c = false;
        return true;
    }
}
