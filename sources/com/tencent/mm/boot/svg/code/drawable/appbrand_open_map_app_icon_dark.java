package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_open_map_app_icon_dark extends c {
    private final int width = 44;
    private final int height = 44;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 44;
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
            paintInstancePaint3.setColor(-14803426);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 10.0f);
            pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
            pathInstancePath.lineTo(34.0f, 0.0f);
            pathInstancePath.cubicTo(39.522846f, 0.0f, 44.0f, 4.4771523f, 44.0f, 10.0f);
            pathInstancePath.lineTo(44.0f, 34.0f);
            pathInstancePath.cubicTo(44.0f, 39.522846f, 39.522846f, 44.0f, 34.0f, 44.0f);
            pathInstancePath.lineTo(10.0f, 44.0f);
            pathInstancePath.cubicTo(4.4771523f, 44.0f, 0.0f, 39.522846f, 0.0f, 34.0f);
            pathInstancePath.lineTo(0.0f, 10.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
