package com.tencent.mm.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;

/* loaded from: classes12.dex */
public class WeChatSVGRenderC2Java {
    public static void addPath(Path path, Matrix matrix, Path path2, boolean z16) {
        if (z16) {
            path.setFillType(path2.getFillType());
        }
        path.addPath(path2, matrix);
    }

    public static void addTextPath(Paint paint, Path path, String str, float f16, float f17) {
        Path path2 = new Path();
        paint.getTextPath(str, 0, str.length(), f16, f17, path2);
        path.addPath(path2);
    }

    public static Bitmap checkForImageDataURL(String str) {
        return null;
    }

    public static float[] computePathBound(Path path, Matrix matrix) {
        if (matrix != null) {
            path.transform(matrix);
        }
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new float[]{rectF.left, rectF.top, rectF.right, rectF.bottom};
    }

    public static void doNonScalingStroke(Canvas canvas, Path path, Paint paint) {
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = paint.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, paint);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public static float getPathMeasureLength(Path path, Matrix matrix) {
        if (matrix != null) {
            path.transform(matrix);
        }
        return new PathMeasure(path, false).getLength();
    }

    public static float[] getTextBounds(Paint paint, String str) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        RectF rectF = new RectF(rect);
        return new float[]{rectF.left, rectF.top, rectF.right, rectF.bottom};
    }

    public static void invert(Matrix matrix, Matrix matrix2) {
        matrix.invert(matrix2);
    }

    public static void setFillType(Path path, int i16) {
        if (i16 == 0 || i16 == 1) {
            path.setFillType(Path.FillType.WINDING);
        } else {
            if (i16 != 2) {
                return;
            }
            path.setFillType(Path.FillType.EVEN_ODD);
        }
    }

    public static void setLinearGradient(Paint paint, float f16, float f17, float f18, float f19, int[] iArr, float[] fArr, Matrix matrix, int i16) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        if (i16 != 0) {
            if (i16 == 2) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (i16 == 3) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        LinearGradient linearGradient = new LinearGradient(f16, f17, f18, f19, iArr, fArr, tileMode);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
    }

    public static void setRadialGradient(Paint paint, float f16, float f17, float f18, int[] iArr, float[] fArr, Matrix matrix, int i16) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        if (i16 != 0) {
            if (i16 == 2) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (i16 == 3) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        RadialGradient radialGradient = new RadialGradient(f16, f17, f18, iArr, fArr, tileMode);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
    }
}
