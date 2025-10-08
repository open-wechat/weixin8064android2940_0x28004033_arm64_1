package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_play2 extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(36.0f, 0.0f);
            pathInstancePath.cubicTo(55.882812f, 0.0f, 72.0f, 16.117188f, 72.0f, 36.0f);
            pathInstancePath.cubicTo(72.0f, 55.882812f, 55.882812f, 72.0f, 36.0f, 72.0f);
            pathInstancePath.cubicTo(16.117188f, 72.0f, 0.0f, 55.882812f, 0.0f, 36.0f);
            pathInstancePath.cubicTo(0.0f, 16.117188f, 16.117188f, 0.0f, 36.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 2.160156f);
            pathInstancePath.cubicTo(17.3125f, 2.160156f, 2.160156f, 17.3125f, 2.160156f, 36.0f);
            pathInstancePath.cubicTo(2.160156f, 54.6875f, 17.3125f, 69.83984f, 36.0f, 69.83984f);
            pathInstancePath.cubicTo(54.6875f, 69.83984f, 69.83984f, 54.6875f, 69.83984f, 36.0f);
            pathInstancePath.cubicTo(69.83984f, 17.3125f, 54.6875f, 2.160156f, 36.0f, 2.160156f);
            pathInstancePath.close();
            pathInstancePath.moveTo(28.800781f, 22.902344f);
            pathInstancePath.cubicTo(29.113281f, 22.902344f, 29.421875f, 22.984375f, 29.691406f, 23.140625f);
            pathInstancePath.lineTo(49.464844f, 34.4375f);
            pathInstancePath.cubicTo(50.328125f, 34.929688f, 50.628906f, 36.03125f, 50.13672f, 36.89453f);
            pathInstancePath.cubicTo(49.976562f, 37.171875f, 49.742188f, 37.402344f, 49.464844f, 37.5625f);
            pathInstancePath.lineTo(29.691406f, 48.859375f);
            pathInstancePath.cubicTo(28.828125f, 49.35547f, 27.730469f, 49.054688f, 27.238281f, 48.191406f);
            pathInstancePath.cubicTo(27.082031f, 47.91797f, 27.0f, 47.61328f, 27.0f, 47.296875f);
            pathInstancePath.lineTo(27.0f, 24.703125f);
            pathInstancePath.cubicTo(27.0f, 23.707031f, 27.804688f, 22.902344f, 28.800781f, 22.902344f);
            pathInstancePath.close();
            pathInstancePath.moveTo(28.800781f, 22.902344f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
