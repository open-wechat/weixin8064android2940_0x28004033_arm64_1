package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_float_window_on extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(3.6f);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(36.0f, 7.799999f);
            pathInstancePath.cubicTo(51.574432f, 7.799999f, 64.2f, 20.425568f, 64.2f, 36.0f);
            pathInstancePath.cubicTo(64.2f, 51.574432f, 51.574432f, 64.2f, 36.0f, 64.2f);
            pathInstancePath.cubicTo(20.425568f, 64.2f, 7.799999f, 51.574432f, 7.799999f, 36.0f);
            pathInstancePath.cubicTo(7.799999f, 20.425568f, 20.425568f, 7.799999f, 36.0f, 7.799999f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(36.0f, 19.8f);
            pathInstancePath2.cubicTo(44.947014f, 19.8f, 52.2f, 27.052986f, 52.2f, 36.0f);
            pathInstancePath2.cubicTo(52.2f, 44.947014f, 44.947014f, 52.2f, 36.0f, 52.2f);
            pathInstancePath2.cubicTo(27.052986f, 52.2f, 19.8f, 44.947014f, 19.8f, 36.0f);
            pathInstancePath2.cubicTo(19.8f, 27.052986f, 27.052986f, 19.8f, 36.0f, 19.8f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
