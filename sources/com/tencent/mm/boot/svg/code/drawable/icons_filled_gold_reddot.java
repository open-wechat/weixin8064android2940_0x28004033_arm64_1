package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_gold_reddot extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-372399);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.0f, 12.0f);
            pathInstancePath.cubicTo(8.0f, 9.790861f, 9.790861f, 8.0f, 12.0f, 8.0f);
            pathInstancePath.lineTo(12.0f, 8.0f);
            pathInstancePath.cubicTo(14.209139f, 8.0f, 16.0f, 9.790861f, 16.0f, 12.0f);
            pathInstancePath.lineTo(16.0f, 12.0f);
            pathInstancePath.cubicTo(16.0f, 14.209139f, 14.209139f, 16.0f, 12.0f, 16.0f);
            pathInstancePath.lineTo(12.0f, 16.0f);
            pathInstancePath.cubicTo(9.790861f, 16.0f, 8.0f, 14.209139f, 8.0f, 12.0f);
            pathInstancePath.lineTo(8.0f, 12.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint4.setColor(-7503);
            paintInstancePaint4.setStrokeWidth(1.2f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(8.6f, 12.0f);
            pathInstancePath2.cubicTo(8.6f, 10.1222315f, 10.1222315f, 8.6f, 12.0f, 8.6f);
            pathInstancePath2.lineTo(12.0f, 8.6f);
            pathInstancePath2.cubicTo(13.8777685f, 8.6f, 15.400001f, 10.1222315f, 15.400001f, 12.0f);
            pathInstancePath2.lineTo(15.400001f, 12.0f);
            pathInstancePath2.cubicTo(15.400001f, 13.8777685f, 13.8777685f, 15.400001f, 12.0f, 15.400001f);
            pathInstancePath2.lineTo(12.0f, 15.400001f);
            pathInstancePath2.cubicTo(10.1222315f, 15.400001f, 8.6f, 13.8777685f, 8.6f, 12.0f);
            pathInstancePath2.lineTo(8.6f, 12.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
