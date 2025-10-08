package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_channels_bullet_2 extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(51.0f, 13.5f);
        pathInstancePath.cubicTo(55.142136f, 13.5f, 58.5f, 16.857864f, 58.5f, 21.0f);
        pathInstancePath.lineTo(58.5f, 25.5f);
        pathInstancePath.lineTo(64.2f, 25.5f);
        pathInstancePath.cubicTo(65.194115f, 25.5f, 66.0f, 26.305887f, 66.0f, 27.3f);
        pathInstancePath.cubicTo(66.0f, 28.294113f, 65.194115f, 29.1f, 64.2f, 29.1f);
        pathInstancePath.lineTo(46.8f, 29.1f);
        pathInstancePath.cubicTo(45.80589f, 29.1f, 45.0f, 28.294113f, 45.0f, 27.3f);
        pathInstancePath.cubicTo(45.0f, 26.305887f, 45.80589f, 25.5f, 46.8f, 25.5f);
        pathInstancePath.lineTo(54.899f, 25.5f);
        pathInstancePath.lineTo(54.9f, 21.0f);
        pathInstancePath.cubicTo(54.9f, 18.98071f, 53.365353f, 17.319855f, 51.398754f, 17.120134f);
        pathInstancePath.lineTo(51.0f, 17.1f);
        pathInstancePath.lineTo(15.0f, 17.1f);
        pathInstancePath.cubicTo(12.980709f, 17.1f, 11.319854f, 18.63465f, 11.120135f, 20.601248f);
        pathInstancePath.lineTo(11.1f, 21.0f);
        pathInstancePath.lineTo(11.1f, 46.5f);
        pathInstancePath.cubicTo(11.1f, 48.51929f, 12.634649f, 50.180145f, 14.601248f, 50.379864f);
        pathInstancePath.lineTo(15.0f, 50.4f);
        pathInstancePath.lineTo(23.1f, 50.4f);
        pathInstancePath.lineTo(23.097f, 57.3f);
        pathInstancePath.lineTo(30.010162f, 50.4f);
        pathInstancePath.lineTo(51.0f, 50.4f);
        pathInstancePath.cubicTo(53.01929f, 50.4f, 54.680145f, 48.865353f, 54.879864f, 46.898754f);
        pathInstancePath.lineTo(54.9f, 46.5f);
        pathInstancePath.lineTo(54.899f, 32.7f);
        pathInstancePath.lineTo(58.5f, 32.7f);
        pathInstancePath.lineTo(58.5f, 46.5f);
        pathInstancePath.cubicTo(58.5f, 50.642136f, 55.142136f, 54.0f, 51.0f, 54.0f);
        pathInstancePath.lineTo(31.5f, 54.0f);
        pathInstancePath.lineTo(24.62132f, 60.87f);
        pathInstancePath.cubicTo(23.449747f, 62.041573f, 21.550253f, 62.041573f, 20.37868f, 60.87f);
        pathInstancePath.cubicTo(19.81607f, 60.307392f, 19.5f, 59.56565f, 19.5f, 58.77f);
        pathInstancePath.lineTo(19.5f, 54.0f);
        pathInstancePath.lineTo(15.0f, 54.0f);
        pathInstancePath.cubicTo(10.857864f, 54.0f, 7.5f, 50.642136f, 7.5f, 46.5f);
        pathInstancePath.lineTo(7.5f, 21.0f);
        pathInstancePath.cubicTo(7.5f, 16.857864f, 10.857864f, 13.5f, 15.0f, 13.5f);
        pathInstancePath.lineTo(51.0f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.8f, 34.5f);
        pathInstancePath.cubicTo(47.794113f, 34.5f, 48.6f, 35.30589f, 48.6f, 36.3f);
        pathInstancePath.cubicTo(48.6f, 37.294113f, 47.794113f, 38.1f, 46.8f, 38.1f);
        pathInstancePath.lineTo(35.4f, 38.1f);
        pathInstancePath.cubicTo(34.405888f, 38.1f, 33.6f, 37.294113f, 33.6f, 36.3f);
        pathInstancePath.cubicTo(33.6f, 35.30589f, 34.405888f, 34.5f, 35.4f, 34.5f);
        pathInstancePath.lineTo(46.8f, 34.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.8f, 34.5f);
        pathInstancePath.cubicTo(26.794113f, 34.5f, 27.6f, 35.30589f, 27.6f, 36.3f);
        pathInstancePath.cubicTo(27.6f, 37.294113f, 26.794113f, 38.1f, 25.8f, 38.1f);
        pathInstancePath.lineTo(20.4f, 38.1f);
        pathInstancePath.cubicTo(19.405888f, 38.1f, 18.6f, 37.294113f, 18.6f, 36.3f);
        pathInstancePath.cubicTo(18.6f, 35.30589f, 19.405888f, 34.5f, 20.4f, 34.5f);
        pathInstancePath.lineTo(25.8f, 34.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.2f, 25.5f);
        pathInstancePath.cubicTo(38.19411f, 25.5f, 39.0f, 26.305887f, 39.0f, 27.3f);
        pathInstancePath.cubicTo(39.0f, 28.294113f, 38.19411f, 29.1f, 37.2f, 29.1f);
        pathInstancePath.lineTo(31.8f, 29.1f);
        pathInstancePath.cubicTo(30.805887f, 29.1f, 30.0f, 28.294113f, 30.0f, 27.3f);
        pathInstancePath.cubicTo(30.0f, 26.305887f, 30.805887f, 25.5f, 31.8f, 25.5f);
        pathInstancePath.lineTo(37.2f, 25.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
