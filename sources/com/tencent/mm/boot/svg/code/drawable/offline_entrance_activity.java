package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class offline_entrance_activity extends c {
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
            pathInstancePath.moveTo(54.0f, 9.0f);
            pathInstancePath.cubicTo(55.65625f, 9.0f, 57.0f, 10.34375f, 57.0f, 12.0f);
            pathInstancePath.lineTo(57.0f, 60.0f);
            pathInstancePath.cubicTo(57.0f, 61.65625f, 55.65625f, 63.0f, 54.0f, 63.0f);
            pathInstancePath.lineTo(18.0f, 63.0f);
            pathInstancePath.cubicTo(16.34375f, 63.0f, 15.0f, 61.65625f, 15.0f, 60.0f);
            pathInstancePath.lineTo(15.0f, 12.0f);
            pathInstancePath.cubicTo(15.0f, 10.34375f, 16.34375f, 9.0f, 18.0f, 9.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(53.398438f, 12.601562f);
            pathInstancePath.lineTo(18.601562f, 12.601562f);
            pathInstancePath.lineTo(18.601562f, 59.398438f);
            pathInstancePath.lineTo(53.398438f, 59.398438f);
            pathInstancePath.lineTo(53.398438f, 43.226562f);
            pathInstancePath.lineTo(33.98828f, 53.73828f);
            pathInstancePath.lineTo(33.808594f, 53.835938f);
            pathInstancePath.cubicTo(33.585938f, 53.9375f, 33.335938f, 54.0f, 33.07422f, 54.0f);
            pathInstancePath.cubicTo(32.460938f, 54.0f, 31.925781f, 53.683594f, 31.648438f, 53.214844f);
            pathInstancePath.lineTo(31.539062f, 52.996094f);
            pathInstancePath.lineTo(27.078125f, 43.808594f);
            pathInstancePath.cubicTo(27.03125f, 43.70703f, 27.0f, 43.59375f, 27.0f, 43.484375f);
            pathInstancePath.cubicTo(27.0f, 43.058594f, 27.367188f, 42.71875f, 27.816406f, 42.71875f);
            pathInstancePath.cubicTo(28.0f, 42.71875f, 28.167969f, 42.773438f, 28.304688f, 42.871094f);
            pathInstancePath.lineTo(33.570312f, 46.38672f);
            pathInstancePath.cubicTo(33.953125f, 46.625f, 34.414062f, 46.76172f, 34.910156f, 46.76172f);
            pathInstancePath.cubicTo(35.203125f, 46.76172f, 35.484375f, 46.710938f, 35.746094f, 46.621094f);
            pathInstancePath.cubicTo(35.746094f, 46.621094f, 42.464844f, 43.82422f, 49.097656f, 41.058594f);
            pathInstancePath.lineTo(50.464844f, 40.492188f);
            pathInstancePath.cubicTo(51.464844f, 40.07422f, 52.44922f, 39.664062f, 53.398438f, 39.26953f);
            pathInstancePath.close();
            pathInstancePath.moveTo(40.5f, 27.0f);
            pathInstancePath.lineTo(40.5f, 30.601562f);
            pathInstancePath.lineTo(22.5f, 30.601562f);
            pathInstancePath.lineTo(22.5f, 27.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(40.5f, 18.0f);
            pathInstancePath.lineTo(40.5f, 21.601562f);
            pathInstancePath.lineTo(22.5f, 21.601562f);
            pathInstancePath.lineTo(22.5f, 18.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(40.5f, 18.0f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
