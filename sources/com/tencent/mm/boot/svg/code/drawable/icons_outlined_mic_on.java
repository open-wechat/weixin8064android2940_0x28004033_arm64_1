package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mic_on extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(34.640625f, 24.0f);
        pathInstancePath.lineTo(34.640625f, 48.0f);
        pathInstancePath.cubicTo(34.640625f, 55.289062f, 40.597656f, 61.19922f, 47.94922f, 61.19922f);
        pathInstancePath.cubicTo(55.30078f, 61.19922f, 61.26172f, 55.289062f, 61.26172f, 48.0f);
        pathInstancePath.lineTo(61.26172f, 24.0f);
        pathInstancePath.cubicTo(61.26172f, 16.710938f, 55.30078f, 10.800781f, 47.94922f, 10.800781f);
        pathInstancePath.cubicTo(40.597656f, 10.800781f, 34.640625f, 16.710938f, 34.640625f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.539062f, 42.0f);
        pathInstancePath.lineTo(22.539062f, 48.0f);
        pathInstancePath.cubicTo(22.539062f, 61.91797f, 33.91797f, 73.19922f, 47.94922f, 73.19922f);
        pathInstancePath.cubicTo(61.984375f, 73.19922f, 73.359375f, 61.91797f, 73.359375f, 48.0f);
        pathInstancePath.lineTo(73.359375f, 42.0f);
        pathInstancePath.lineTo(78.19922f, 42.0f);
        pathInstancePath.lineTo(78.19922f, 48.0f);
        pathInstancePath.cubicTo(78.19922f, 63.76172f, 65.94531f, 76.68359f, 50.371094f, 77.90625f);
        pathInstancePath.lineTo(50.371094f, 90.0f);
        pathInstancePath.lineTo(45.53125f, 90.0f);
        pathInstancePath.lineTo(45.53125f, 77.90625f);
        pathInstancePath.cubicTo(29.953125f, 76.68359f, 17.699219f, 63.76172f, 17.699219f, 48.0f);
        pathInstancePath.lineTo(17.699219f, 42.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.94922f, 6.0f);
        pathInstancePath.cubicTo(57.972656f, 6.0f, 66.10156f, 14.058594f, 66.10156f, 24.0f);
        pathInstancePath.lineTo(66.10156f, 48.0f);
        pathInstancePath.cubicTo(66.10156f, 57.941406f, 57.972656f, 66.0f, 47.94922f, 66.0f);
        pathInstancePath.cubicTo(37.92578f, 66.0f, 29.800781f, 57.941406f, 29.800781f, 48.0f);
        pathInstancePath.lineTo(29.800781f, 24.0f);
        pathInstancePath.cubicTo(29.800781f, 14.058594f, 37.92578f, 6.0f, 47.94922f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.94922f, 6.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
