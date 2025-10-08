package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icons_outlined_insurance extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        pathInstancePath.moveTo(12.8f, 27.733334f);
        pathInstancePath.cubicTo(14.1254835f, 27.733334f, 15.2f, 26.658817f, 15.2f, 25.333334f);
        pathInstancePath.lineTo(15.199667f, 21.332666f);
        pathInstancePath.lineTo(4.0f, 21.333334f);
        pathInstancePath.cubicTo(3.2636204f, 21.333334f, 2.6666667f, 20.73638f, 2.6666667f, 20.0f);
        pathInstancePath.lineTo(2.6666667f, 17.333334f);
        pathInstancePath.cubicTo(2.6666667f, 10.238116f, 8.208692f, 4.4373074f, 15.200049f, 4.0236015f);
        pathInstancePath.lineTo(15.2f, 2.6666667f);
        pathInstancePath.lineTo(16.8f, 2.6666667f);
        pathInstancePath.lineTo(16.80054f, 4.0236363f);
        pathInstancePath.cubicTo(23.79162f, 4.4376345f, 29.333334f, 10.238316f, 29.333334f, 17.333334f);
        pathInstancePath.lineTo(29.333334f, 20.0f);
        pathInstancePath.cubicTo(29.333334f, 20.73638f, 28.73638f, 21.333334f, 28.0f, 21.333334f);
        pathInstancePath.lineTo(16.799667f, 21.332666f);
        pathInstancePath.lineTo(16.8f, 25.333334f);
        pathInstancePath.cubicTo(16.8f, 27.475529f, 15.116032f, 29.224413f, 12.99964f, 29.328438f);
        pathInstancePath.lineTo(12.8f, 29.333334f);
        pathInstancePath.cubicTo(10.590861f, 29.333334f, 8.8f, 27.542473f, 8.8f, 25.333334f);
        pathInstancePath.lineTo(10.4f, 25.333334f);
        pathInstancePath.cubicTo(10.4f, 26.658817f, 11.474517f, 27.733334f, 12.8f, 27.733334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.0f, 5.6f);
        pathInstancePath.cubicTo(9.519859f, 5.6f, 4.266667f, 10.853192f, 4.266667f, 17.333334f);
        pathInstancePath.lineTo(4.266667f, 19.733334f);
        pathInstancePath.lineTo(27.733334f, 19.733334f);
        pathInstancePath.lineTo(27.733334f, 17.333334f);
        pathInstancePath.cubicTo(27.733334f, 10.853192f, 22.48014f, 5.6f, 16.0f, 5.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.333334f, 9.733334f);
        pathInstancePath.lineTo(22.423265f, 10.904678f);
        pathInstancePath.lineTo(15.258624f, 17.571344f);
        pathInstancePath.cubicTo(14.9515085f, 17.857115f, 14.475808f, 17.857115f, 14.168693f, 17.571344f);
        pathInstancePath.lineTo(10.666667f, 14.312725f);
        pathInstancePath.lineTo(11.756598f, 13.14138f);
        pathInstancePath.lineTo(14.713658f, 15.892912f);
        pathInstancePath.lineTo(21.333334f, 9.733334f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
