package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_chat_list_empty extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -156.0f, 0.0f, 1.0f, -435.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 240.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 119.0f, 0.0f, 1.0f, 195.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 37.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(64.0f, 0.0f);
            pathInstancePath.lineTo(64.0f, 64.0f);
            pathInstancePath.lineTo(0.0f, 64.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(637534208);
            paintInstancePaint4.setStrokeWidth(2.4f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(32.0f, 11.2f);
            pathInstancePath2.cubicTo(38.31807f, 11.2f, 44.0435f, 13.403544f, 48.185806f, 16.98427f);
            pathInstancePath2.cubicTo(52.26018f, 20.506271f, 54.8f, 25.366123f, 54.8f, 30.74626f);
            pathInstancePath2.cubicTo(54.8f, 36.126396f, 52.26018f, 40.986248f, 48.185806f, 44.508247f);
            pathInstancePath2.cubicTo(44.0435f, 48.088974f, 38.31807f, 50.29252f, 32.0f, 50.29252f);
            pathInstancePath2.cubicTo(29.244429f, 50.29252f, 26.602167f, 49.873325f, 24.154348f, 49.10354f);
            pathInstancePath2.lineTo(24.154348f, 49.10354f);
            pathInstancePath2.lineTo(16.581964f, 52.796207f);
            pathInstancePath2.lineTo(17.382318f, 45.743576f);
            pathInstancePath2.cubicTo(12.4016285f, 42.17084f, 9.2f, 36.787598f, 9.2f, 30.74626f);
            pathInstancePath2.cubicTo(9.2f, 25.366123f, 11.73982f, 20.506271f, 15.814193f, 16.98427f);
            pathInstancePath2.cubicTo(19.956501f, 13.403544f, 25.68193f, 11.2f, 32.0f, 11.2f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
