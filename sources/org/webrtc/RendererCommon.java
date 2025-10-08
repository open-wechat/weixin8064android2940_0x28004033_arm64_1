package org.webrtc;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.View;

/* loaded from: classes13.dex */
public class RendererCommon {
    private static float BALANCED_VISIBLE_FRACTION = 0.5625f;

    /* renamed from: org.webrtc.RendererCommon$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$webrtc$RendererCommon$ScalingType;

        static {
            int[] iArr = new int[ScalingType.values().length];
            $SwitchMap$org$webrtc$RendererCommon$ScalingType = iArr;
            try {
                iArr[ScalingType.SCALE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$webrtc$RendererCommon$ScalingType[ScalingType.SCALE_ASPECT_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$webrtc$RendererCommon$ScalingType[ScalingType.SCALE_ASPECT_BALANCED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface GlDrawer {
        void drawOes(int i16, float[] fArr, int i17, int i18, int i19, int i26, int i27, int i28);

        void drawRgb(int i16, float[] fArr, int i17, int i18, int i19, int i26, int i27, int i28);

        void drawYuv(int[] iArr, float[] fArr, int i16, int i17, int i18, int i19, int i26, int i27);

        void release();
    }

    public interface RendererEvents {
        void onFirstFrameRendered();

        void onFrameResolutionChanged(int i16, int i17, int i18);

        void onRenderStats(PerformanceStatistics performanceStatistics);
    }

    public enum ScalingType {
        SCALE_ASPECT_FIT,
        SCALE_ASPECT_FILL,
        SCALE_ASPECT_BALANCED
    }

    public static class VideoLayoutMeasure {
        private float visibleFractionMatchOrientation;
        private float visibleFractionMismatchOrientation;

        public VideoLayoutMeasure() {
            ScalingType scalingType = ScalingType.SCALE_ASPECT_BALANCED;
            this.visibleFractionMatchOrientation = RendererCommon.convertScalingTypeToVisibleFraction(scalingType);
            this.visibleFractionMismatchOrientation = RendererCommon.convertScalingTypeToVisibleFraction(scalingType);
        }

        public Point measure(int i16, int i17, int i18, int i19) {
            int defaultSize = View.getDefaultSize(Integer.MAX_VALUE, i16);
            int defaultSize2 = View.getDefaultSize(Integer.MAX_VALUE, i17);
            if (i18 == 0 || i19 == 0 || defaultSize == 0 || defaultSize2 == 0) {
                return new Point(defaultSize, defaultSize2);
            }
            float f16 = i18 / i19;
            Point displaySize = RendererCommon.getDisplaySize(((f16 > 1.0f ? 1 : (f16 == 1.0f ? 0 : -1)) > 0) == (((float) defaultSize) / ((float) defaultSize2) > 1.0f) ? this.visibleFractionMatchOrientation : this.visibleFractionMismatchOrientation, f16, defaultSize, defaultSize2);
            if (View.MeasureSpec.getMode(i16) == 1073741824) {
                displaySize.x = defaultSize;
            }
            if (View.MeasureSpec.getMode(i17) == 1073741824) {
                displaySize.y = defaultSize2;
            }
            return displaySize;
        }

        public void setScalingType(ScalingType scalingType) {
            setScalingType(scalingType, scalingType);
        }

        public void setVisibleFraction(float f16, float f17) {
            this.visibleFractionMatchOrientation = f16;
            this.visibleFractionMismatchOrientation = f17;
        }

        public void setScalingType(ScalingType scalingType, ScalingType scalingType2) {
            this.visibleFractionMatchOrientation = RendererCommon.convertScalingTypeToVisibleFraction(scalingType);
            this.visibleFractionMismatchOrientation = RendererCommon.convertScalingTypeToVisibleFraction(scalingType2);
        }
    }

    private static void adjustOrigin(float[] fArr) {
        float f16 = fArr[12] - ((fArr[0] + fArr[4]) * 0.5f);
        fArr[12] = f16;
        float f17 = fArr[13] - ((fArr[1] + fArr[5]) * 0.5f);
        fArr[13] = f17;
        fArr[12] = f16 + 0.5f;
        fArr[13] = f17 + 0.5f;
    }

    public static float[] convertMatrixFromAndroidGraphicsMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return new float[]{fArr[0], fArr[3], 0.0f, fArr[6], fArr[1], fArr[4], 0.0f, fArr[7], 0.0f, 0.0f, 1.0f, 0.0f, fArr[2], fArr[5], 0.0f, fArr[8]};
    }

    public static Matrix convertMatrixToAndroidGraphicsMatrix(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        Matrix matrix = new Matrix();
        matrix.setValues(fArr2);
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float convertScalingTypeToVisibleFraction(ScalingType scalingType) {
        int i16 = AnonymousClass1.$SwitchMap$org$webrtc$RendererCommon$ScalingType[scalingType.ordinal()];
        if (i16 == 1) {
            return 1.0f;
        }
        if (i16 == 2) {
            return 0.0f;
        }
        if (i16 == 3) {
            return BALANCED_VISIBLE_FRACTION;
        }
        throw new IllegalArgumentException();
    }

    public static Point getDisplaySize(ScalingType scalingType, float f16, int i16, int i17) {
        return getDisplaySize(convertScalingTypeToVisibleFraction(scalingType), f16, i16, i17);
    }

    public static float[] getLayoutMatrix(boolean z16, float f16, float f17) {
        float f18;
        float f19;
        if (f17 > f16) {
            f19 = f16 / f17;
            f18 = 1.0f;
        } else {
            f18 = f17 / f16;
            f19 = 1.0f;
        }
        if (z16) {
            f18 *= -1.0f;
        }
        float[] fArr = new float[16];
        android.opengl.Matrix.setIdentityM(fArr, 0);
        android.opengl.Matrix.scaleM(fArr, 0, f18, f19, 1.0f);
        adjustOrigin(fArr);
        return fArr;
    }

    public static Point getDisplaySize(float f16, float f17, int i16, int i17) {
        return (f16 == 0.0f || f17 == 0.0f) ? new Point(i16, i17) : new Point(Math.min(i16, Math.round((i17 / f16) * f17)), Math.min(i17, Math.round((i16 / f16) / f17)));
    }
}
