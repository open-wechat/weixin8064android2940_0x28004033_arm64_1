package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_music3 extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(38.4457f, 7.6582f);
            pathInstancePath.cubicTo(36.7889f, 7.6582f, 35.4457f, 9.00135f, 35.4457f, 10.6582f);
            pathInstancePath.lineTo(35.4457f, 41.64f);
            pathInstancePath.lineTo(35.4369f, 42.9763f);
            pathInstancePath.cubicTo(35.4369f, 46.437f, 34.4217f, 47.0366f, 30.5f, 47.3507f);
            pathInstancePath.cubicTo(29.1323f, 47.4602f, 27.697f, 47.5151f, 26.2632f, 47.8993f);
            pathInstancePath.cubicTo(19.4616f, 49.7218f, 15.1105f, 55.5389f, 16.5449f, 60.8923f);
            pathInstancePath.cubicTo(17.9794f, 66.2456f, 24.656f, 69.1079f, 31.4577f, 67.2854f);
            pathInstancePath.cubicTo(37.4877f, 65.6697f, 41.5916f, 60.9144f, 41.4457f, 56.126f);
            pathInstancePath.lineTo(41.4457f, 23.5568f);
            pathInstancePath.cubicTo(41.4457f, 23.4439f, 41.5388f, 23.3532f, 41.6517f, 23.3583f);
            pathInstancePath.cubicTo(43.5309f, 23.4445f, 46.3136f, 23.9479f, 48.2955f, 26.5375f);
            pathInstancePath.cubicTo(50.1226f, 28.9249f, 50.0014f, 31.2496f, 49.8845f, 33.4938f);
            pathInstancePath.cubicTo(49.8651f, 33.8656f, 49.8458f, 34.2352f, 49.8356f, 34.6024f);
            pathInstancePath.cubicTo(49.8292f, 34.8312f, 50.0696f, 34.9703f, 50.2484f, 34.8274f);
            pathInstancePath.cubicTo(52.6917f, 32.8753f, 55.0558f, 25.9132f, 52.4038f, 20.1467f);
            pathInstancePath.cubicTo(50.0015f, 14.9231f, 45.1264f, 12.7697f, 42.1859f, 11.8837f);
            pathInstancePath.cubicTo(41.7509f, 11.7527f, 41.4457f, 11.3583f, 41.4457f, 10.9041f);
            pathInstancePath.lineTo(41.4457f, 10.6582f);
            pathInstancePath.cubicTo(41.4457f, 9.00135f, 40.1026f, 7.6582f, 38.4457f, 7.6582f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
