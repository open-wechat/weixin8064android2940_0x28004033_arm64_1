package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class favorites_regular extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.137f, 2.20843f);
                pathInstancePath.cubicTo(11.6136f, 1.93042f, 12.3867f, 1.93063f, 12.863f, 2.20843f);
                pathInstancePath.lineTo(20.137f, 6.45165f);
                pathInstancePath.cubicTo(20.6136f, 6.72966f, 21.0f, 7.40621f, 21.0f, 7.95232f);
                pathInstancePath.lineTo(21.0f, 16.4578f);
                pathInstancePath.cubicTo(21.0f, 17.0085f, 20.6133f, 17.6806f, 20.137f, 17.9584f);
                pathInstancePath.lineTo(12.863f, 22.2016f);
                pathInstancePath.cubicTo(12.3864f, 22.4797f, 11.6133f, 22.4795f, 11.137f, 22.2016f);
                pathInstancePath.lineTo(3.86296f, 17.9584f);
                pathInstancePath.cubicTo(3.38636f, 17.6804f, 3.0f, 17.0039f, 3.0f, 16.4578f);
                pathInstancePath.lineTo(3.0f, 7.95232f);
                pathInstancePath.cubicTo(3.0f, 7.40154f, 3.38672f, 6.72946f, 3.86296f, 6.45165f);
                pathInstancePath.lineTo(11.137f, 2.20843f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.2f, 16.4578f);
                pathInstancePath.lineTo(4.2f, 8.39432f);
                pathInstancePath.lineTo(11.4004f, 12.5515f);
                pathInstancePath.lineTo(11.4004f, 20.966f);
                pathInstancePath.lineTo(4.4676f, 16.9219f);
                pathInstancePath.cubicTo(4.36122f, 16.8598f, 4.2f, 16.5789f, 4.2f, 16.4578f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 11.512f);
                pathInstancePath.lineTo(19.2524f, 7.32486f);
                pathInstancePath.lineTo(12.2583f, 3.24497f);
                pathInstancePath.cubicTo(12.1556f, 3.18502f, 11.8445f, 3.185f, 11.7417f, 3.24497f);
                pathInstancePath.lineTo(4.74762f, 7.32484f);
                pathInstancePath.lineTo(12.0f, 11.512f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.6004f, 12.551f);
                pathInstancePath.lineTo(12.6004f, 20.9656f);
                pathInstancePath.lineTo(19.5324f, 16.9219f);
                pathInstancePath.cubicTo(19.6403f, 16.8589f, 19.8f, 16.5813f, 19.8f, 16.4578f);
                pathInstancePath.lineTo(19.8f, 8.39435f);
                pathInstancePath.lineTo(12.6004f, 12.551f);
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
