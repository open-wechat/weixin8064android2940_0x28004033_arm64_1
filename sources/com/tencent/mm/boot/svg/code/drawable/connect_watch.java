package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_watch extends c {
    private final int width = 104;
    private final int height = 104;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 104;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(0.8f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 21.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 22.082f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(49.990242f, 0.0f);
        pathInstancePath.lineTo(46.258274f, 18.948547f);
        pathInstancePath.cubicTo(45.89845f, 20.679089f, 44.216915f, 22.081966f, 42.4932f, 22.081966f);
        pathInstancePath.lineTo(19.497046f, 22.081966f);
        pathInstancePath.cubicTo(17.777475f, 22.081966f, 16.092482f, 20.682394f, 15.73197f, 18.948547f);
        pathInstancePath.lineTo(12.0f, 0.0f);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(49.990242f, 70.0f);
        pathInstancePath2.lineTo(46.258274f, 88.87821f);
        pathInstancePath2.cubicTo(45.89845f, 90.602325f, 44.216915f, 92.0f, 42.4932f, 92.0f);
        pathInstancePath2.lineTo(19.497046f, 92.0f);
        pathInstancePath2.cubicTo(17.777475f, 92.0f, 16.092482f, 90.60562f, 15.73197f, 88.87821f);
        pathInstancePath2.lineTo(12.0f, 70.0f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(31.0f, 15.4f);
        pathInstancePath3.cubicTo(47.899914f, 15.4f, 61.6f, 29.100086f, 61.6f, 46.0f);
        pathInstancePath3.cubicTo(61.6f, 62.899914f, 47.899914f, 76.6f, 31.0f, 76.6f);
        pathInstancePath3.cubicTo(14.100086f, 76.6f, 0.39999962f, 62.899914f, 0.39999962f, 46.0f);
        pathInstancePath3.cubicTo(0.39999962f, 29.100086f, 14.100086f, 15.4f, 31.0f, 15.4f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(31.0f, 23.4f);
        pathInstancePath4.cubicTo(43.481636f, 23.4f, 53.6f, 33.518364f, 53.6f, 46.0f);
        pathInstancePath4.cubicTo(53.6f, 58.481636f, 43.481636f, 68.6f, 31.0f, 68.6f);
        pathInstancePath4.cubicTo(18.518364f, 68.6f, 8.4f, 58.481636f, 8.4f, 46.0f);
        pathInstancePath4.cubicTo(8.4f, 33.518364f, 18.518364f, 23.4f, 31.0f, 23.4f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(16777215);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.0f, 0.0f);
        pathInstancePath5.lineTo(104.0f, 0.0f);
        pathInstancePath5.lineTo(104.0f, 104.0f);
        pathInstancePath5.lineTo(0.0f, 104.0f);
        pathInstancePath5.lineTo(0.0f, 0.0f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint9);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
