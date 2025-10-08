package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mini_window_regular extends c {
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
        pathInstancePath.moveTo(17.1935f, 4.45417f);
        pathInstancePath.cubicTo(17.1199f, 3.63876f, 16.4346f, 2.9998f, 15.6f, 2.9998f);
        pathInstancePath.lineTo(4.6f, 2.9998f);
        pathInstancePath.lineTo(4.45437f, 3.00634f);
        pathInstancePath.cubicTo(3.63896f, 3.07991f, 3.0f, 3.76524f, 3.0f, 4.5998f);
        pathInstancePath.lineTo(3.0f, 15.5998f);
        pathInstancePath.lineTo(3.00654f, 15.7454f);
        pathInstancePath.cubicTo(3.08011f, 16.5608f, 3.76544f, 17.1998f, 4.6f, 17.1998f);
        pathInstancePath.lineTo(9.0f, 17.1998f);
        pathInstancePath.lineTo(9.0f, 15.9998f);
        pathInstancePath.lineTo(4.6f, 15.9998f);
        pathInstancePath.lineTo(4.51939f, 15.9917f);
        pathInstancePath.cubicTo(4.33711f, 15.9544f, 4.2f, 15.7931f, 4.2f, 15.5998f);
        pathInstancePath.lineTo(4.2f, 4.5998f);
        pathInstancePath.lineTo(4.20813f, 4.51919f);
        pathInstancePath.cubicTo(4.24543f, 4.33691f, 4.4067f, 4.1998f, 4.6f, 4.1998f);
        pathInstancePath.lineTo(15.6f, 4.1998f);
        pathInstancePath.lineTo(15.6806f, 4.20793f);
        pathInstancePath.cubicTo(15.8629f, 4.24523f, 16.0f, 4.4065f, 16.0f, 4.5998f);
        pathInstancePath.lineTo(16.0f, 8.9998f);
        pathInstancePath.lineTo(17.2f, 8.9998f);
        pathInstancePath.lineTo(17.2f, 4.5998f);
        pathInstancePath.lineTo(17.1935f, 4.45417f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0802f, 11.8001f);
        pathInstancePath.cubicTo(20.09f, 11.8001f, 20.9177f, 12.5797f, 20.9942f, 13.5699f);
        pathInstancePath.lineTo(21.0f, 13.7199f);
        pathInstancePath.lineTo(21.0f, 18.9001f);
        pathInstancePath.cubicTo(21.0f, 20.0095f, 20.1398f, 20.9179f, 19.05f, 20.9948f);
        pathInstancePath.lineTo(18.9f, 21.0001f);
        pathInstancePath.lineTo(13.9f, 21.0001f);
        pathInstancePath.cubicTo(12.7906f, 21.0001f, 11.8822f, 20.1399f, 11.8053f, 19.0501f);
        pathInstancePath.lineTo(11.8f, 18.9001f);
        pathInstancePath.lineTo(11.8f, 13.9001f);
        pathInstancePath.cubicTo(11.8f, 12.7907f, 12.6602f, 11.8823f, 13.75f, 11.8054f);
        pathInstancePath.lineTo(13.9f, 11.8001f);
        pathInstancePath.lineTo(19.0802f, 11.8001f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0805f, 13.0003f);
        pathInstancePath.lineTo(13.9004f, 13.0003f);
        pathInstancePath.cubicTo(13.4416f, 13.0003f, 13.0629f, 13.3436f, 13.0074f, 13.7874f);
        pathInstancePath.lineTo(13.0004f, 13.9003f);
        pathInstancePath.lineTo(13.0004f, 18.9003f);
        pathInstancePath.cubicTo(13.0004f, 19.3591f, 13.3437f, 19.7377f, 13.7875f, 19.7933f);
        pathInstancePath.lineTo(13.9004f, 19.8003f);
        pathInstancePath.lineTo(18.9004f, 19.8003f);
        pathInstancePath.cubicTo(19.3592f, 19.8003f, 19.7378f, 19.457f, 19.7934f, 19.0132f);
        pathInstancePath.lineTo(19.8004f, 18.9003f);
        pathInstancePath.lineTo(19.8004f, 13.7201f);
        pathInstancePath.cubicTo(19.8004f, 13.3557f, 19.5296f, 13.0545f, 19.1782f, 13.0069f);
        pathInstancePath.lineTo(19.0805f, 13.0003f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
