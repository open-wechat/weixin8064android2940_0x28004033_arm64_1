package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class attach_send_stop_pressed extends c {
    private final int width = 66;
    private final int height = 66;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 66;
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
            paintInstancePaint3.setColor(-372399);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(33.0f, 0.0f);
            pathInstancePath.cubicTo(51.225395f, 0.0f, 66.0f, 14.774603f, 66.0f, 33.0f);
            pathInstancePath.cubicTo(66.0f, 51.225395f, 51.225395f, 66.0f, 33.0f, 66.0f);
            pathInstancePath.cubicTo(14.774603f, 66.0f, 0.0f, 51.225395f, 0.0f, 33.0f);
            pathInstancePath.cubicTo(0.0f, 14.774603f, 14.774603f, 0.0f, 33.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(40.0f, 18.0f);
            pathInstancePath2.lineTo(44.0f, 18.0f);
            pathInstancePath2.lineTo(44.0f, 48.0f);
            pathInstancePath2.lineTo(40.0f, 48.0f);
            pathInstancePath2.lineTo(40.0f, 18.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-1);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(22.0f, 18.0f);
            pathInstancePath3.lineTo(26.0f, 18.0f);
            pathInstancePath3.lineTo(26.0f, 48.0f);
            pathInstancePath3.lineTo(22.0f, 48.0f);
            pathInstancePath3.lineTo(22.0f, 18.0f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(419430400);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(33.0f, 0.0f);
            pathInstancePath4.cubicTo(51.225395f, 0.0f, 66.0f, 14.774603f, 66.0f, 33.0f);
            pathInstancePath4.cubicTo(66.0f, 51.225395f, 51.225395f, 66.0f, 33.0f, 66.0f);
            pathInstancePath4.cubicTo(14.774603f, 66.0f, 0.0f, 51.225395f, 0.0f, 33.0f);
            pathInstancePath4.cubicTo(0.0f, 14.774603f, 14.774603f, 0.0f, 33.0f, 0.0f);
            pathInstancePath4.close();
            canvas.drawPath(pathInstancePath4, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
