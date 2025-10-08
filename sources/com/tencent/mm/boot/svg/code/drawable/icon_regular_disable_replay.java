package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_regular_disable_replay extends c {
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
        pathInstancePath.moveTo(19.0253f, 13.5f);
        pathInstancePath.cubicTo(20.406f, 13.5f, 21.5253f, 14.6193f, 21.5253f, 16.0f);
        pathInstancePath.lineTo(21.5253f, 16.2995f);
        pathInstancePath.cubicTo(22.0776f, 16.2995f, 22.5253f, 16.7472f, 22.5253f, 17.2995f);
        pathInstancePath.lineTo(22.5253f, 20.9259f);
        pathInstancePath.cubicTo(22.5253f, 21.4782f, 22.0776f, 21.9259f, 21.5253f, 21.9259f);
        pathInstancePath.lineTo(16.5253f, 21.9259f);
        pathInstancePath.cubicTo(15.973f, 21.9259f, 15.5253f, 21.4782f, 15.5253f, 20.9259f);
        pathInstancePath.lineTo(15.5253f, 17.2995f);
        pathInstancePath.cubicTo(15.5253f, 16.7472f, 15.973f, 16.2995f, 16.5253f, 16.2995f);
        pathInstancePath.lineTo(16.5253f, 16.0f);
        pathInstancePath.cubicTo(16.5253f, 14.6193f, 17.6446f, 13.5f, 19.0253f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3253f, 17.4988f);
        pathInstancePath.lineTo(16.7253f, 17.4988f);
        pathInstancePath.lineTo(16.7253f, 20.7258f);
        pathInstancePath.lineTo(21.3253f, 20.7258f);
        pathInstancePath.lineTo(21.3253f, 17.4988f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0253f, 14.7f);
        pathInstancePath.cubicTo(18.3522f, 14.7f, 17.7986f, 15.2115f, 17.732f, 15.8671f);
        pathInstancePath.lineTo(17.7253f, 16.0f);
        pathInstancePath.lineTo(17.7243f, 16.299f);
        pathInstancePath.lineTo(20.3253f, 16.299f);
        pathInstancePath.lineTo(20.3253f, 16.0f);
        pathInstancePath.cubicTo(20.3253f, 15.3269f, 19.8137f, 14.7733f, 19.1582f, 14.7067f);
        pathInstancePath.lineTo(19.0253f, 14.7f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.3f, 12.0f);
        pathInstancePath.lineTo(21.5f, 12.0f);
        pathInstancePath.lineTo(21.5f, 6.625f);
        pathInstancePath.cubicTo(21.5f, 5.24429f, 20.3807f, 4.125f, 19.0f, 4.125f);
        pathInstancePath.lineTo(5.0f, 4.125f);
        pathInstancePath.cubicTo(3.61929f, 4.125f, 2.5f, 5.24429f, 2.5f, 6.625f);
        pathInstancePath.lineTo(2.5f, 17.375f);
        pathInstancePath.cubicTo(2.5f, 18.7557f, 3.61929f, 19.875f, 5.0f, 19.875f);
        pathInstancePath.lineTo(13.8751f, 19.875f);
        pathInstancePath.lineTo(13.8751f, 18.675f);
        pathInstancePath.lineTo(5.0f, 18.675f);
        pathInstancePath.lineTo(4.86709f, 18.6683f);
        pathInstancePath.cubicTo(4.21155f, 18.6017f, 3.7f, 18.0481f, 3.7f, 17.375f);
        pathInstancePath.lineTo(3.7f, 6.625f);
        pathInstancePath.lineTo(3.70672f, 6.49208f);
        pathInstancePath.cubicTo(3.77329f, 5.83655f, 4.32691f, 5.325f, 5.0f, 5.325f);
        pathInstancePath.lineTo(19.0f, 5.325f);
        pathInstancePath.lineTo(19.1329f, 5.33171f);
        pathInstancePath.cubicTo(19.7885f, 5.39828f, 20.3f, 5.9519f, 20.3f, 6.625f);
        pathInstancePath.lineTo(20.3f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.35012f, 11.25f);
        pathInstancePath.cubicTo(7.01875f, 11.25f, 6.75012f, 11.5186f, 6.75012f, 11.85f);
        pathInstancePath.cubicTo(6.75012f, 12.1814f, 7.01875f, 12.45f, 7.35012f, 12.45f);
        pathInstancePath.lineTo(13.6501f, 12.45f);
        pathInstancePath.cubicTo(13.9815f, 12.45f, 14.2501f, 12.1814f, 14.2501f, 11.85f);
        pathInstancePath.cubicTo(14.2501f, 11.5186f, 13.9815f, 11.25f, 13.6501f, 11.25f);
        pathInstancePath.lineTo(7.35012f, 11.25f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0001f, 8.85f);
        pathInstancePath.cubicTo(15.0001f, 8.51863f, 15.2688f, 8.25f, 15.6001f, 8.25f);
        pathInstancePath.lineTo(16.6501f, 8.25f);
        pathInstancePath.cubicTo(16.9815f, 8.25f, 17.2501f, 8.51863f, 17.2501f, 8.85f);
        pathInstancePath.cubicTo(17.2501f, 9.18137f, 16.9815f, 9.45f, 16.6501f, 9.45f);
        pathInstancePath.lineTo(15.6001f, 9.45f);
        pathInstancePath.cubicTo(15.2688f, 9.45f, 15.0001f, 9.18137f, 15.0001f, 8.85f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.60013f, 8.25f);
        pathInstancePath.cubicTo(6.26875f, 8.25f, 6.00012f, 8.51863f, 6.00012f, 8.85f);
        pathInstancePath.cubicTo(6.00012f, 9.18137f, 6.26875f, 9.45f, 6.60012f, 9.45f);
        pathInstancePath.lineTo(12.9001f, 9.45f);
        pathInstancePath.cubicTo(13.2315f, 9.45f, 13.5001f, 9.18137f, 13.5001f, 8.85f);
        pathInstancePath.cubicTo(13.5001f, 8.51863f, 13.2315f, 8.25f, 12.9001f, 8.25f);
        pathInstancePath.lineTo(6.60013f, 8.25f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
