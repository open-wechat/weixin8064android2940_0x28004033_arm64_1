package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class editor_ul_unpress extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 28.8f);
        pathInstancePath.cubicTo(0.0f, 12.894198f, 12.894198f, 0.0f, 28.8f, 0.0f);
        pathInstancePath.lineTo(115.2f, 0.0f);
        pathInstancePath.cubicTo(131.1058f, 0.0f, 144.0f, 12.894198f, 144.0f, 28.8f);
        pathInstancePath.lineTo(144.0f, 115.2f);
        pathInstancePath.cubicTo(144.0f, 131.1058f, 131.1058f, 144.0f, 115.2f, 144.0f);
        pathInstancePath.lineTo(28.8f, 144.0f);
        pathInstancePath.cubicTo(12.894198f, 144.0f, 0.0f, 131.1058f, 0.0f, 115.2f);
        pathInstancePath.lineTo(0.0f, 28.8f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 40.8f, 0.0f, 1.0f, 45.6f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(3.6f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.28f, 4.4f);
        pathInstancePath2.lineTo(64.8f, 4.4f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(3.6f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(17.28f, 26.4f);
        pathInstancePath3.lineTo(64.8f, 26.4f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint8.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(3.6f);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(17.28f, 48.4f);
        pathInstancePath4.lineTo(64.8f, 48.4f);
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(3.456f, 0.0f);
        pathInstancePath5.cubicTo(5.3646965f, 0.0f, 6.912f, 1.5446175f, 6.912f, 3.45f);
        pathInstancePath5.cubicTo(6.912f, 5.3553824f, 5.3646965f, 6.9f, 3.456f, 6.9f);
        pathInstancePath5.cubicTo(1.5473038f, 6.9f, 0.0f, 5.3553824f, 0.0f, 3.45f);
        pathInstancePath5.cubicTo(0.0f, 1.5446175f, 1.5473038f, 0.0f, 3.456f, 0.0f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint9);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint10.setColor(-16777216);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(3.456f, 22.0f);
        pathInstancePath6.cubicTo(5.3646965f, 22.0f, 6.912f, 23.575958f, 6.912f, 25.52f);
        pathInstancePath6.cubicTo(6.912f, 27.464043f, 5.3646965f, 29.04f, 3.456f, 29.04f);
        pathInstancePath6.cubicTo(1.5473038f, 29.04f, 0.0f, 27.464043f, 0.0f, 25.52f);
        pathInstancePath6.cubicTo(0.0f, 23.575958f, 1.5473038f, 22.0f, 3.456f, 22.0f);
        pathInstancePath6.close();
        canvas.drawPath(pathInstancePath6, paintInstancePaint10);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint11 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint11.setColor(-16777216);
        Path pathInstancePath7 = c.instancePath(looper);
        pathInstancePath7.moveTo(3.456f, 44.0f);
        pathInstancePath7.cubicTo(5.3646965f, 44.0f, 6.912f, 45.57596f, 6.912f, 47.52f);
        pathInstancePath7.cubicTo(6.912f, 49.464043f, 5.3646965f, 51.04f, 3.456f, 51.04f);
        pathInstancePath7.cubicTo(1.5473038f, 51.04f, 0.0f, 49.464043f, 0.0f, 47.52f);
        pathInstancePath7.cubicTo(0.0f, 45.57596f, 1.5473038f, 44.0f, 3.456f, 44.0f);
        pathInstancePath7.close();
        canvas.drawPath(pathInstancePath7, paintInstancePaint11);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
