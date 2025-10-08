package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_emoji_del extends c {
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
            pathInstancePath.moveTo(61.5f, 12.0f);
            pathInstancePath.cubicTo(63.984375f, 12.0f, 66.0f, 14.015625f, 66.0f, 16.5f);
            pathInstancePath.lineTo(66.0f, 55.5f);
            pathInstancePath.cubicTo(66.0f, 57.984375f, 63.984375f, 60.0f, 61.5f, 60.0f);
            pathInstancePath.lineTo(25.410156f, 60.0f);
            pathInstancePath.cubicTo(24.007812f, 60.0f, 22.6875f, 59.347656f, 21.835938f, 58.234375f);
            pathInstancePath.lineTo(6.925781f, 38.734375f);
            pathInstancePath.cubicTo(5.691406f, 37.121094f, 5.691406f, 34.878906f, 6.925781f, 33.265625f);
            pathInstancePath.lineTo(21.835938f, 13.765625f);
            pathInstancePath.cubicTo(22.6875f, 12.652344f, 24.007812f, 12.0f, 25.410156f, 12.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(61.5f, 15.601562f);
            pathInstancePath.lineTo(25.410156f, 15.601562f);
            pathInstancePath.cubicTo(25.128906f, 15.601562f, 24.863281f, 15.730469f, 24.695312f, 15.953125f);
            pathInstancePath.lineTo(9.785156f, 35.453125f);
            pathInstancePath.cubicTo(9.539062f, 35.777344f, 9.539062f, 36.222656f, 9.785156f, 36.546875f);
            pathInstancePath.lineTo(24.695312f, 56.046875f);
            pathInstancePath.cubicTo(24.863281f, 56.26953f, 25.128906f, 56.398438f, 25.410156f, 56.398438f);
            pathInstancePath.lineTo(61.5f, 56.398438f);
            pathInstancePath.cubicTo(61.996094f, 56.398438f, 62.398438f, 55.996094f, 62.398438f, 55.5f);
            pathInstancePath.lineTo(62.398438f, 16.5f);
            pathInstancePath.cubicTo(62.398438f, 16.003906f, 61.996094f, 15.601562f, 61.5f, 15.601562f);
            pathInstancePath.close();
            pathInstancePath.moveTo(51.0f, 24.0f);
            pathInstancePath.lineTo(54.0f, 27.0f);
            pathInstancePath.lineTo(45.0f, 36.0f);
            pathInstancePath.lineTo(54.0f, 45.0f);
            pathInstancePath.lineTo(51.0f, 48.0f);
            pathInstancePath.lineTo(42.0f, 39.0f);
            pathInstancePath.lineTo(33.0f, 48.0f);
            pathInstancePath.lineTo(30.0f, 45.0f);
            pathInstancePath.lineTo(39.0f, 36.0f);
            pathInstancePath.lineTo(30.0f, 27.0f);
            pathInstancePath.lineTo(33.0f, 24.0f);
            pathInstancePath.lineTo(42.0f, 33.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(51.0f, 24.0f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
