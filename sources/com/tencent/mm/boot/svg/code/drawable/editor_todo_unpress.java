package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class editor_todo_unpress extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 28.8f);
        pathInstancePath.cubicTo(0.0f, 12.894198f, 12.894198f, 0.0f, 28.8f, 0.0f);
        pathInstancePath.lineTo(115.2f, 0.0f);
        pathInstancePath.cubicTo(131.1058f, 0.0f, 144.0f, 12.894198f, 144.0f, 28.8f);
        pathInstancePath.lineTo(144.0f, 115.2f);
        pathInstancePath.cubicTo(144.0f, 131.1058f, 131.1058f, 144.0f, 115.2f, 144.0f);
        pathInstancePath.lineTo(28.8f, 144.0f);
        pathInstancePath.cubicTo(12.894198f, 144.0f, 0.0f, 131.1058f, 0.0f, 115.2f);
        pathInstancePath.lineTo(0.0f, 28.8f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-14477034);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(94.2f, 67.7346f);
        pathInstancePath2.lineTo(94.2f, 89.8806f);
        pathInstancePath2.cubicTo(94.2f, 92.2656f, 92.265f, 94.2006f, 89.88f, 94.2006f);
        pathInstancePath2.lineTo(55.32f, 94.2006f);
        pathInstancePath2.cubicTo(52.935f, 94.2006f, 51.0f, 92.2656f, 51.0f, 89.8806f);
        pathInstancePath2.lineTo(51.0f, 55.3206f);
        pathInstancePath2.cubicTo(51.0f, 52.9326f, 52.935f, 51.0006f, 55.32f, 51.0006f);
        pathInstancePath2.lineTo(89.88f, 51.0006f);
        pathInstancePath2.cubicTo(90.219f, 51.0006f, 90.552f, 51.0396f, 90.867f, 51.1146f);
        pathInstancePath2.lineTo(87.6f, 54.6006f);
        pathInstancePath2.lineTo(55.32f, 54.6006f);
        pathInstancePath2.cubicTo(54.921f, 54.6006f, 54.6f, 54.9216f, 54.6f, 55.3206f);
        pathInstancePath2.lineTo(54.6f, 89.8806f);
        pathInstancePath2.cubicTo(54.6f, 90.2766f, 54.921f, 90.6006f, 55.32f, 90.6006f);
        pathInstancePath2.lineTo(89.88f, 90.6006f);
        pathInstancePath2.cubicTo(90.279f, 90.6006f, 90.6f, 90.2766f, 90.6f, 89.8806f);
        pathInstancePath2.lineTo(90.6f, 71.5746f);
        pathInstancePath2.lineTo(94.2f, 67.7346f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(3.6f);
        paintInstancePaint7.setStrokeCap(Paint.Cap.SQUARE);
        paintInstancePaint7.setStrokeJoin(Paint.Join.MITER);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(63.648f, 67.40708f);
        pathInstancePath3.lineTo(73.50063f, 78.48f);
        pathInstancePath3.lineTo(96.0f, 54.48867f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
