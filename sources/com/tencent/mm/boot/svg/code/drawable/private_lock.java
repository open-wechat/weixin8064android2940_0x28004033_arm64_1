package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class private_lock extends c {
    private final int width = 12;
    private final int height = 15;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 12;
        }
        if (i16 == 1) {
            return 15;
        }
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
            pathInstancePath.moveTo(3.33365f, 3.50016f);
            pathInstancePath.cubicTo(3.33365f, 2.0274f, 4.52755f, 0.833496f, 6.00031f, 0.833496f);
            pathInstancePath.cubicTo(7.47307f, 0.833496f, 8.66698f, 2.0274f, 8.66698f, 3.50016f);
            pathInstancePath.lineTo(8.66698f, 5.5001f);
            pathInstancePath.lineTo(10.6664f, 5.5001f);
            pathInstancePath.cubicTo(11.0349f, 5.5001f, 11.3337f, 5.79842f, 11.3337f, 6.16577f);
            pathInstancePath.lineTo(11.3337f, 13.5011f);
            pathInstancePath.cubicTo(11.3337f, 13.8687f, 11.0372f, 14.1668f, 10.6664f, 14.1668f);
            pathInstancePath.lineTo(1.33424f, 14.1668f);
            pathInstancePath.cubicTo(0.965728f, 14.1668f, 0.666992f, 13.8684f, 0.666992f, 13.5011f);
            pathInstancePath.lineTo(0.666992f, 6.16577f);
            pathInstancePath.cubicTo(0.666992f, 5.79813f, 0.963411f, 5.5001f, 1.33424f, 5.5001f);
            pathInstancePath.lineTo(3.33365f, 5.5001f);
            pathInstancePath.lineTo(3.33365f, 3.50016f);
            pathInstancePath.close();
            pathInstancePath.moveTo(7.86698f, 3.50016f);
            pathInstancePath.lineTo(7.86698f, 5.5001f);
            pathInstancePath.lineTo(4.13365f, 5.5001f);
            pathInstancePath.lineTo(4.13365f, 3.50016f);
            pathInstancePath.cubicTo(4.13365f, 2.46923f, 4.96938f, 1.63349f, 6.00031f, 1.63349f);
            pathInstancePath.cubicTo(7.03124f, 1.63349f, 7.86698f, 2.46923f, 7.86698f, 3.50016f);
            pathInstancePath.close();
            pathInstancePath.moveTo(1.46695f, 13.3667f);
            pathInstancePath.lineTo(1.46695f, 6.30006f);
            pathInstancePath.lineTo(10.5336f, 6.30006f);
            pathInstancePath.lineTo(10.5336f, 13.3667f);
            pathInstancePath.lineTo(1.46695f, 13.3667f);
            pathInstancePath.close();
            pathInstancePath.moveTo(5.00032f, 9.16677f);
            pathInstancePath.cubicTo(5.00032f, 9.57684f, 5.24714f, 9.92925f, 5.60032f, 10.0836f);
            pathInstancePath.lineTo(5.60032f, 11.5001f);
            pathInstancePath.lineTo(6.40032f, 11.5001f);
            pathInstancePath.lineTo(6.40032f, 10.0836f);
            pathInstancePath.cubicTo(6.7535f, 9.92926f, 7.00032f, 9.57684f, 7.00032f, 9.16677f);
            pathInstancePath.cubicTo(7.00032f, 8.61449f, 6.55261f, 8.16677f, 6.00032f, 8.16677f);
            pathInstancePath.cubicTo(5.44804f, 8.16677f, 5.00032f, 8.61449f, 5.00032f, 9.16677f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
