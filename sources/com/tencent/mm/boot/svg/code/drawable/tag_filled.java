package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class tag_filled extends c {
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
                pathInstancePath.moveTo(3.20696f, 12.7929f);
                pathInstancePath.cubicTo(2.81643f, 13.1834f, 2.81643f, 13.8166f, 3.20696f, 14.2071f);
                pathInstancePath.lineTo(9.79274f, 20.7929f);
                pathInstancePath.cubicTo(10.1833f, 21.1834f, 10.8164f, 21.1834f, 11.207f, 20.7929f);
                pathInstancePath.lineTo(20.707f, 11.2929f);
                pathInstancePath.cubicTo(20.8945f, 11.1054f, 20.9998f, 10.851f, 20.9998f, 10.5858f);
                pathInstancePath.lineTo(20.9998f, 4.0f);
                pathInstancePath.cubicTo(20.9998f, 3.44772f, 20.5521f, 3.0f, 19.9998f, 3.0f);
                pathInstancePath.lineTo(13.4141f, 3.0f);
                pathInstancePath.cubicTo(13.1488f, 3.0f, 12.8945f, 3.10536f, 12.707f, 3.29289f);
                pathInstancePath.lineTo(3.20696f, 12.7929f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.9998f, 10.0f);
                pathInstancePath.cubicTo(17.1044f, 10.0f, 17.9998f, 9.10457f, 17.9998f, 8.0f);
                pathInstancePath.cubicTo(17.9998f, 6.89543f, 17.1044f, 6.0f, 15.9998f, 6.0f);
                pathInstancePath.cubicTo(14.8953f, 6.0f, 13.9998f, 6.89543f, 13.9998f, 8.0f);
                pathInstancePath.cubicTo(13.9998f, 9.10457f, 14.8953f, 10.0f, 15.9998f, 10.0f);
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
