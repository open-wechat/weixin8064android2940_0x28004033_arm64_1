package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_mini_unselect_regular extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 12;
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
            paintInstancePaint3.setColor(-16777216);
            paintInstancePaint3.setStrokeWidth(1.2f);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.6f, 6.0f);
            pathInstancePath.cubicTo(0.6f, 3.017662f, 3.017662f, 0.6f, 6.0f, 0.6f);
            pathInstancePath.lineTo(6.0000005f, 0.6f);
            pathInstancePath.cubicTo(8.982338f, 0.6f, 11.400001f, 3.017662f, 11.400001f, 6.0f);
            pathInstancePath.lineTo(11.400001f, 6.0000005f);
            pathInstancePath.cubicTo(11.400001f, 8.982338f, 8.982338f, 11.400001f, 6.0000005f, 11.400001f);
            pathInstancePath.lineTo(6.0f, 11.400001f);
            pathInstancePath.cubicTo(3.017662f, 11.400001f, 0.6f, 8.982338f, 0.6f, 6.0000005f);
            pathInstancePath.lineTo(0.6f, 6.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
