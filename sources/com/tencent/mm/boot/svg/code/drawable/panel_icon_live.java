package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class panel_icon_live extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(96.0f, 0.0f);
            pathInstancePath.lineTo(96.0f, 96.0f);
            pathInstancePath.lineTo(0.0f, 96.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(6.0f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(48.0f, 11.0f);
            pathInstancePath2.cubicTo(68.43454f, 11.0f, 85.0f, 27.565464f, 85.0f, 48.0f);
            pathInstancePath2.cubicTo(85.0f, 68.43454f, 68.43454f, 85.0f, 48.0f, 85.0f);
            pathInstancePath2.cubicTo(27.565464f, 85.0f, 11.0f, 68.43454f, 11.0f, 48.0f);
            pathInstancePath2.cubicTo(11.0f, 27.565464f, 27.565464f, 11.0f, 48.0f, 11.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint5.setColor(-16777216);
            paintInstancePaint6.setColor(-16777216);
            paintInstancePaint6.setStrokeWidth(3.3333333f);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(48.0f, 26.0f);
            pathInstancePath3.cubicTo(60.150265f, 26.0f, 70.0f, 35.849735f, 70.0f, 48.0f);
            pathInstancePath3.cubicTo(70.0f, 60.150265f, 60.150265f, 70.0f, 48.0f, 70.0f);
            pathInstancePath3.cubicTo(35.849735f, 70.0f, 26.0f, 60.150265f, 26.0f, 48.0f);
            pathInstancePath3.cubicTo(26.0f, 35.849735f, 35.849735f, 26.0f, 48.0f, 26.0f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
