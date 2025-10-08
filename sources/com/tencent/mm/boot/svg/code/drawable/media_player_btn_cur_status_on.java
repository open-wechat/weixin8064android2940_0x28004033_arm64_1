package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class media_player_btn_cur_status_on extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 1.0f);
        pathInstancePath2.cubicTo(0.0f, 0.44771522f, 0.44771522f, 0.0f, 1.0f, 0.0f);
        pathInstancePath2.lineTo(3.0f, 0.0f);
        pathInstancePath2.cubicTo(3.5522847f, 0.0f, 4.0f, 0.44771522f, 4.0f, 1.0f);
        pathInstancePath2.lineTo(4.0f, 13.0f);
        pathInstancePath2.cubicTo(4.0f, 13.552285f, 3.5522847f, 14.0f, 3.0f, 14.0f);
        pathInstancePath2.lineTo(1.0f, 14.0f);
        pathInstancePath2.cubicTo(0.44771522f, 14.0f, 0.0f, 13.552285f, 0.0f, 13.0f);
        pathInstancePath2.lineTo(0.0f, 1.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(8.0f, 1.0f);
        pathInstancePath3.cubicTo(8.0f, 0.44771522f, 8.447715f, 0.0f, 9.0f, 0.0f);
        pathInstancePath3.lineTo(11.0f, 0.0f);
        pathInstancePath3.cubicTo(11.552285f, 0.0f, 12.0f, 0.44771522f, 12.0f, 1.0f);
        pathInstancePath3.lineTo(12.0f, 13.0f);
        pathInstancePath3.cubicTo(12.0f, 13.552285f, 11.552285f, 14.0f, 11.0f, 14.0f);
        pathInstancePath3.lineTo(9.0f, 14.0f);
        pathInstancePath3.cubicTo(8.447715f, 14.0f, 8.0f, 13.552285f, 8.0f, 13.0f);
        pathInstancePath3.lineTo(8.0f, 1.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
