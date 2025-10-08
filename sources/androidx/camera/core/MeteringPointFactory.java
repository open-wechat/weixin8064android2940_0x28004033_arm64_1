package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;

/* loaded from: classes13.dex */
public abstract class MeteringPointFactory {
    private Rational mSurfaceAspectRatio;

    public MeteringPointFactory() {
        this(null);
    }

    public static float getDefaultPointSize() {
        return 0.15f;
    }

    public abstract PointF convertPoint(float f16, float f17);

    public final MeteringPoint createPoint(float f16, float f17) {
        return createPoint(f16, f17, getDefaultPointSize());
    }

    public MeteringPointFactory(Rational rational) {
        this.mSurfaceAspectRatio = rational;
    }

    public final MeteringPoint createPoint(float f16, float f17, float f18) {
        PointF pointFConvertPoint = convertPoint(f16, f17);
        return new MeteringPoint(pointFConvertPoint.x, pointFConvertPoint.y, f18, this.mSurfaceAspectRatio);
    }
}
