package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_bgm_play extends c {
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
            pathInstancePath.moveTo(32.023438f, 10.832031f);
            pathInstancePath.lineTo(32.554688f, 14.394531f);
            pathInstancePath.lineTo(32.253906f, 14.4375f);
            pathInstancePath.cubicTo(21.113281f, 16.230469f, 12.601562f, 25.890625f, 12.601562f, 37.539062f);
            pathInstancePath.cubicTo(12.601562f, 50.460938f, 23.078125f, 60.9375f, 36.0f, 60.9375f);
            pathInstancePath.cubicTo(48.921875f, 60.9375f, 59.398438f, 50.460938f, 59.398438f, 37.539062f);
            pathInstancePath.cubicTo(59.398438f, 32.1875f, 57.601562f, 27.253906f, 54.58203f, 23.3125f);
            pathInstancePath.lineTo(57.433594f, 21.128906f);
            pathInstancePath.lineTo(57.765625f, 21.5625f);
            pathInstancePath.cubicTo(61.058594f, 26.035156f, 63.0f, 31.5625f, 63.0f, 37.539062f);
            pathInstancePath.cubicTo(63.0f, 52.44922f, 50.910156f, 64.53906f, 36.0f, 64.53906f);
            pathInstancePath.cubicTo(21.089844f, 64.53906f, 9.0f, 52.44922f, 9.0f, 37.539062f);
            pathInstancePath.cubicTo(9.0f, 23.980469f, 18.996094f, 12.753906f, 32.023438f, 10.832031f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.890625f, 6.222656f);
            pathInstancePath.lineTo(57.898438f, 6.261719f);
            pathInstancePath.lineTo(57.898438f, 10.519531f);
            pathInstancePath.cubicTo(57.898438f, 10.65625f, 57.808594f, 10.773438f, 57.67578f, 10.808594f);
            pathInstancePath.lineTo(43.496094f, 14.570312f);
            pathInstancePath.lineTo(41.98828f, 37.875f);
            pathInstancePath.cubicTo(41.79297f, 41.015625f, 39.1875f, 43.5f, 36.0f, 43.5f);
            pathInstancePath.cubicTo(32.6875f, 43.5f, 30.0f, 40.8125f, 30.0f, 37.5f);
            pathInstancePath.cubicTo(30.0f, 34.1875f, 32.6875f, 31.5f, 36.0f, 31.5f);
            pathInstancePath.cubicTo(36.98828f, 31.5f, 37.921875f, 31.738281f, 38.746094f, 32.164062f);
            pathInstancePath.lineTo(39.898438f, 12.996094f);
            pathInstancePath.cubicTo(39.898438f, 11.636719f, 40.816406f, 10.445312f, 42.128906f, 10.097656f);
            pathInstancePath.lineTo(57.523438f, 6.011719f);
            pathInstancePath.cubicTo(57.683594f, 5.96875f, 57.847656f, 6.0625f, 57.890625f, 6.222656f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.890625f, 6.222656f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
