package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class top_story_volume_off extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-1);
            paintInstancePaint4.setStrokeWidth(3.6f);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            paintInstancePaint5.setStrokeCap(Paint.Cap.SQUARE);
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 39.0f, 0.0f, 1.0f, 18.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(1.5f, 1.2857143f);
            pathInstancePath.lineTo(16.5f, 16.714285f);
            canvas.drawPath(pathInstancePath, paintInstancePaint6);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 18.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(1.5f, 1.2857143f);
            pathInstancePath2.lineTo(16.5f, 16.714285f);
            canvas.drawPath(pathInstancePath2, paintInstancePaint7);
            canvas.restore();
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(1.8f, 15.3f);
            pathInstancePath3.lineTo(1.8f, 36.0f);
            pathInstancePath3.lineTo(14.15169f, 36.0f);
            pathInstancePath3.lineTo(27.9f, 47.456924f);
            pathInstancePath3.lineTo(27.9f, 3.8430748f);
            pathInstancePath3.lineTo(14.15169f, 15.3f);
            pathInstancePath3.lineTo(1.8f, 15.3f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint8);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
