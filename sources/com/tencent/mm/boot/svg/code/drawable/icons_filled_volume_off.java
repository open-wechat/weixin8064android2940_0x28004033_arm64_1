package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_volume_off extends c {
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
        paintInstancePaint3.setColor(-16515072);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(27.18198f, 20.81802f);
        pathInstancePath.lineTo(33.9f, 14.1f);
        pathInstancePath.cubicTo(35.1f, 12.9f, 36.9f, 12.9f, 38.1f, 14.1f);
        pathInstancePath.cubicTo(38.7f, 14.7f, 39.0f, 15.3f, 39.0f, 16.2f);
        pathInstancePath.lineTo(39.0f, 32.63604f);
        pathInstancePath.lineTo(47.635643f, 41.271683f);
        pathInstancePath.cubicTo(48.456047f, 39.64947f, 48.9f, 37.824738f, 48.9f, 36.0f);
        pathInstancePath.cubicTo(48.9f, 33.0f, 47.7f, 30.0f, 45.6f, 27.9f);
        pathInstancePath.lineTo(45.3f, 27.6f);
        pathInstancePath.lineTo(48.6f, 24.3f);
        pathInstancePath.lineTo(48.9f, 24.6f);
        pathInstancePath.cubicTo(51.9f, 27.6f, 53.7f, 31.8f, 53.7f, 36.0f);
        pathInstancePath.cubicTo(53.7f, 39.056602f, 52.74665f, 42.113205f, 51.071224f, 44.707264f);
        pathInstancePath.lineTo(53.827003f, 47.463043f);
        pathInstancePath.cubicTo(56.190712f, 44.108547f, 57.3f, 40.239155f, 57.3f, 36.0f);
        pathInstancePath.cubicTo(57.3f, 30.6f, 55.2f, 25.8f, 51.6f, 21.9f);
        pathInstancePath.lineTo(51.3f, 21.6f);
        pathInstancePath.lineTo(54.6f, 18.3f);
        pathInstancePath.lineTo(54.9f, 18.6f);
        pathInstancePath.cubicTo(59.4f, 23.1f, 62.1f, 29.4f, 62.1f, 36.0f);
        pathInstancePath.cubicTo(62.1f, 41.460022f, 60.457474f, 46.50941f, 57.172424f, 50.808464f);
        pathInstancePath.lineTo(66.27565f, 59.91169f);
        pathInstancePath.lineTo(63.09367f, 63.09367f);
        pathInstancePath.lineTo(12.18198f, 12.18198f);
        pathInstancePath.lineTo(15.363961f, 9.0f);
        pathInstancePath.lineTo(27.18198f, 20.81802f);
        pathInstancePath.close();
        pathInstancePath.moveTo(39.0f, 45.36396f);
        pathInstancePath.lineTo(39.0f, 55.8f);
        pathInstancePath.cubicTo(39.0f, 57.6f, 37.8f, 58.8f, 36.0f, 58.8f);
        pathInstancePath.cubicTo(35.1f, 58.8f, 34.5f, 58.5f, 33.9f, 57.9f);
        pathInstancePath.lineTo(22.5f, 46.5f);
        pathInstancePath.lineTo(9.0f, 46.5f);
        pathInstancePath.cubicTo(7.2f, 46.5f, 6.0f, 45.3f, 6.0f, 43.5f);
        pathInstancePath.lineTo(6.0f, 28.5f);
        pathInstancePath.cubicTo(6.0f, 26.7f, 7.2f, 25.5f, 9.0f, 25.5f);
        pathInstancePath.lineTo(19.13604f, 25.5f);
        pathInstancePath.lineTo(39.0f, 45.36396f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
