package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_wx_album extends c {
    private final int width = 357;
    private final int height = 245;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 357;
        }
        if (i16 == 1) {
            return 245;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 0.0f);
        pathInstancePath.lineTo(21.0f, 0.0f);
        pathInstancePath.lineTo(21.0f, 245.0f);
        pathInstancePath.lineTo(20.0f, 245.0f);
        pathInstancePath.lineTo(20.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(335.0f, 0.0f);
        pathInstancePath2.lineTo(336.0f, 0.0f);
        pathInstancePath2.lineTo(336.0f, 245.0f);
        pathInstancePath2.lineTo(335.0f, 245.0f);
        pathInstancePath2.lineTo(335.0f, 0.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(3.0f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(8.790844f, 1.5f);
        pathInstancePath3.lineTo(1.506977f, 243.5f);
        pathInstancePath3.lineTo(355.493f, 243.5f);
        pathInstancePath3.lineTo(348.20917f, 1.5f);
        pathInstancePath3.lineTo(8.790844f, 1.5f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 37.0f, 0.0f, 1.0f, 25.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint7, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(-0.5f, -0.5f);
        pathInstancePath4.lineTo(285.5f, -0.5f);
        pathInstancePath4.lineTo(285.5f, 192.5f);
        pathInstancePath4.lineTo(-0.5f, 192.5f);
        pathInstancePath4.lineTo(-0.5f, -0.5f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint9.setColor(-16777216);
        paintInstancePaint9.setStrokeWidth(2.0f);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 134.0f, 0.0f, 1.0f, 97.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint9, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(1.0f, 3.0f);
        pathInstancePath5.cubicTo(1.0f, 1.8954304f, 1.8954304f, 1.0f, 3.0f, 1.0f);
        pathInstancePath5.lineTo(66.0f, 1.0f);
        pathInstancePath5.cubicTo(67.10457f, 1.0f, 68.0f, 1.8954304f, 68.0f, 3.0f);
        pathInstancePath5.lineTo(68.0f, 49.0f);
        pathInstancePath5.cubicTo(68.0f, 50.10457f, 67.10457f, 51.0f, 66.0f, 51.0f);
        pathInstancePath5.lineTo(3.0f, 51.0f);
        pathInstancePath5.cubicTo(1.8954304f, 51.0f, 1.0f, 50.10457f, 1.0f, 49.0f);
        pathInstancePath5.lineTo(1.0f, 3.0f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint10);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint11 = c.instancePaint(paintInstancePaint9, looper);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(99.0f, 50.07509f);
        pathInstancePath6.lineTo(99.0f, 2.0108225f);
        pathInstancePath6.lineTo(75.39577f, 19.873486f);
        pathInstancePath6.cubicTo(75.21011f, 20.013983f, 75.0f, 20.437353f, 75.0f, 20.675142f);
        pathInstancePath6.lineTo(75.0f, 32.730263f);
        pathInstancePath6.cubicTo(75.0f, 32.953712f, 75.21011f, 33.357872f, 75.39602f, 33.488506f);
        pathInstancePath6.lineTo(99.0f, 50.07509f);
        pathInstancePath6.close();
        canvas.drawPath(pathInstancePath6, paintInstancePaint11);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
