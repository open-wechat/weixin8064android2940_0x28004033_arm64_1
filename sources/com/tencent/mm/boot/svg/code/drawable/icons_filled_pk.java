package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pk extends c {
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
            pathInstancePath.moveTo(25.148438f, 21.0f);
            pathInstancePath.cubicTo(26.285156f, 21.011719f, 27.417969f, 21.082031f, 28.546875f, 21.203125f);
            pathInstancePath.cubicTo(29.839844f, 21.34375f, 31.09375f, 21.738281f, 32.222656f, 22.355469f);
            pathInstancePath.cubicTo(33.484375f, 23.078125f, 34.414062f, 24.226562f, 34.828125f, 25.574219f);
            pathInstancePath.cubicTo(35.335938f, 27.121094f, 35.46875f, 28.761719f, 35.20703f, 30.363281f);
            pathInstancePath.cubicTo(35.01172f, 31.964844f, 34.527344f, 33.51953f, 33.777344f, 34.964844f);
            pathInstancePath.cubicTo(33.039062f, 36.42578f, 31.925781f, 37.679688f, 30.542969f, 38.617188f);
            pathInstancePath.cubicTo(29.417969f, 39.34375f, 28.160156f, 39.86328f, 26.832031f, 40.148438f);
            pathInstancePath.cubicTo(25.257812f, 40.410156f, 23.660156f, 40.527344f, 22.058594f, 40.5f);
            pathInstancePath.lineTo(13.90625f, 40.5f);
            pathInstancePath.lineTo(11.835938f, 51.0f);
            pathInstancePath.lineTo(4.5f, 50.953125f);
            pathInstancePath.lineTo(10.621094f, 21.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.296875f, 21.117188f);
            pathInstancePath.lineTo(66.92969f, 21.132812f);
            pathInstancePath.lineTo(52.316406f, 34.359375f);
            pathInstancePath.lineTo(62.765625f, 50.90625f);
            pathInstancePath.lineTo(54.554688f, 50.953125f);
            pathInstancePath.lineTo(47.039062f, 39.117188f);
            pathInstancePath.lineTo(42.59375f, 43.25f);
            pathInstancePath.lineTo(41.101562f, 51.0f);
            pathInstancePath.lineTo(33.765625f, 50.953125f);
            pathInstancePath.lineTo(39.785156f, 21.132812f);
            pathInstancePath.lineTo(46.921875f, 21.132812f);
            pathInstancePath.lineTo(44.67578f, 32.527344f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.984375f, 27.710938f);
            pathInstancePath.lineTo(16.433594f, 27.710938f);
            pathInstancePath.lineTo(15.230469f, 33.79297f);
            pathInstancePath.lineTo(23.078125f, 33.79297f);
            pathInstancePath.cubicTo(23.390625f, 33.80078f, 23.703125f, 33.785156f, 24.015625f, 33.75f);
            pathInstancePath.lineTo(24.480469f, 33.683594f);
            pathInstancePath.cubicTo(24.867188f, 33.59375f, 25.238281f, 33.433594f, 25.566406f, 33.203125f);
            pathInstancePath.cubicTo(25.972656f, 32.914062f, 26.296875f, 32.523438f, 26.511719f, 32.066406f);
            pathInstancePath.cubicTo(26.734375f, 31.617188f, 26.875f, 31.128906f, 26.933594f, 30.632812f);
            pathInstancePath.cubicTo(27.007812f, 30.132812f, 26.972656f, 29.621094f, 26.820312f, 29.136719f);
            pathInstancePath.cubicTo(26.699219f, 28.71875f, 26.429688f, 28.359375f, 26.058594f, 28.132812f);
            pathInstancePath.cubicTo(25.726562f, 27.941406f, 25.359375f, 27.820312f, 24.980469f, 27.773438f);
            pathInstancePath.lineTo(24.484375f, 27.730469f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.984375f, 27.710938f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
