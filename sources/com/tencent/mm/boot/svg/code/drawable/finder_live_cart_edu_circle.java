package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_cart_edu_circle extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setColor(-2130706433);
            paintInstancePaint3.setStrokeWidth(1.8f);
            paintInstancePaint3.setColor(-2130706433);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.0f, 0.9000001f);
            pathInstancePath.cubicTo(11.921222f, 0.9000001f, 15.1f, 4.0787783f, 15.1f, 8.0f);
            pathInstancePath.cubicTo(15.1f, 11.921222f, 11.921222f, 15.1f, 8.0f, 15.1f);
            pathInstancePath.cubicTo(4.0787783f, 15.1f, 0.9000001f, 11.921222f, 0.9000001f, 8.0f);
            pathInstancePath.cubicTo(0.9000001f, 4.0787783f, 4.0787783f, 0.9000001f, 8.0f, 0.9000001f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
