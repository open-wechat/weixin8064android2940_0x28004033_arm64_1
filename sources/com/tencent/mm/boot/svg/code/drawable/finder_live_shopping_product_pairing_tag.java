package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_shopping_product_pairing_tag extends c {
    private final int width = 8;
    private final int height = 8;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 8;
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
            paintInstancePaint3.setColor(-1);
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.0f, 0.0f);
            pathInstancePath.cubicTo(6.209139f, 0.0f, 8.0f, 1.7908609f, 8.0f, 4.0f);
            pathInstancePath.cubicTo(8.0f, 6.209139f, 6.209139f, 8.0f, 4.0f, 8.0f);
            pathInstancePath.cubicTo(1.7908609f, 8.0f, 0.0f, 6.209139f, 0.0f, 4.0f);
            pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint4.setColor(-2142483380);
            paintInstancePaint4.setStrokeWidth(2.0f);
            paintInstancePaint4.setColor(-2142483380);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(4.0f, 1.0f);
            pathInstancePath2.cubicTo(5.6568546f, 1.0f, 7.0f, 2.3431456f, 7.0f, 4.0f);
            pathInstancePath2.cubicTo(7.0f, 5.6568546f, 5.6568546f, 7.0f, 4.0f, 7.0f);
            pathInstancePath2.cubicTo(2.3431456f, 7.0f, 1.0f, 5.6568546f, 1.0f, 4.0f);
            pathInstancePath2.cubicTo(1.0f, 2.3431456f, 2.3431456f, 1.0f, 4.0f, 1.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
