package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class editor_alarm extends c {
    private final int width = 36;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 36;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-15028967);
        paintInstancePaint4.setStrokeWidth(2.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.0306435f, 11.052016f);
        pathInstancePath.cubicTo(0.7812371f, 9.886849f, 0.0f, 8.226148f, 0.0f, 6.382979f);
        pathInstancePath.cubicTo(0.0f, 2.8577569f, 2.8577569f, 0.0f, 6.382979f, 0.0f);
        pathInstancePath.cubicTo(8.40088f, 0.0f, 10.200077f, 0.93637973f, 11.3697605f, 2.3983283f);
        pathInstancePath.cubicTo(7.022729f, 3.5833154f, 3.5322874f, 6.84528f, 2.0306435f, 11.052016f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.629875f, 2.3987827f);
        pathInstancePath.cubicTo(19.799551f, 0.9365738f, 21.598911f, 0.0f, 23.617022f, 0.0f);
        pathInstancePath.cubicTo(27.142242f, 0.0f, 30.0f, 2.8577569f, 30.0f, 6.382979f);
        pathInstancePath.cubicTo(30.0f, 8.226897f, 29.218128f, 9.8882f, 27.967833f, 11.053436f);
        pathInstancePath.cubicTo(26.46666f, 6.8465524f, 22.976622f, 3.5842826f, 18.629875f, 2.3987827f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.0f, 1.9148932f);
        pathInstancePath2.cubicTo(22.226706f, 1.9148932f, 28.085106f, 7.7732944f, 28.085106f, 15.0f);
        pathInstancePath2.cubicTo(28.085106f, 22.226706f, 22.226706f, 28.085106f, 15.0f, 28.085106f);
        pathInstancePath2.cubicTo(7.7732944f, 28.085106f, 1.9148932f, 22.226706f, 1.9148932f, 15.0f);
        pathInstancePath2.cubicTo(1.9148932f, 7.7732944f, 7.7732944f, 1.9148932f, 15.0f, 1.9148932f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
        paintInstancePaint7.setStrokeCap(Paint.Cap.SQUARE);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(23.0f, 26.0f);
        pathInstancePath3.lineTo(26.19149f, 29.19149f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
        paintInstancePaint8.setStrokeCap(Paint.Cap.SQUARE);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -1.0f, 0.0f, 10.553192f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(4.0f, 26.0f);
        pathInstancePath4.lineTo(6.5531917f, 29.829786f);
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint4, looper);
        paintInstancePaint9.setStrokeCap(Paint.Cap.SQUARE);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(15.0f, 6.1363635f);
        pathInstancePath5.lineTo(15.0f, 15.0f);
        canvas.drawPath(pathInstancePath5, paintInstancePaint9);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint4, looper);
        paintInstancePaint10.setStrokeCap(Paint.Cap.SQUARE);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(15.0f, 15.0f);
        pathInstancePath6.lineTo(20.74468f, 18.40909f);
        canvas.drawPath(pathInstancePath6, paintInstancePaint10);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
