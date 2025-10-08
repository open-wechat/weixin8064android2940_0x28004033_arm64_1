package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class room_live_icon extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(24.0f, 0.0f);
            pathInstancePath.lineTo(24.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(1.5f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(12.0f, 2.75f);
            pathInstancePath2.cubicTo(17.108635f, 2.75f, 21.25f, 6.891366f, 21.25f, 12.0f);
            pathInstancePath2.cubicTo(21.25f, 17.108635f, 17.108635f, 21.25f, 12.0f, 21.25f);
            pathInstancePath2.cubicTo(6.891366f, 21.25f, 2.75f, 17.108635f, 2.75f, 12.0f);
            pathInstancePath2.cubicTo(2.75f, 6.891366f, 6.891366f, 2.75f, 12.0f, 2.75f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint5.setColor(-16777216);
            paintInstancePaint6.setColor(-16777216);
            paintInstancePaint6.setStrokeWidth(0.8333333f);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(12.0f, 6.5f);
            pathInstancePath3.cubicTo(15.037566f, 6.5f, 17.5f, 8.962434f, 17.5f, 12.0f);
            pathInstancePath3.cubicTo(17.5f, 15.037566f, 15.037566f, 17.5f, 12.0f, 17.5f);
            pathInstancePath3.cubicTo(8.962434f, 17.5f, 6.5f, 15.037566f, 6.5f, 12.0f);
            pathInstancePath3.cubicTo(6.5f, 8.962434f, 8.962434f, 6.5f, 12.0f, 6.5f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
