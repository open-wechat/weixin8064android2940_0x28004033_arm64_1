package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
import android.util.Size;

/* loaded from: classes13.dex */
public class SurfaceOrientedMeteringPointFactory extends MeteringPointFactory {
    private final float mHeight;
    private final float mWidth;

    public SurfaceOrientedMeteringPointFactory(float f16, float f17) {
        this.mWidth = f16;
        this.mHeight = f17;
    }

    private static Rational getUseCaseAspectRatio(UseCase useCase) {
        if (useCase == null) {
            return null;
        }
        Size attachedSurfaceResolution = useCase.getAttachedSurfaceResolution();
        if (attachedSurfaceResolution != null) {
            return new Rational(attachedSurfaceResolution.getWidth(), attachedSurfaceResolution.getHeight());
        }
        throw new IllegalStateException("UseCase " + useCase + " is not bound.");
    }

    @Override // androidx.camera.core.MeteringPointFactory
    public PointF convertPoint(float f16, float f17) {
        return new PointF(f16 / this.mWidth, f17 / this.mHeight);
    }

    public SurfaceOrientedMeteringPointFactory(float f16, float f17, UseCase useCase) {
        super(getUseCaseAspectRatio(useCase));
        this.mWidth = f16;
        this.mHeight = f17;
    }
}
