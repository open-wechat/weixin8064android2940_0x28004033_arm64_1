package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class blue_clock extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 48;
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
                paintInstancePaint3.setColor(-15683841);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(24.0f, 44.0f);
                pathInstancePath.cubicTo(12.9543f, 44.0f, 4.0f, 35.0457f, 4.0f, 24.0f);
                pathInstancePath.cubicTo(4.0f, 12.9543f, 12.9543f, 4.0f, 24.0f, 4.0f);
                pathInstancePath.cubicTo(35.0457f, 4.0f, 44.0f, 12.9543f, 44.0f, 24.0f);
                pathInstancePath.cubicTo(44.0f, 35.0457f, 35.0457f, 44.0f, 24.0f, 44.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.0f, 41.6f);
                pathInstancePath.cubicTo(33.7202f, 41.6f, 41.6f, 33.7202f, 41.6f, 24.0f);
                pathInstancePath.cubicTo(41.6f, 14.2798f, 33.7202f, 6.4f, 24.0f, 6.4f);
                pathInstancePath.cubicTo(14.2798f, 6.4f, 6.4f, 14.2798f, 6.4f, 24.0f);
                pathInstancePath.cubicTo(6.4f, 33.7202f, 14.2798f, 41.6f, 24.0f, 41.6f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.8f, 12.0f);
                pathInstancePath.lineTo(25.2f, 12.0f);
                pathInstancePath.lineTo(25.2f, 23.0058f);
                pathInstancePath.lineTo(32.9825f, 30.7882f);
                pathInstancePath.lineTo(31.2854f, 32.4853f);
                pathInstancePath.lineTo(22.8001f, 24.0f);
                pathInstancePath.lineTo(22.8f, 24.0f);
                pathInstancePath.lineTo(22.8f, 12.0f);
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
