package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.UseCase;
import androidx.camera.core.internal.utils.ImageUtil;
import f4.h;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class ViewPorts {
    private ViewPorts() {
    }

    public static Map<UseCase, Rect> calculateViewPortRects(Rect rect, boolean z16, Rational rational, int i16, int i17, int i18, Map<UseCase, Size> map) {
        h.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map.Entry<UseCase, Size> entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(0.0f, 0.0f, entry.getValue().getWidth(), entry.getValue().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
            map2.put(entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        RectF scaledRect = getScaledRect(rectF2, ImageUtil.getRotatedAspectRatio(i16, rational), i17, z16, i18, i16);
        HashMap map3 = new HashMap();
        RectF rectF5 = new RectF();
        Matrix matrix2 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix2);
            matrix2.mapRect(rectF5, scaledRect);
            Rect rect2 = new Rect();
            rectF5.round(rect2);
            map3.put((UseCase) entry2.getKey(), rect2);
        }
        return map3;
    }

    private static RectF correctStartOrEnd(boolean z16, int i16, RectF rectF, RectF rectF2) {
        boolean z17 = i16 == 0 && !z16;
        boolean z18 = i16 == 90 && z16;
        if (z17 || z18) {
            return rectF2;
        }
        boolean z19 = i16 == 0 && z16;
        boolean z26 = i16 == 270 && !z16;
        if (z19 || z26) {
            return flipHorizontally(rectF2, rectF.centerX());
        }
        boolean z27 = i16 == 90 && !z16;
        boolean z28 = i16 == 180 && z16;
        if (z27 || z28) {
            return flipVertically(rectF2, rectF.centerY());
        }
        boolean z29 = i16 == 180 && !z16;
        boolean z36 = i16 == 270 && z16;
        if (z29 || z36) {
            return flipHorizontally(flipVertically(rectF2, rectF.centerY()), rectF.centerX());
        }
        throw new IllegalArgumentException("Invalid argument: mirrored " + z16 + " rotation " + i16);
    }

    private static RectF flipHorizontally(RectF rectF, float f16) {
        return new RectF(flipX(rectF.right, f16), rectF.top, flipX(rectF.left, f16), rectF.bottom);
    }

    private static RectF flipVertically(RectF rectF, float f16) {
        return new RectF(rectF.left, flipY(rectF.bottom, f16), rectF.right, flipY(rectF.top, f16));
    }

    private static float flipX(float f16, float f17) {
        return (f17 + f17) - f16;
    }

    private static float flipY(float f16, float f17) {
        return (f17 + f17) - f16;
    }

    public static RectF getScaledRect(RectF rectF, Rational rational, int i16, boolean z16, int i17, int i18) {
        if (i16 == 3) {
            return rectF;
        }
        Matrix matrix = new Matrix();
        RectF rectF2 = new RectF(0.0f, 0.0f, rational.getNumerator(), rational.getDenominator());
        if (i16 == 0) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.START);
        } else if (i16 == 1) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.CENTER);
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("Unexpected scale type: " + i16);
            }
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.END);
        }
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        return correctStartOrEnd(shouldMirrorStartAndEnd(z16, i17), i18, rectF, rectF3);
    }

    private static boolean shouldMirrorStartAndEnd(boolean z16, int i16) {
        return z16 ^ (i16 == 1);
    }
}
