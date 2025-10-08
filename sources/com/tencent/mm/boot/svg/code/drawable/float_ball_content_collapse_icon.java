package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_content_collapse_icon extends c {
    private final int width = 12;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 12;
        }
        if (i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(-855638017);
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.5f, 17.0f);
        pathInstancePath.cubicTo(4.5f, 16.171574f, 5.1715727f, 15.5f, 6.0f, 15.5f);
        pathInstancePath.lineTo(6.0f, 15.5f);
        pathInstancePath.cubicTo(6.8284273f, 15.5f, 7.5f, 16.171574f, 7.5f, 17.0f);
        pathInstancePath.lineTo(7.5f, 17.0f);
        pathInstancePath.cubicTo(7.5f, 17.828426f, 6.8284273f, 18.5f, 6.0f, 18.5f);
        pathInstancePath.lineTo(6.0f, 18.5f);
        pathInstancePath.cubicTo(5.1715727f, 18.5f, 4.5f, 17.828426f, 4.5f, 17.0f);
        pathInstancePath.lineTo(4.5f, 17.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        paintInstancePaint4.setColor(-855638017);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.5f, 12.0f);
        pathInstancePath2.cubicTo(4.5f, 11.171573f, 5.1715727f, 10.5f, 6.0f, 10.5f);
        pathInstancePath2.lineTo(6.0f, 10.5f);
        pathInstancePath2.cubicTo(6.8284273f, 10.5f, 7.5f, 11.171573f, 7.5f, 12.0f);
        pathInstancePath2.lineTo(7.5f, 12.0f);
        pathInstancePath2.cubicTo(7.5f, 12.828427f, 6.8284273f, 13.5f, 6.0f, 13.5f);
        pathInstancePath2.lineTo(6.0f, 13.5f);
        pathInstancePath2.cubicTo(5.1715727f, 13.5f, 4.5f, 12.828427f, 4.5f, 12.0f);
        pathInstancePath2.lineTo(4.5f, 12.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-855638017);
        paintInstancePaint5.setColor(-855638017);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.5f, 7.0f);
        pathInstancePath3.cubicTo(4.5f, 6.1715727f, 5.1715727f, 5.5f, 6.0f, 5.5f);
        pathInstancePath3.lineTo(6.0f, 5.5f);
        pathInstancePath3.cubicTo(6.8284273f, 5.5f, 7.5f, 6.1715727f, 7.5f, 7.0f);
        pathInstancePath3.lineTo(7.5f, 7.0f);
        pathInstancePath3.cubicTo(7.5f, 7.8284273f, 6.8284273f, 8.5f, 6.0f, 8.5f);
        pathInstancePath3.lineTo(6.0f, 8.5f);
        pathInstancePath3.cubicTo(5.1715727f, 8.5f, 4.5f, 7.8284273f, 4.5f, 7.0f);
        pathInstancePath3.lineTo(4.5f, 7.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
