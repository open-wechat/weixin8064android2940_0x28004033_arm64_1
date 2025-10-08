package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class checkbox_unselected_round extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(419430400);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 0.0f);
        pathInstancePath.cubicTo(15.522848f, 0.0f, 20.0f, 4.4771523f, 20.0f, 10.0f);
        pathInstancePath.cubicTo(20.0f, 15.522848f, 15.522848f, 20.0f, 10.0f, 20.0f);
        pathInstancePath.cubicTo(4.4771523f, 20.0f, 0.0f, 15.522848f, 0.0f, 10.0f);
        pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-1);
        paintInstancePaint5.setStrokeWidth(1.2f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.0f, 19.4f);
        pathInstancePath2.cubicTo(15.191477f, 19.4f, 19.4f, 15.191477f, 19.4f, 10.0f);
        pathInstancePath2.cubicTo(19.4f, 4.808523f, 15.191477f, 0.6f, 10.0f, 0.6f);
        pathInstancePath2.cubicTo(4.808523f, 0.6f, 0.6f, 4.808523f, 0.6f, 10.0f);
        pathInstancePath2.cubicTo(0.6f, 15.191477f, 4.808523f, 19.4f, 10.0f, 19.4f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint5, looper));
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
