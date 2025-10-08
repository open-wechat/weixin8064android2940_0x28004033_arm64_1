package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class tips_background_dark extends c {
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
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-13882324);
            paintInstancePaint5.setColor(268435455);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.5f, 8.5f);
            pathInstancePath.cubicTo(0.5f, 4.081722f, 4.081722f, 0.5f, 8.5f, 0.5f);
            pathInstancePath.lineTo(191.5f, 0.5f);
            pathInstancePath.cubicTo(195.91827f, 0.5f, 199.5f, 4.081722f, 199.5f, 8.5f);
            pathInstancePath.lineTo(199.5f, 92.5f);
            pathInstancePath.cubicTo(199.5f, 96.91828f, 195.91827f, 100.5f, 191.5f, 100.5f);
            pathInstancePath.lineTo(8.5f, 100.5f);
            pathInstancePath.cubicTo(4.081722f, 100.5f, 0.5f, 96.91828f, 0.5f, 92.5f);
            pathInstancePath.lineTo(0.5f, 8.5f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
