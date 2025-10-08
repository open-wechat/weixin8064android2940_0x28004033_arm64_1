package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_unmute_icon extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(24.0f, 25.4992f);
                pathInstancePath.lineTo(35.4f, 14.0992f);
                pathInstancePath.cubicTo(36.6f, 12.8992f, 38.4f, 12.8992f, 39.6f, 14.0992f);
                pathInstancePath.cubicTo(40.2f, 14.6992f, 40.5f, 15.2992f, 40.5f, 16.1992f);
                pathInstancePath.lineTo(40.5f, 55.7992f);
                pathInstancePath.cubicTo(40.5f, 57.5992f, 39.3f, 58.7992f, 37.5f, 58.7992f);
                pathInstancePath.cubicTo(36.6f, 58.7992f, 36.0f, 58.4992f, 35.4f, 57.8992f);
                pathInstancePath.lineTo(24.0f, 46.4992f);
                pathInstancePath.lineTo(10.5f, 46.4992f);
                pathInstancePath.cubicTo(8.7f, 46.4992f, 7.5f, 45.2992f, 7.5f, 43.4992f);
                pathInstancePath.lineTo(7.5f, 28.4992f);
                pathInstancePath.cubicTo(7.5f, 26.6992f, 8.7f, 25.4992f, 10.5f, 25.4992f);
                pathInstancePath.lineTo(24.0f, 25.4992f);
                pathInstancePath.close();
                pathInstancePath.moveTo(52.8003f, 50.3991f);
                pathInstancePath.lineTo(56.1003f, 53.6991f);
                pathInstancePath.lineTo(56.4003f, 53.3991f);
                pathInstancePath.cubicTo(61.2003f, 48.5991f, 63.6003f, 42.5991f, 63.6003f, 35.9991f);
                pathInstancePath.cubicTo(63.6003f, 29.3991f, 60.9003f, 23.0991f, 56.4003f, 18.5991f);
                pathInstancePath.lineTo(56.1003f, 18.2991f);
                pathInstancePath.lineTo(52.8003f, 21.5991f);
                pathInstancePath.lineTo(53.1003f, 21.8991f);
                pathInstancePath.cubicTo(56.7003f, 25.7991f, 58.8003f, 30.5991f, 58.8003f, 35.9991f);
                pathInstancePath.cubicTo(58.8003f, 41.3991f, 57.0003f, 46.1991f, 53.1003f, 50.0991f);
                pathInstancePath.lineTo(52.8003f, 50.3991f);
                pathInstancePath.close();
                pathInstancePath.moveTo(46.8003f, 44.3991f);
                pathInstancePath.lineTo(50.1003f, 47.6991f);
                pathInstancePath.lineTo(50.4003f, 47.3991f);
                pathInstancePath.cubicTo(53.4003f, 44.3991f, 55.2003f, 40.1991f, 55.2003f, 35.9991f);
                pathInstancePath.cubicTo(55.2003f, 31.7991f, 53.4003f, 27.5991f, 50.4003f, 24.5991f);
                pathInstancePath.lineTo(50.1003f, 24.2991f);
                pathInstancePath.lineTo(46.8003f, 27.5991f);
                pathInstancePath.lineTo(47.1003f, 27.8991f);
                pathInstancePath.cubicTo(49.2003f, 29.9991f, 50.4003f, 32.9991f, 50.4003f, 35.9991f);
                pathInstancePath.cubicTo(50.4003f, 38.9991f, 49.2003f, 41.9991f, 47.1003f, 44.0991f);
                pathInstancePath.lineTo(46.8003f, 44.3991f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
