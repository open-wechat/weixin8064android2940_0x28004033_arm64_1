package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_folder extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(104.0f, 0.0f);
        pathInstancePath.lineTo(104.0f, 104.0f);
        pathInstancePath.lineTo(0.0f, 104.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.2f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(37.7062f, 17.933332f);
        pathInstancePath2.lineTo(45.8312f, 24.433332f);
        pathInstancePath2.lineTo(91.0f, 24.433332f);
        pathInstancePath2.cubicTo(92.03093f, 24.433332f, 92.964264f, 24.8512f, 93.63986f, 25.526802f);
        pathInstancePath2.cubicTo(94.31547f, 26.202402f, 94.73333f, 27.135735f, 94.73333f, 28.166666f);
        pathInstancePath2.lineTo(94.73333f, 28.166666f);
        pathInstancePath2.lineTo(94.73333f, 82.333336f);
        pathInstancePath2.cubicTo(94.73333f, 83.364265f, 94.31547f, 84.2976f, 93.63986f, 84.9732f);
        pathInstancePath2.cubicTo(92.964264f, 85.648796f, 92.03093f, 86.066666f, 91.0f, 86.066666f);
        pathInstancePath2.lineTo(91.0f, 86.066666f);
        pathInstancePath2.lineTo(13.0f, 86.066666f);
        pathInstancePath2.cubicTo(11.969069f, 86.066666f, 11.035735f, 85.648796f, 10.360135f, 84.9732f);
        pathInstancePath2.cubicTo(9.684534f, 84.2976f, 9.266666f, 83.364265f, 9.266666f, 82.333336f);
        pathInstancePath2.lineTo(9.266666f, 82.333336f);
        pathInstancePath2.lineTo(9.266666f, 21.666666f);
        pathInstancePath2.cubicTo(9.266666f, 20.635735f, 9.684534f, 19.702402f, 10.360135f, 19.026802f);
        pathInstancePath2.cubicTo(11.035735f, 18.3512f, 11.969069f, 17.933332f, 13.0f, 17.933332f);
        pathInstancePath2.lineTo(13.0f, 17.933332f);
        pathInstancePath2.lineTo(37.7062f, 17.933332f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.2f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(8.666667f, 41.166668f);
        pathInstancePath3.lineTo(95.333336f, 41.166668f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
