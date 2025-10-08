package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mini_window_new_1 extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(4.5f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.2f, 39.0f);
        pathInstancePath2.lineTo(3.0f, 39.0f);
        pathInstancePath2.cubicTo(1.3431457f, 39.0f, -2.4118308E-16f, 37.656853f, 0.0f, 36.0f);
        pathInstancePath2.lineTo(0.0f, 3.0f);
        pathInstancePath2.cubicTo(2.4118308E-16f, 1.3431457f, 1.3431457f, -2.360176E-15f, 3.0f, 0.0f);
        pathInstancePath2.lineTo(36.0f, 0.0f);
        pathInstancePath2.cubicTo(37.656853f, 1.3973002E-16f, 39.0f, 1.3431457f, 39.0f, 3.0f);
        pathInstancePath2.lineTo(39.0f, 16.2f);
        pathInstancePath2.lineTo(39.0f, 16.2f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(44.04045f, 24.0f);
        pathInstancePath3.lineTo(40.0809f, 24.0f);
        pathInstancePath3.lineTo(28.5f, 24.0f);
        pathInstancePath3.cubicTo(26.014719f, 24.0f, 24.0f, 26.014719f, 24.0f, 28.5f);
        pathInstancePath3.lineTo(24.0f, 43.5f);
        pathInstancePath3.cubicTo(24.0f, 45.985283f, 26.014719f, 48.0f, 28.5f, 48.0f);
        pathInstancePath3.lineTo(43.5f, 48.0f);
        pathInstancePath3.cubicTo(45.985283f, 48.0f, 48.0f, 45.985283f, 48.0f, 43.5f);
        pathInstancePath3.lineTo(48.0f, 27.95955f);
        pathInstancePath3.cubicTo(48.0f, 25.77275f, 46.22725f, 24.0f, 44.04045f, 24.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
