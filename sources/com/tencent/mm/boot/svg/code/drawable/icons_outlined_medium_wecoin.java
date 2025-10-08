package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_medium_wecoin extends c {
    private final int width = 14;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 14;
        }
        if (i16 == 2) {
            Canvas canvas = (Canvas) objArr[0];
            Looper looper = (Looper) objArr[1];
            c.instanceMatrix(looper);
            c.instanceMatrixArray(looper);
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setColor(-436207616);
            paintInstancePaint3.setStrokeWidth(1.2f);
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(5.88492f, 6.2463f);
            pathInstancePath.cubicTo(5.88492f, 6.2463f, 7.61684f, 5.20388f, 7.77084f, 3.1593f);
            pathInstancePath.cubicTo(7.81226f, 2.61797f, 7.63609f, 1.77388f, 7.39634f, 1.53122f);
            pathInstancePath.cubicTo(7.25342f, 1.38597f, 7.00784f, 1.47055f, 6.98859f, 1.67355f);
            pathInstancePath.cubicTo(6.95592f, 2.00605f, 6.83226f, 2.63605f, 6.50851f, 3.06772f);
            pathInstancePath.cubicTo(6.24834f, 3.41422f, 5.69767f, 3.8138f, 5.50051f, 3.9503f);
            pathInstancePath.cubicTo(5.02567f, 4.22913f, 4.56776f, 4.57855f, 4.14776f, 4.99855f);
            pathInstancePath.cubicTo(2.09092f, 7.05538f, 1.70067f, 9.99946f, 3.27567f, 11.575f);
            pathInstancePath.cubicTo(4.85126f, 13.15f, 7.79534f, 12.7598f, 9.85217f, 10.703f);
            pathInstancePath.cubicTo(11.909f, 8.64613f, 12.2993f, 5.70147f, 10.7243f, 4.12647f);
            pathInstancePath.cubicTo(10.1724f, 3.57463f, 9.35634f, 3.24505f, 8.74734f, 3.1768f);
            pathInstancePath.cubicTo(8.13834f, 3.10913f, 7.79067f, 3.1593f, 7.79067f, 3.1593f);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
