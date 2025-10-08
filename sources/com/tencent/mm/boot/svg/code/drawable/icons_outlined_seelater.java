package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_seelater extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        pathInstancePath.moveTo(14.5f, 19.3907f);
        pathInstancePath.cubicTo(13.7152f, 19.6561f, 12.8744f, 19.8f, 12.0f, 19.8f);
        pathInstancePath.cubicTo(7.69218f, 19.8f, 4.2f, 16.3078f, 4.2f, 12.0f);
        pathInstancePath.cubicTo(4.2f, 7.69218f, 7.69218f, 4.2f, 12.0f, 4.2f);
        pathInstancePath.cubicTo(16.3078f, 4.2f, 19.8f, 7.69218f, 19.8f, 12.0f);
        pathInstancePath.cubicTo(19.8f, 12.7266f, 19.7006f, 13.43f, 19.5148f, 14.0974f);
        pathInstancePath.lineTo(20.572f, 14.7504f);
        pathInstancePath.cubicTo(20.8499f, 13.8834f, 21.0f, 12.9592f, 21.0f, 12.0f);
        pathInstancePath.cubicTo(21.0f, 7.02944f, 16.9706f, 3.0f, 12.0f, 3.0f);
        pathInstancePath.cubicTo(7.02944f, 3.0f, 3.0f, 7.02944f, 3.0f, 12.0f);
        pathInstancePath.cubicTo(3.0f, 16.9706f, 7.02944f, 21.0f, 12.0f, 21.0f);
        pathInstancePath.cubicTo(13.02f, 21.0f, 14.0003f, 20.8303f, 14.9143f, 20.5177f);
        pathInstancePath.cubicTo(14.6686f, 20.3411f, 14.5f, 20.0538f, 14.5f, 19.707f);
        pathInstancePath.lineTo(14.5f, 19.3907f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.5999f, 6.9999f);
        pathInstancePath2.cubicTo(12.5999f, 6.66853f, 12.3313f, 6.3999f, 11.9999f, 6.3999f);
        pathInstancePath2.cubicTo(11.6685f, 6.3999f, 11.3999f, 6.66853f, 11.3999f, 6.9999f);
        pathInstancePath2.lineTo(11.3999f, 12.2484f);
        pathInstancePath2.lineTo(13.5756f, 14.4242f);
        pathInstancePath2.cubicTo(13.81f, 14.6585f, 14.1899f, 14.6585f, 14.4242f, 14.4242f);
        pathInstancePath2.cubicTo(14.6585f, 14.1899f, 14.6585f, 13.81f, 14.4242f, 13.5756f);
        pathInstancePath2.lineTo(12.5999f, 11.7514f);
        pathInstancePath2.lineTo(12.5999f, 6.9999f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.0472f, 15.0117f);
        pathInstancePath2.cubicTo(17.3821f, 14.5768f, 16.5f, 15.054f, 16.5f, 15.8486f);
        pathInstancePath2.lineTo(16.5f, 20.6514f);
        pathInstancePath2.cubicTo(16.5f, 21.446f, 17.3821f, 21.9232f, 18.0472f, 21.4883f);
        pathInstancePath2.lineTo(21.7199f, 19.087f);
        pathInstancePath2.cubicTo(22.3236f, 18.6923f, 22.3236f, 17.8077f, 21.7199f, 17.413f);
        pathInstancePath2.lineTo(18.0472f, 15.0117f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
