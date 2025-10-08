package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_stop extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            paintInstancePaint3.setColor(-372399);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(16.0f, 0.0f);
            pathInstancePath.cubicTo(24.836555f, 0.0f, 32.0f, 7.1634436f, 32.0f, 16.0f);
            pathInstancePath.cubicTo(32.0f, 24.836555f, 24.836555f, 32.0f, 16.0f, 32.0f);
            pathInstancePath.cubicTo(7.1634436f, 32.0f, 0.0f, 24.836555f, 0.0f, 16.0f);
            pathInstancePath.cubicTo(0.0f, 7.1634436f, 7.1634436f, 0.0f, 16.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(10.0f, 11.0f);
            pathInstancePath2.cubicTo(10.0f, 10.447715f, 10.447715f, 10.0f, 11.0f, 10.0f);
            pathInstancePath2.lineTo(21.0f, 10.0f);
            pathInstancePath2.cubicTo(21.552284f, 10.0f, 22.0f, 10.447715f, 22.0f, 11.0f);
            pathInstancePath2.lineTo(22.0f, 21.0f);
            pathInstancePath2.cubicTo(22.0f, 21.552284f, 21.552284f, 22.0f, 21.0f, 22.0f);
            pathInstancePath2.lineTo(11.0f, 22.0f);
            pathInstancePath2.cubicTo(10.447715f, 22.0f, 10.0f, 21.552284f, 10.0f, 21.0f);
            pathInstancePath2.lineTo(10.0f, 11.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
