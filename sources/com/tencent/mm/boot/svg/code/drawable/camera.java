package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class camera extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.001331f, 33.0f);
        pathInstancePath.cubicTo(17.239172f, 33.0f, 15.0f, 35.236286f, 15.0f, 38.00532f);
        pathInstancePath.lineTo(15.0f, 67.994675f);
        pathInstancePath.cubicTo(15.0f, 70.75904f, 17.233757f, 73.0f, 20.001331f, 73.0f);
        pathInstancePath.lineTo(75.998665f, 73.0f);
        pathInstancePath.cubicTo(78.760826f, 73.0f, 81.0f, 70.76372f, 81.0f, 67.994675f);
        pathInstancePath.lineTo(81.0f, 38.00532f);
        pathInstancePath.cubicTo(81.0f, 35.24096f, 78.76624f, 33.0f, 75.998665f, 33.0f);
        pathInstancePath.lineTo(20.001331f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.230534f, 24.0f);
        pathInstancePath.lineTo(48.0f, 24.0f);
        pathInstancePath.lineTo(48.0f, 33.0f);
        pathInstancePath.lineTo(27.74054f, 33.0f);
        pathInstancePath.cubicTo(33.113003f, 33.0f, 35.999054f, 24.0f, 41.230534f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(68.25946f, 33.0f);
        pathInstancePath.cubicTo(62.886997f, 33.0f, 60.000946f, 24.0f, 54.7683f, 24.0f);
        pathInstancePath.lineTo(48.0f, 24.0f);
        pathInstancePath.lineTo(48.0f, 33.0f);
        pathInstancePath.lineTo(68.25946f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.0f, 36.0f);
        pathInstancePath.cubicTo(56.83692f, 36.0f, 64.0f, 43.16308f, 64.0f, 52.0f);
        pathInstancePath.cubicTo(64.0f, 60.83692f, 56.83692f, 68.0f, 48.0f, 68.0f);
        pathInstancePath.cubicTo(39.16308f, 68.0f, 32.0f, 60.83692f, 32.0f, 52.0f);
        pathInstancePath.cubicTo(32.0f, 43.16308f, 39.16308f, 36.0f, 48.0f, 36.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(58.0f, 52.0f);
        pathInstancePath.cubicTo(58.0f, 57.523f, 53.523f, 62.0f, 48.0f, 62.0f);
        pathInstancePath.cubicTo(42.477f, 62.0f, 38.0f, 57.523f, 38.0f, 52.0f);
        pathInstancePath.cubicTo(38.0f, 46.477f, 42.477f, 42.0f, 48.0f, 42.0f);
        pathInstancePath.cubicTo(53.523f, 42.0f, 58.0f, 46.477f, 58.0f, 52.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 27.0f);
        pathInstancePath.lineTo(27.0f, 27.0f);
        pathInstancePath.lineTo(27.0f, 30.0f);
        pathInstancePath.lineTo(18.0f, 30.0f);
        pathInstancePath.lineTo(18.0f, 27.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
