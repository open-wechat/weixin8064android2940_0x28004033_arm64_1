package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class tips_background extends c {
    private final int width = 200;
    private final int height = 101;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 200;
        }
        if (i16 == 1) {
            return 101;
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
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-1);
            paintInstancePaint5.setColor(436207616);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -192.0f, 0.0f, 1.0f, -236.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(192.5f, 244.5f);
            pathInstancePath.cubicTo(192.5f, 240.08173f, 196.08173f, 236.5f, 200.5f, 236.5f);
            pathInstancePath.lineTo(383.5f, 236.5f);
            pathInstancePath.cubicTo(387.91827f, 236.5f, 391.5f, 240.08173f, 391.5f, 244.5f);
            pathInstancePath.lineTo(391.5f, 328.5f);
            pathInstancePath.cubicTo(391.5f, 332.91827f, 387.91827f, 336.5f, 383.5f, 336.5f);
            pathInstancePath.lineTo(200.5f, 336.5f);
            pathInstancePath.cubicTo(196.08173f, 336.5f, 192.5f, 332.91827f, 192.5f, 328.5f);
            pathInstancePath.lineTo(192.5f, 244.5f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint6);
            canvas.drawPath(pathInstancePath, paintInstancePaint7);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
