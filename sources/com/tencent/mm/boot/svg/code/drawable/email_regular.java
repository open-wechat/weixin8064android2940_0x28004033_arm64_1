package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class email_regular extends c {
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
                pathInstancePath.moveTo(3.0f, 4.0f);
                pathInstancePath.lineTo(21.0f, 4.0f);
                pathInstancePath.cubicTo(21.5523f, 4.0f, 22.0f, 4.44772f, 22.0f, 5.0f);
                pathInstancePath.lineTo(22.0f, 19.0f);
                pathInstancePath.cubicTo(22.0f, 19.5523f, 21.5523f, 20.0f, 21.0f, 20.0f);
                pathInstancePath.lineTo(3.0f, 20.0f);
                pathInstancePath.cubicTo(2.44772f, 20.0f, 2.0f, 19.5523f, 2.0f, 19.0f);
                pathInstancePath.lineTo(2.0f, 5.0f);
                pathInstancePath.cubicTo(2.0f, 4.44772f, 2.44772f, 4.0f, 3.0f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.2f, 5.95012f);
                pathInstancePath.lineTo(3.2f, 18.8f);
                pathInstancePath.lineTo(20.8f, 18.8f);
                pathInstancePath.lineTo(20.8f, 5.94988f);
                pathInstancePath.lineTo(12.9598f, 11.83f);
                pathInstancePath.cubicTo(12.391f, 12.2567f, 11.6087f, 12.2567f, 11.0398f, 11.83f);
                pathInstancePath.lineTo(3.2f, 5.95012f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.19984f, 5.2f);
                pathInstancePath.lineTo(11.7598f, 10.87f);
                pathInstancePath.cubicTo(11.9021f, 10.9767f, 12.0976f, 10.9767f, 12.2398f, 10.87f);
                pathInstancePath.lineTo(19.7998f, 5.2f);
                pathInstancePath.lineTo(4.19984f, 5.2f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.7998f, 5.2f);
                pathInstancePath.lineTo(20.8f, 5.20021f);
                pathInstancePath.lineTo(20.8f, 5.2f);
                pathInstancePath.lineTo(20.7998f, 5.2f);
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
