package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_pop_arrow extends c {
    private final int width = 42;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 42;
        }
        if (i16 == 1) {
            return 16;
        }
        if (i16 == 2) {
            Canvas canvas = (Canvas) objArr[0];
            Looper looper = (Looper) objArr[1];
            Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
            float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
            Paint paintInstancePaint = c.instancePaint(looper);
            paintInstancePaint.setFlags(385);
            paintInstancePaint.setStyle(Paint.Style.FILL);
            Paint paintInstancePaint2 = c.instancePaint(looper);
            paintInstancePaint2.setFlags(385);
            paintInstancePaint2.setStyle(Paint.Style.STROKE);
            paintInstancePaint.setColor(-16777216);
            paintInstancePaint2.setStrokeWidth(1.0f);
            paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
            paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
            paintInstancePaint2.setStrokeMiter(4.0f);
            paintInstancePaint2.setPathEffect(null);
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-11776948);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -6.123234E-17f, -1.0f, 25.5f, -1.0f, 6.123234E-17f, 25.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(25.5f, -16.5f);
            pathInstancePath.cubicTo(25.5f, -10.98989f, 23.99602f, -9.600116f, 22.15751f, -7.8845377f);
            pathInstancePath.lineTo(12.007299f, 1.5869969f);
            pathInstancePath.cubicTo(9.997109f, 3.4627786f, 9.998025f, 6.4531126f, 12.007299f, 8.32804f);
            pathInstancePath.lineTo(22.15751f, 17.799574f);
            pathInstancePath.cubicTo(23.999258f, 19.518175f, 25.5f, 22.850643f, 25.5f, 25.39781f);
            pathInstancePath.lineTo(31.5f, 25.5f);
            pathInstancePath.lineTo(31.5f, -16.5f);
            pathInstancePath.lineTo(25.5f, -16.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
