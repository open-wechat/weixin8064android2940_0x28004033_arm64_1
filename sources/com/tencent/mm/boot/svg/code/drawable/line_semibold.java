package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class line_semibold extends c {
    private final int width = 12;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 12;
        }
        if (i16 == 1) {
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
            paintInstancePaint3.setColor(-855638017);
            paintInstancePaint3.setColor(-855638017);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.7998f, 5.2f);
            pathInstancePath.cubicTo(4.7998f, 4.537258f, 5.337058f, 4.0f, 5.9997997f, 4.0f);
            pathInstancePath.lineTo(5.9997997f, 4.0f);
            pathInstancePath.cubicTo(6.6625414f, 4.0f, 7.1998f, 4.537258f, 7.1998f, 5.2f);
            pathInstancePath.lineTo(7.1998f, 18.8f);
            pathInstancePath.cubicTo(7.1998f, 19.462742f, 6.6625414f, 20.0f, 5.9997997f, 20.0f);
            pathInstancePath.lineTo(5.9997997f, 20.0f);
            pathInstancePath.cubicTo(5.337058f, 20.0f, 4.7998f, 19.462742f, 4.7998f, 18.8f);
            pathInstancePath.lineTo(4.7998f, 5.2f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
