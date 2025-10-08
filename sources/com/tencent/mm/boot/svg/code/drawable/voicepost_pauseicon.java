package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class voicepost_pauseicon extends c {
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
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-15028967);
            paintInstancePaint4.setStrokeWidth(3.6f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(36.0f, 1.7999992f);
            pathInstancePath.cubicTo(54.888138f, 1.7999992f, 70.2f, 17.11186f, 70.2f, 36.0f);
            pathInstancePath.cubicTo(70.2f, 54.888138f, 54.888138f, 70.2f, 36.0f, 70.2f);
            pathInstancePath.cubicTo(17.11186f, 70.2f, 1.7999992f, 54.888138f, 1.7999992f, 36.0f);
            pathInstancePath.cubicTo(1.7999992f, 17.11186f, 17.11186f, 1.7999992f, 36.0f, 1.7999992f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-15028967);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(24.0f, 19.5f);
            pathInstancePath2.lineTo(29.4f, 19.5f);
            pathInstancePath2.lineTo(29.4f, 52.5f);
            pathInstancePath2.lineTo(24.0f, 52.5f);
            pathInstancePath2.lineTo(24.0f, 19.5f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(-15028967);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(42.59999f, 19.5f);
            pathInstancePath3.lineTo(47.999992f, 19.5f);
            pathInstancePath3.lineTo(47.999992f, 52.5f);
            pathInstancePath3.lineTo(42.59999f, 52.5f);
            pathInstancePath3.lineTo(42.59999f, 19.5f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
