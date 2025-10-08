package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class fireworks extends c {
    private final int width = 22;
    private final int height = 22;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 22;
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
            paintInstancePaint4.setColor(-8058);
            paintInstancePaint4.setStrokeWidth(2.0f);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -24.0f, 0.0f, 1.0f, -95.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 24.51317f, 0.0f, 1.0f, 95.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.486831f, 0.0f);
            pathInstancePath.lineTo(10.486831f, 7.0f);
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(10.486831f, 15.0f);
            pathInstancePath2.lineTo(10.486831f, 22.0f);
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 0.5f, -0.8660254f, 15.307152f, 0.8660254f, 0.5f, -11.542917f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(17.712133f, 3.792134f);
            pathInstancePath3.lineTo(17.587938f, 11.177714f);
            canvas.drawPath(pathInstancePath3, paintInstancePaint7);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 0.5f, -0.8660254f, 15.035036f, 0.8660254f, 0.5f, 4.6390305f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(3.562098f, 11.647449f);
            pathInstancePath4.lineTo(3.437902f, 19.03303f);
            canvas.drawPath(pathInstancePath4, paintInstancePaint8);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint4, looper);
            float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, -0.5f, -0.8660254f, 39.844887f, 0.8660254f, -0.5f, 7.8718505f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray5);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath5 = c.instancePath(looper);
            pathInstancePath5.moveTo(17.587938f, 11.745362f);
            pathInstancePath5.lineTo(17.712133f, 19.130943f);
            canvas.drawPath(pathInstancePath5, paintInstancePaint9);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint4, looper);
            float[] matrixFloatArray6 = c.setMatrixFloatArray(matrixFloatArray5, -0.5f, -0.8660254f, 11.816931f, 0.8660254f, -0.5f, 8.343168f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray6);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath6 = c.instancePath(looper);
            pathInstancePath6.moveTo(3.437902f, 3.8900478f);
            pathInstancePath6.lineTo(3.562098f, 11.275628f);
            canvas.drawPath(pathInstancePath6, paintInstancePaint10);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
