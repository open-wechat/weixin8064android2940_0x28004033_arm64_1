package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icon_filled_paragraph_dot extends c {
    private final int width = 6;
    private final int height = 6;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 6;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setColor(-436207616);
            paintInstancePaint4.setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.0f, 1.0f);
            pathInstancePath.cubicTo(4.1045694f, 1.0f, 5.0f, 1.8954304f, 5.0f, 3.0f);
            pathInstancePath.cubicTo(5.0f, 4.1045694f, 4.1045694f, 5.0f, 3.0f, 5.0f);
            pathInstancePath.cubicTo(1.8954304f, 5.0f, 1.0f, 4.1045694f, 1.0f, 3.0f);
            pathInstancePath.cubicTo(1.0f, 1.8954304f, 1.8954304f, 1.0f, 3.0f, 1.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
