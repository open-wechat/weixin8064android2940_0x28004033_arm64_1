package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_rectangle_dark extends c {
    private final int width = 2;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 2;
        }
        if (i16 == 1) {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(436207615);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 1.0f);
            pathInstancePath.cubicTo(0.0f, 0.44771522f, 0.44771522f, 0.0f, 1.0f, 0.0f);
            pathInstancePath.lineTo(1.0f, 0.0f);
            pathInstancePath.cubicTo(1.5522847f, 0.0f, 2.0f, 0.44771522f, 2.0f, 1.0f);
            pathInstancePath.lineTo(2.0f, 15.0f);
            pathInstancePath.cubicTo(2.0f, 15.552285f, 1.5522847f, 16.0f, 1.0f, 16.0f);
            pathInstancePath.lineTo(1.0f, 16.0f);
            pathInstancePath.cubicTo(0.44771522f, 16.0f, 0.0f, 15.552285f, 0.0f, 15.0f);
            pathInstancePath.lineTo(0.0f, 1.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
