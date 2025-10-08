package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_channels_fav_thick extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.4111f, 6.6253f);
        pathInstancePath.cubicTo(34.8409f, 5.79125f, 37.1602f, 5.79188f, 38.5889f, 6.6253f);
        pathInstancePath.lineTo(60.4111f, 19.3549f);
        pathInstancePath.cubicTo(61.8409f, 20.189f, 63.0f, 22.2186f, 63.0f, 23.857f);
        pathInstancePath.lineTo(63.0f, 49.3733f);
        pathInstancePath.cubicTo(63.0f, 51.0256f, 61.8398f, 53.0419f, 60.4111f, 53.8753f);
        pathInstancePath.lineTo(38.5889f, 66.6049f);
        pathInstancePath.cubicTo(37.1591f, 67.439f, 34.8398f, 67.4384f, 33.4111f, 66.6049f);
        pathInstancePath.lineTo(11.5889f, 53.8753f);
        pathInstancePath.cubicTo(10.1591f, 53.0413f, 9.0f, 51.0116f, 9.0f, 49.3733f);
        pathInstancePath.lineTo(9.0f, 23.857f);
        pathInstancePath.cubicTo(9.0f, 22.2046f, 10.1602f, 20.1884f, 11.5889f, 19.3549f);
        pathInstancePath.lineTo(33.4111f, 6.6253f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.6f, 49.3733f);
        pathInstancePath.lineTo(12.6f, 25.1836f);
        pathInstancePath.lineTo(34.2f, 37.6544f);
        pathInstancePath.lineTo(34.2f, 62.8974f);
        pathInstancePath.lineTo(13.4028f, 50.7657f);
        pathInstancePath.cubicTo(13.0837f, 50.5795f, 12.6f, 49.7366f, 12.6f, 49.3733f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 34.5367f);
        pathInstancePath.lineTo(57.7577f, 21.9748f);
        pathInstancePath.lineTo(36.7749f, 9.7349f);
        pathInstancePath.cubicTo(36.4667f, 9.55507f, 35.5335f, 9.55499f, 35.2251f, 9.7349f);
        pathInstancePath.lineTo(14.2423f, 21.9748f);
        pathInstancePath.lineTo(36.0f, 34.5367f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.8f, 37.6544f);
        pathInstancePath.lineTo(37.8f, 62.8974f);
        pathInstancePath.lineTo(58.5972f, 50.7657f);
        pathInstancePath.cubicTo(58.921f, 50.5768f, 59.4f, 49.744f, 59.4f, 49.3733f);
        pathInstancePath.lineTo(59.4f, 25.1836f);
        pathInstancePath.lineTo(37.8f, 37.6544f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
