package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class live_net_normal_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-352965);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.0f, 4.0f);
            pathInstancePath.cubicTo(10.209139f, 4.0f, 12.0f, 5.790861f, 12.0f, 8.0f);
            pathInstancePath.cubicTo(12.0f, 10.209139f, 10.209139f, 12.0f, 8.0f, 12.0f);
            pathInstancePath.cubicTo(5.790861f, 12.0f, 4.0f, 10.209139f, 4.0f, 8.0f);
            pathInstancePath.cubicTo(4.0f, 5.790861f, 5.790861f, 4.0f, 8.0f, 4.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(16777215);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(16.0f, 0.0f);
            pathInstancePath2.lineTo(16.0f, 16.0f);
            pathInstancePath2.lineTo(0.0f, 16.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
