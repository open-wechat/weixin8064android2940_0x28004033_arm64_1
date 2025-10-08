package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_bullet_close extends c {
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
        pathInstancePath.lineTo(31.509188f, 50.399616f);
        pathInstancePath.cubicTo(31.472355f, 51.60279f, 31.546268f, 52.808727f, 31.730928f, 54.000824f);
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
        pathInstancePath.moveTo(37.776936f, 36.667797f);
        pathInstancePath.lineTo(37.21142f, 37.21142f);
        pathInstancePath.cubicTo(36.92192f, 37.500916f, 36.64343f, 37.79725f, 36.375946f, 38.0999f);
        pathInstancePath.lineTo(35.4f, 38.1f);
        pathInstancePath.cubicTo(34.405888f, 38.1f, 33.6f, 37.294113f, 33.6f, 36.3f);
        pathInstancePath.cubicTo(33.6f, 35.30589f, 34.405888f, 34.5f, 35.4f, 34.5f);
        pathInstancePath.lineTo(40.600315f, 34.49963f);
        pathInstancePath.cubicTo(39.610622f, 35.124672f, 38.664913f, 35.847393f, 37.776936f, 36.667797f);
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
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(61.6066f, 40.3934f);
        pathInstancePath2.cubicTo(67.46447f, 46.251263f, 67.46447f, 55.748737f, 61.6066f, 61.6066f);
        pathInstancePath2.cubicTo(55.748737f, 67.46447f, 46.251263f, 67.46447f, 40.3934f, 61.6066f);
        pathInstancePath2.cubicTo(34.535534f, 55.748737f, 34.535534f, 46.251263f, 40.3934f, 40.3934f);
        pathInstancePath2.cubicTo(46.251263f, 34.535534f, 55.748737f, 34.535534f, 61.6066f, 40.3934f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(41.765602f, 44.31238f);
        pathInstancePath2.cubicTo(38.52918f, 48.769787f, 38.920303f, 55.04234f, 42.938984f, 59.061016f);
        pathInstancePath2.cubicTo(46.95766f, 63.079697f, 53.230213f, 63.47082f, 57.68762f, 60.234398f);
        pathInstancePath2.lineTo(41.765602f, 44.31238f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(44.31238f, 41.765602f);
        pathInstancePath2.lineTo(60.234398f, 57.68762f);
        pathInstancePath2.cubicTo(63.47082f, 53.230213f, 63.079697f, 46.95766f, 59.061016f, 42.938984f);
        pathInstancePath2.cubicTo(55.04234f, 38.920303f, 48.769787f, 38.52918f, 44.31238f, 41.765602f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
