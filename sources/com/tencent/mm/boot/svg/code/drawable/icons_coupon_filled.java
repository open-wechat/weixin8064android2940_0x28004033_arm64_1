package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_coupon_filled extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                pathInstancePath.moveTo(13.9993f, 2.66663f);
                pathInstancePath.cubicTo(14.3675f, 2.66663f, 14.666f, 2.9651f, 14.666f, 3.33329f);
                pathInstancePath.lineTo(14.666f, 6.29837f);
                pathInstancePath.cubicTo(13.9297f, 6.29837f, 13.3327f, 6.93512f, 13.3327f, 7.72059f);
                pathInstancePath.cubicTo(13.3327f, 8.50607f, 13.9297f, 9.14282f, 14.666f, 9.14282f);
                pathInstancePath.lineTo(14.666f, 12.6666f);
                pathInstancePath.cubicTo(14.666f, 13.0348f, 14.3675f, 13.3333f, 13.9993f, 13.3333f);
                pathInstancePath.lineTo(1.99998f, 13.3333f);
                pathInstancePath.cubicTo(1.63179f, 13.3333f, 1.33331f, 13.0348f, 1.33331f, 12.6666f);
                pathInstancePath.lineTo(1.33331f, 9.33329f);
                pathInstancePath.cubicTo(2.06969f, 9.33329f, 2.66665f, 8.73634f, 2.66665f, 7.99996f);
                pathInstancePath.cubicTo(2.66665f, 7.26358f, 2.06969f, 6.66663f, 1.33331f, 6.66663f);
                pathInstancePath.lineTo(1.33331f, 3.33329f);
                pathInstancePath.cubicTo(1.33331f, 2.9651f, 1.63179f, 2.66663f, 1.99998f, 2.66663f);
                pathInstancePath.lineTo(13.9993f, 2.66663f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.71366f, 8.99994f);
                pathInstancePath.lineTo(5.0f, 8.99994f);
                pathInstancePath.lineTo(5.0f, 9.99994f);
                pathInstancePath.lineTo(8.71366f, 9.99994f);
                pathInstancePath.lineTo(8.71366f, 8.99994f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.0f, 5.99996f);
                pathInstancePath.lineTo(5.0f, 5.99996f);
                pathInstancePath.lineTo(5.0f, 6.99996f);
                pathInstancePath.lineTo(11.0f, 6.99996f);
                pathInstancePath.lineTo(11.0f, 5.99996f);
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
