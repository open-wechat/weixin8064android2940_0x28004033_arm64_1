package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class card_coupon_icon extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-353221);
        paintInstancePaint4.setStrokeWidth(3.6f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(6.3f, 28.78878f);
        pathInstancePath.cubicTo(9.583951f, 29.583998f, 12.027272f, 32.505836f, 12.027272f, 36.0f);
        pathInstancePath.cubicTo(12.027272f, 39.494164f, 9.583951f, 42.416004f, 6.3f, 43.21122f);
        pathInstancePath.lineTo(6.3f, 55.5f);
        pathInstancePath.cubicTo(6.3f, 56.162743f, 6.8372583f, 56.7f, 7.5f, 56.7f);
        pathInstancePath.lineTo(64.5f, 56.7f);
        pathInstancePath.cubicTo(65.16274f, 56.7f, 65.7f, 56.162743f, 65.7f, 55.5f);
        pathInstancePath.lineTo(65.7f, 43.21122f);
        pathInstancePath.cubicTo(62.41605f, 42.416004f, 59.97273f, 39.494164f, 59.97273f, 36.0f);
        pathInstancePath.cubicTo(59.97273f, 32.50552f, 62.41649f, 29.58347f, 65.70089f, 28.788565f);
        pathInstancePath.lineTo(65.7f, 16.5f);
        pathInstancePath.cubicTo(65.7f, 15.837258f, 65.16274f, 15.3f, 64.5f, 15.3f);
        pathInstancePath.lineTo(7.5f, 15.3f);
        pathInstancePath.cubicTo(6.8372583f, 15.3f, 6.3f, 15.837258f, 6.3f, 16.5f);
        pathInstancePath.lineTo(6.3f, 28.78878f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-352965);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.818182f, 28.958097f);
        pathInstancePath2.cubicTo(21.818182f, 28.290884f, 22.359066f, 27.75f, 23.02628f, 27.75f);
        pathInstancePath2.lineTo(46.382816f, 27.75f);
        pathInstancePath2.cubicTo(47.05003f, 27.75f, 47.59091f, 28.290884f, 47.59091f, 28.958097f);
        pathInstancePath2.lineTo(47.59091f, 30.141903f);
        pathInstancePath2.cubicTo(47.59091f, 30.809116f, 47.05003f, 31.35f, 46.382816f, 31.35f);
        pathInstancePath2.lineTo(23.02628f, 31.35f);
        pathInstancePath2.cubicTo(22.359066f, 31.35f, 21.818182f, 30.809116f, 21.818182f, 30.141903f);
        pathInstancePath2.lineTo(21.818182f, 28.958097f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-352965);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(21.818182f, 40.208096f);
        pathInstancePath3.cubicTo(21.818182f, 39.540882f, 22.359066f, 39.0f, 23.02628f, 39.0f);
        pathInstancePath3.lineTo(37.791904f, 39.0f);
        pathInstancePath3.cubicTo(38.459118f, 39.0f, 39.0f, 39.540882f, 39.0f, 40.208096f);
        pathInstancePath3.lineTo(39.0f, 41.391903f);
        pathInstancePath3.cubicTo(39.0f, 42.059116f, 38.459118f, 42.6f, 37.791904f, 42.6f);
        pathInstancePath3.lineTo(23.02628f, 42.6f);
        pathInstancePath3.cubicTo(22.359066f, 42.6f, 21.818182f, 42.059116f, 21.818182f, 41.391903f);
        pathInstancePath3.lineTo(21.818182f, 40.208096f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
