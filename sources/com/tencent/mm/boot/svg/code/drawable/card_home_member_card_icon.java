package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class card_home_member_card_icon extends c {
    private final int width = 66;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 66;
        }
        if (i16 == 1) {
            return 48;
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
            paintInstancePaint3.setColor(-15683841);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.1875f, 2.88f);
            pathInstancePath.cubicTo(0.1875f, 1.2894199f, 1.4769199f, 0.0f, 3.0675f, 0.0f);
            pathInstancePath.lineTo(62.9325f, 0.0f);
            pathInstancePath.cubicTo(64.52308f, 0.0f, 65.8125f, 1.2894199f, 65.8125f, 2.88f);
            pathInstancePath.lineTo(65.8125f, 45.12f);
            pathInstancePath.cubicTo(65.8125f, 46.71058f, 64.52308f, 48.0f, 62.9325f, 48.0f);
            pathInstancePath.lineTo(3.0675f, 48.0f);
            pathInstancePath.cubicTo(1.4769199f, 48.0f, 0.1875f, 46.71058f, 0.1875f, 45.12f);
            pathInstancePath.lineTo(0.1875f, 2.88f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(14.4375f, 9.081081f);
            pathInstancePath2.cubicTo(17.854763f, 9.081081f, 20.625f, 11.69477f, 20.625f, 14.918919f);
            pathInstancePath2.cubicTo(20.625f, 18.143068f, 17.854763f, 20.756756f, 14.4375f, 20.756756f);
            pathInstancePath2.cubicTo(11.020238f, 20.756756f, 8.25f, 18.143068f, 8.25f, 14.918919f);
            pathInstancePath2.cubicTo(8.25f, 11.69477f, 11.020238f, 9.081081f, 14.4375f, 9.081081f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-1);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(8.25f, 29.837837f);
            pathInstancePath3.lineTo(55.0f, 29.837837f);
            pathInstancePath3.lineTo(55.0f, 36.705883f);
            pathInstancePath3.lineTo(8.25f, 36.705883f);
            pathInstancePath3.lineTo(8.25f, 29.837837f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
