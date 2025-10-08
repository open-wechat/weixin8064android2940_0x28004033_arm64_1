package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_txt extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-12566464);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-12566464);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(24.0f, 0.0f);
            pathInstancePath2.cubicTo(37.254837f, 0.0f, 48.0f, 10.745165f, 48.0f, 24.0f);
            pathInstancePath2.cubicTo(48.0f, 37.254837f, 37.254837f, 48.0f, 24.0f, 48.0f);
            pathInstancePath2.cubicTo(10.745165f, 48.0f, 0.0f, 37.254837f, 0.0f, 24.0f);
            pathInstancePath2.cubicTo(0.0f, 10.745165f, 10.745165f, 0.0f, 24.0f, 0.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(-1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 14.0f, 0.0f, 1.0f, 17.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(0.0f, 0.0f);
            pathInstancePath3.lineTo(20.0f, 0.0f);
            pathInstancePath3.lineTo(20.0f, 2.0f);
            pathInstancePath3.lineTo(0.0f, 2.0f);
            pathInstancePath3.lineTo(0.0f, 0.0f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint7);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint6, looper);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(0.0f, 7.0f);
            pathInstancePath4.lineTo(20.0f, 7.0f);
            pathInstancePath4.lineTo(20.0f, 9.0f);
            pathInstancePath4.lineTo(0.0f, 9.0f);
            pathInstancePath4.lineTo(0.0f, 7.0f);
            pathInstancePath4.close();
            canvas.drawPath(pathInstancePath4, paintInstancePaint8);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint6, looper);
            Path pathInstancePath5 = c.instancePath(looper);
            pathInstancePath5.moveTo(0.0f, 14.0f);
            pathInstancePath5.lineTo(11.0f, 14.0f);
            pathInstancePath5.lineTo(11.0f, 16.0f);
            pathInstancePath5.lineTo(0.0f, 16.0f);
            pathInstancePath5.lineTo(0.0f, 14.0f);
            pathInstancePath5.close();
            canvas.drawPath(pathInstancePath5, paintInstancePaint9);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
