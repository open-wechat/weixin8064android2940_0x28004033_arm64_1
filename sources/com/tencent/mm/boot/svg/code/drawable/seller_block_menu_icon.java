package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class seller_block_menu_icon extends c {
    private final int width = 39;
    private final int height = 9;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 39;
        }
        if (i16 == 1) {
            return 9;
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
            paintInstancePaint3.setColor(-2565928);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(9.0f, 0.0f);
            pathInstancePath.lineTo(9.0f, 9.0f);
            pathInstancePath.lineTo(0.0f, 9.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-2565928);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(15.0f, 0.0f);
            pathInstancePath2.lineTo(24.0f, 0.0f);
            pathInstancePath2.lineTo(24.0f, 9.0f);
            pathInstancePath2.lineTo(15.0f, 9.0f);
            pathInstancePath2.lineTo(15.0f, 0.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-2565928);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(30.0f, 0.0f);
            pathInstancePath3.lineTo(39.0f, 0.0f);
            pathInstancePath3.lineTo(39.0f, 9.0f);
            pathInstancePath3.lineTo(30.0f, 9.0f);
            pathInstancePath3.lineTo(30.0f, 0.0f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
