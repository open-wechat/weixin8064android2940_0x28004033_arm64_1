package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_location extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(3.8f);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 13.5f, 0.0f, 1.0f, 7.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(22.5f, 1.9f);
            pathInstancePath.cubicTo(16.80991f, 1.9f, 11.657898f, 4.1889653f, 7.9288034f, 7.8915734f);
            pathInstancePath.cubicTo(4.2046285f, 11.589297f, 1.9f, 16.697329f, 1.9f, 22.340193f);
            pathInstancePath.cubicTo(1.9f, 38.49178f, 21.652529f, 54.777836f, 21.700645f, 54.819466f);
            pathInstancePath.cubicTo(21.922876f, 55.018337f, 22.219185f, 55.103367f, 22.507957f, 55.10272f);
            pathInstancePath.cubicTo(22.790081f, 55.102085f, 23.079666f, 55.019444f, 23.357542f, 54.768497f);
            pathInstancePath.cubicTo(23.357542f, 54.768497f, 43.1f, 38.49152f, 43.1f, 22.340193f);
            pathInstancePath.cubicTo(43.1f, 16.697329f, 40.795372f, 11.589297f, 37.071198f, 7.8915734f);
            pathInstancePath.cubicTo(33.342102f, 4.1889653f, 28.19009f, 1.9f, 22.5f, 1.9f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(22.5f, 13.9f);
            pathInstancePath2.cubicTo(27.24965f, 13.9f, 31.1f, 17.75035f, 31.1f, 22.5f);
            pathInstancePath2.cubicTo(31.1f, 27.24965f, 27.24965f, 31.1f, 22.5f, 31.1f);
            pathInstancePath2.cubicTo(17.75035f, 31.1f, 13.9f, 27.24965f, 13.9f, 22.5f);
            pathInstancePath2.cubicTo(13.9f, 17.75035f, 17.75035f, 13.9f, 22.5f, 13.9f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
