package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_unselect_regular extends c {
    private final int width = 26;
    private final int height = 26;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 26;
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
            pathInstancePath.moveTo(1.6f, 13.0f);
            pathInstancePath.cubicTo(1.6f, 6.7039537f, 6.7039537f, 1.6f, 13.0f, 1.6f);
            pathInstancePath.lineTo(13.0f, 1.6f);
            pathInstancePath.cubicTo(19.296047f, 1.6f, 24.4f, 6.7039537f, 24.4f, 13.0f);
            pathInstancePath.lineTo(24.4f, 13.0f);
            pathInstancePath.cubicTo(24.4f, 19.296047f, 19.296047f, 24.4f, 13.0f, 24.4f);
            pathInstancePath.lineTo(13.0f, 24.4f);
            pathInstancePath.cubicTo(6.7039537f, 24.4f, 1.6f, 19.296047f, 1.6f, 13.0f);
            pathInstancePath.lineTo(1.6f, 13.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
