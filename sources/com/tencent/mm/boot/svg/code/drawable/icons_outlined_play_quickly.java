package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_play_quickly extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(28.0f, 0.0f);
            pathInstancePath.lineTo(28.0f, 28.0f);
            pathInstancePath.lineTo(0.0f, 28.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(1.4f);
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 1.866667f, 0.0f, 1.0f, 4.2f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(22.670631f, 9.988304f);
            pathInstancePath2.lineTo(10.23931f, 1.339735f);
            pathInstancePath2.lineTo(10.23931f, 18.636873f);
            pathInstancePath2.lineTo(22.670631f, 9.988304f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(10.194444f, 12.234003f);
            pathInstancePath3.lineTo(10.194444f, 7.8902407f);
            pathInstancePath3.lineTo(0.7f, 1.3340454f);
            pathInstancePath3.lineTo(0.7f, 18.65783f);
            pathInstancePath3.lineTo(10.194444f, 12.234003f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
