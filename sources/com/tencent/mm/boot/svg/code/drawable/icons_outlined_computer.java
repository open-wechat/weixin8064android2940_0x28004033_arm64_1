package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_computer extends c {
    private final int width = 88;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 88;
        }
        if (i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.2f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.6f, 3.883483f);
        pathInstancePath.cubicTo(0.6f, 2.0700653f, 2.0700653f, 0.6f, 3.883483f, 0.6f);
        pathInstancePath.lineTo(66.116516f, 0.6f);
        pathInstancePath.cubicTo(67.92993f, 0.6f, 69.4f, 2.0700653f, 69.4f, 3.883483f);
        pathInstancePath.lineTo(69.4f, 44.116516f);
        pathInstancePath.cubicTo(69.4f, 45.929935f, 67.92993f, 47.399998f, 66.116516f, 47.399998f);
        pathInstancePath.lineTo(3.883483f, 47.399998f);
        pathInstancePath.cubicTo(2.0700653f, 47.399998f, 0.6f, 45.929935f, 0.6f, 44.116516f);
        pathInstancePath.lineTo(0.6f, 3.883483f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(19.0f, 55.3f);
        pathInstancePath2.cubicTo(19.0f, 55.134315f, 19.134314f, 55.0f, 19.3f, 55.0f);
        pathInstancePath2.lineTo(50.7f, 55.0f);
        pathInstancePath2.cubicTo(50.865685f, 55.0f, 51.0f, 55.134315f, 51.0f, 55.3f);
        pathInstancePath2.lineTo(51.0f, 55.9f);
        pathInstancePath2.cubicTo(51.0f, 56.065685f, 50.865685f, 56.2f, 50.7f, 56.2f);
        pathInstancePath2.lineTo(19.3f, 56.2f);
        pathInstancePath2.cubicTo(19.134314f, 56.2f, 19.0f, 56.065685f, 19.0f, 55.9f);
        pathInstancePath2.lineTo(19.0f, 55.3f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 32.0f, 0.0f, 1.0f, 47.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 6.123234E-17f, -1.0f, 5.2f, 1.0f, 6.123234E-17f, 3.9999998f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(-3.4f, 4.0f);
        pathInstancePath3.lineTo(4.6f, 4.0f);
        pathInstancePath3.lineTo(4.6f, 5.2f);
        pathInstancePath3.lineTo(-3.4f, 5.2f);
        pathInstancePath3.lineTo(-3.4f, 4.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint6, looper);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 6.123234E-17f, -1.0f, 9.8f, 1.0f, 6.123234E-17f, -1.8000002f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(1.8f, 3.4f);
        pathInstancePath4.lineTo(9.8f, 3.4f);
        pathInstancePath4.lineTo(9.8f, 4.6000004f);
        pathInstancePath4.lineTo(1.8f, 4.6000004f);
        pathInstancePath4.lineTo(1.8f, 3.4f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
