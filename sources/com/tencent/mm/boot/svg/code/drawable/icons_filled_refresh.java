package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_refresh extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(52.970562f, 22.029438f);
        pathInstancePath.cubicTo(57.31371f, 26.372583f, 60.0f, 32.37258f, 60.0f, 39.0f);
        pathInstancePath.cubicTo(60.0f, 52.254833f, 49.254833f, 63.0f, 36.0f, 63.0f);
        pathInstancePath.cubicTo(22.745167f, 63.0f, 12.0f, 52.254833f, 12.0f, 39.0f);
        pathInstancePath.cubicTo(12.0f, 25.745167f, 22.745167f, 15.0f, 36.0f, 15.0f);
        pathInstancePath.lineTo(36.0f, 21.0f);
        pathInstancePath.cubicTo(26.058874f, 21.0f, 18.0f, 29.058874f, 18.0f, 39.0f);
        pathInstancePath.cubicTo(18.0f, 48.941124f, 26.058874f, 57.0f, 36.0f, 57.0f);
        pathInstancePath.cubicTo(45.941124f, 57.0f, 54.0f, 48.941124f, 54.0f, 39.0f);
        pathInstancePath.cubicTo(54.0f, 34.155792f, 52.085682f, 29.629839f, 48.72792f, 26.272078f);
        pathInstancePath.lineTo(52.970562f, 22.029438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(31.63806f, 15.395418f);
        pathInstancePath.lineTo(26.485281f, 10.2426405f);
        pathInstancePath.lineTo(30.727922f, 6.0f);
        pathInstancePath.lineTo(42.395184f, 17.667261f);
        pathInstancePath.cubicTo(42.980972f, 18.253048f, 42.980972f, 19.202795f, 42.395184f, 19.788582f);
        pathInstancePath.lineTo(30.727922f, 31.455845f);
        pathInstancePath.lineTo(26.485281f, 27.213203f);
        pathInstancePath.lineTo(32.322514f, 21.375973f);
        pathInstancePath.cubicTo(24.145084f, 23.07356f, 18.0f, 30.319149f, 18.0f, 39.0f);
        pathInstancePath.cubicTo(18.0f, 48.941124f, 26.058874f, 57.0f, 36.0f, 57.0f);
        pathInstancePath.cubicTo(45.941124f, 57.0f, 54.0f, 48.941124f, 54.0f, 39.0f);
        pathInstancePath.cubicTo(54.0f, 34.155792f, 52.085682f, 29.629839f, 48.72792f, 26.272078f);
        pathInstancePath.lineTo(52.970562f, 22.029438f);
        pathInstancePath.cubicTo(57.31371f, 26.372583f, 60.0f, 32.37258f, 60.0f, 39.0f);
        pathInstancePath.cubicTo(60.0f, 52.254833f, 49.254833f, 63.0f, 36.0f, 63.0f);
        pathInstancePath.cubicTo(22.745167f, 63.0f, 12.0f, 52.254833f, 12.0f, 39.0f);
        pathInstancePath.cubicTo(12.0f, 27.234737f, 20.465796f, 17.446768f, 31.63806f, 15.395418f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
