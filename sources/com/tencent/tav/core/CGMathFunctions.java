package com.tencent.tav.core;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;

/* loaded from: classes13.dex */
public class CGMathFunctions {
    public static CGRect initGLViewportDefault(CGSize cGSize, CGSize cGSize2) {
        return new CGRect(new PointF((cGSize.width - cGSize2.width) / 2.0f, (cGSize.height - cGSize2.height) / 2.0f), cGSize2);
    }

    public static CGRect initGLViewportFill(CGSize cGSize, CGSize cGSize2) {
        float f16;
        float f17 = cGSize2.height;
        float f18 = cGSize2.width;
        float f19 = cGSize.height;
        float f26 = cGSize.width;
        float f27 = 0.0f;
        if (f26 / f19 > f18 / f17) {
            float f28 = (f17 * f26) / f18;
            f16 = (f19 - f28) / 2.0f;
            f19 = f28;
        } else {
            float f29 = (f18 * f19) / f17;
            f27 = (f26 - f29) / 2.0f;
            f26 = f29;
            f16 = 0.0f;
        }
        return new CGRect(new PointF(f27, f16), new CGSize(f26, f19));
    }

    public static CGRect initGLViewportFit(CGSize cGSize, CGSize cGSize2) {
        float f16;
        float f17 = cGSize2.height;
        float f18 = cGSize2.width;
        float f19 = cGSize.height;
        float f26 = cGSize.width;
        float f27 = 0.0f;
        if (f26 / f19 > f18 / f17) {
            float f28 = (f18 * f19) / f17;
            f27 = (f26 - f28) / 2.0f;
            f26 = f28;
            f16 = 0.0f;
        } else {
            float f29 = (f17 * f26) / f18;
            f16 = (f19 - f29) / 2.0f;
            f19 = f29;
        }
        return new CGRect(new PointF(f27, f16), new CGSize(f26, f19));
    }

    private static CGRect rectFill(CGRect cGRect, CGRect cGRect2) {
        CGSize cGSizeSizeFill = sizeFill(cGRect.size, cGRect2.size);
        PointF pointF = cGRect2.origin;
        float f16 = pointF.x;
        CGSize cGSize = cGRect2.size;
        float f17 = cGSize.width;
        float f18 = cGSizeSizeFill.width;
        float f19 = pointF.y;
        float f26 = cGSize.height;
        float f27 = cGSizeSizeFill.height;
        return new CGRect(f16 + ((f17 - f18) / 2.0f), f19 + ((f26 - f27) / 2.0f), f18, f27);
    }

    private static CGRect rectFit(CGRect cGRect, CGRect cGRect2) {
        CGSize cGSizeSizeFit = sizeFit(cGRect.size, cGRect2.size);
        PointF pointF = cGRect2.origin;
        float f16 = pointF.x;
        CGSize cGSize = cGRect2.size;
        float f17 = cGSize.width;
        float f18 = cGSizeSizeFit.width;
        float f19 = pointF.y;
        float f26 = cGSize.height;
        float f27 = cGSizeSizeFit.height;
        return new CGRect(f16 + ((f17 - f18) / 2.0f), f19 + ((f26 - f27) / 2.0f), f18, f27);
    }

    private static CGSize sizeFill(CGSize cGSize, CGSize cGSize2) {
        CGSize cGSizeM290clone = cGSize2.m290clone();
        float f16 = cGSize2.width;
        float f17 = cGSize.width;
        float f18 = f16 / f17;
        float f19 = cGSize2.height;
        float f26 = cGSize.height;
        float f27 = f19 / f26;
        if (f27 > f18) {
            cGSizeM290clone.width = f27 * f17;
        } else if (f18 > f27) {
            cGSizeM290clone.height = f18 * f26;
        }
        return cGSizeM290clone;
    }

    public static CGSize sizeFit(CGSize cGSize, CGSize cGSize2) {
        CGSize cGSizeM290clone = cGSize2.m290clone();
        float f16 = cGSize2.width / cGSize.width;
        float f17 = cGSize2.height / cGSize.height;
        if (f17 < f16) {
            cGSizeM290clone.width = Math.round(f17 * r2);
        } else if (f16 < f17) {
            cGSizeM290clone.height = Math.round(f16 * r4);
        }
        return cGSizeM290clone;
    }

    public static Matrix transformByScaleFitRect(CGRect cGRect, CGRect cGRect2) {
        Matrix matrix = new Matrix();
        CGSize cGSize = cGRect2.size;
        float f16 = cGSize.width;
        CGSize cGSize2 = cGRect.size;
        matrix.postScale(f16 / cGSize2.width, cGSize.height / cGSize2.height);
        return matrix;
    }

    public static Matrix transformBySourceRectFill(CGRect cGRect, CGRect cGRect2) {
        CGRect cGRectRectFill = rectFill(cGRect, cGRect2);
        CGSize cGSize = cGRectRectFill.size;
        float f16 = cGSize.width;
        CGSize cGSize2 = cGRect.size;
        float f17 = f16 / cGSize2.width;
        float f18 = cGSize.height / cGSize2.height;
        Matrix matrix = new Matrix();
        matrix.postScale(f17, f18);
        PointF pointF = cGRectRectFill.origin;
        float f19 = pointF.x;
        PointF pointF2 = cGRect.origin;
        matrix.postTranslate(f19 - (pointF2.x * f17), pointF.y - (pointF2.y * f18));
        return matrix;
    }

    public static Matrix transformBySourceRectFit(CGRect cGRect, CGRect cGRect2) {
        CGRect cGRectRectFit = rectFit(cGRect, cGRect2);
        CGSize cGSize = cGRectRectFit.size;
        float f16 = cGSize.width;
        CGSize cGSize2 = cGRect.size;
        float f17 = f16 / cGSize2.width;
        float f18 = cGSize.height / cGSize2.height;
        Matrix matrix = new Matrix();
        PointF pointF = cGRectRectFit.origin;
        float f19 = pointF.x;
        PointF pointF2 = cGRect.origin;
        float f26 = f19 - (pointF2.x * f17);
        float f27 = pointF.y - (pointF2.y * f18);
        matrix.postScale(f17, f18);
        matrix.postTranslate(f26, f27);
        return matrix;
    }
}
