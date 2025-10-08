package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_promote_redpacket_icon extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                pathInstancePath.moveTo(12.0006f, 12.0623f);
                pathInstancePath.cubicTo(11.1377f, 12.0623f, 10.4381f, 11.3627f, 10.4381f, 10.4998f);
                pathInstancePath.cubicTo(10.4381f, 9.63686f, 11.1377f, 8.9373f, 12.0006f, 8.9373f);
                pathInstancePath.cubicTo(12.8636f, 8.9373f, 13.5631f, 9.63686f, 13.5631f, 10.4998f);
                pathInstancePath.cubicTo(13.5631f, 11.3627f, 12.8636f, 12.0623f, 12.0006f, 12.0623f);
                pathInstancePath.moveTo(19.5f, 4.45182f);
                pathInstancePath.cubicTo(19.5f, 3.64993f, 18.8499f, 2.99988f, 18.0481f, 2.99988f);
                pathInstancePath.lineTo(5.95194f, 2.99988f);
                pathInstancePath.cubicTo(5.15006f, 2.99988f, 4.5f, 3.64993f, 4.5f, 4.45182f);
                pathInstancePath.lineTo(4.5f, 4.45182f);
                pathInstancePath.cubicTo(4.5f, 7.09548f, 6.79179f, 9.32399f, 9.92314f, 10.0203f);
                pathInstancePath.cubicTo(9.88157f, 10.188f, 9.85714f, 10.3623f, 9.85714f, 10.5429f);
                pathInstancePath.cubicTo(9.85714f, 10.6145f, 9.861f, 10.6853f, 9.86786f, 10.7552f);
                pathInstancePath.cubicTo(7.80064f, 10.4316f, 5.94943f, 9.64636f, 4.5f, 8.54462f);
                pathInstancePath.lineTo(4.5f, 19.8749f);
                pathInstancePath.cubicTo(4.5f, 20.9104f, 5.33947f, 21.7499f, 6.375f, 21.7499f);
                pathInstancePath.lineTo(17.625f, 21.7499f);
                pathInstancePath.cubicTo(18.6605f, 21.7499f, 19.5f, 20.9104f, 19.5f, 19.8749f);
                pathInstancePath.lineTo(19.5f, 8.54462f);
                pathInstancePath.cubicTo(18.0506f, 9.64636f, 16.1994f, 10.4316f, 14.1321f, 10.7552f);
                pathInstancePath.cubicTo(14.139f, 10.6853f, 14.1429f, 10.6145f, 14.1429f, 10.5429f);
                pathInstancePath.cubicTo(14.1429f, 10.3623f, 14.1184f, 10.188f, 14.0769f, 10.0203f);
                pathInstancePath.cubicTo(17.2082f, 9.32399f, 19.5f, 7.09548f, 19.5f, 4.45182f);
                pathInstancePath.lineTo(19.5f, 4.45182f);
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
