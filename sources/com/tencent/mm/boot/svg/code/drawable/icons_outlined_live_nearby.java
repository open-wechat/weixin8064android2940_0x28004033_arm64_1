package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_live_nearby extends c {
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
            pathInstancePath.moveTo(31.71875f, 37.5f);
            pathInstancePath.lineTo(40.28125f, 37.5f);
            pathInstancePath.cubicTo(42.88672f, 37.5f, 45.0f, 39.722656f, 45.0f, 42.472656f);
            pathInstancePath.cubicTo(45.0f, 42.617188f, 44.992188f, 42.765625f, 44.976562f, 42.914062f);
            pathInstancePath.lineTo(41.88672f, 63.445312f);
            pathInstancePath.cubicTo(41.66797f, 64.91406f, 40.40625f, 66.0f, 38.921875f, 66.0f);
            pathInstancePath.lineTo(33.07422f, 66.0f);
            pathInstancePath.cubicTo(31.589844f, 66.0f, 30.328125f, 64.91406f, 30.109375f, 63.445312f);
            pathInstancePath.lineTo(27.019531f, 42.914062f);
            pathInstancePath.cubicTo(26.789062f, 40.179688f, 28.703125f, 37.765625f, 31.296875f, 37.51953f);
            pathInstancePath.cubicTo(31.4375f, 37.507812f, 31.578125f, 37.5f, 31.71875f, 37.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(41.398438f, 42.527344f);
            pathInstancePath.cubicTo(41.398438f, 42.523438f, 41.398438f, 42.503906f, 41.398438f, 42.472656f);
            pathInstancePath.cubicTo(41.398438f, 41.671875f, 40.85547f, 41.101562f, 40.28125f, 41.101562f);
            pathInstancePath.lineTo(31.71875f, 41.101562f);
            pathInstancePath.cubicTo(31.691406f, 41.101562f, 31.664062f, 41.101562f, 31.636719f, 41.10547f);
            pathInstancePath.cubicTo(31.046875f, 41.160156f, 30.539062f, 41.804688f, 30.578125f, 42.378906f);
            pathInstancePath.lineTo(33.589844f, 62.398438f);
            pathInstancePath.lineTo(38.40625f, 62.398438f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 34.80078f);
            pathInstancePath.cubicTo(31.28125f, 34.80078f, 27.449219f, 30.96875f, 27.449219f, 26.25f);
            pathInstancePath.cubicTo(27.449219f, 21.53125f, 31.28125f, 17.699219f, 36.0f, 17.699219f);
            pathInstancePath.cubicTo(40.71875f, 17.699219f, 44.55078f, 21.53125f, 44.55078f, 26.25f);
            pathInstancePath.cubicTo(44.55078f, 30.96875f, 40.71875f, 34.80078f, 36.0f, 34.80078f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 31.199219f);
            pathInstancePath.cubicTo(38.73047f, 31.199219f, 40.94922f, 28.980469f, 40.94922f, 26.25f);
            pathInstancePath.cubicTo(40.94922f, 23.519531f, 38.73047f, 21.300781f, 36.0f, 21.300781f);
            pathInstancePath.cubicTo(33.26953f, 21.300781f, 31.050781f, 23.519531f, 31.050781f, 26.25f);
            pathInstancePath.cubicTo(31.050781f, 28.980469f, 33.26953f, 31.199219f, 36.0f, 31.199219f);
            pathInstancePath.close();
            pathInstancePath.moveTo(22.769531f, 7.410156f);
            pathInstancePath.lineTo(24.425781f, 10.609375f);
            pathInstancePath.cubicTo(16.125f, 14.910156f, 10.800781f, 23.480469f, 10.800781f, 33.0f);
            pathInstancePath.cubicTo(10.800781f, 41.51172f, 15.050781f, 49.30078f, 21.996094f, 53.953125f);
            pathInstancePath.lineTo(19.992188f, 56.945312f);
            pathInstancePath.cubicTo(12.0625f, 51.632812f, 7.199219f, 42.726562f, 7.199219f, 33.0f);
            pathInstancePath.cubicTo(7.199219f, 22.121094f, 13.285156f, 12.324219f, 22.769531f, 7.410156f);
            pathInstancePath.close();
            pathInstancePath.moveTo(52.023438f, 56.933594f);
            pathInstancePath.lineTo(50.01953f, 53.945312f);
            pathInstancePath.cubicTo(56.953125f, 49.29297f, 61.19922f, 41.507812f, 61.19922f, 33.0f);
            pathInstancePath.cubicTo(61.19922f, 23.480469f, 55.875f, 14.90625f, 47.570312f, 10.605469f);
            pathInstancePath.lineTo(49.226562f, 7.410156f);
            pathInstancePath.cubicTo(58.714844f, 12.324219f, 64.80078f, 22.121094f, 64.80078f, 33.0f);
            pathInstancePath.cubicTo(64.80078f, 42.722656f, 59.945312f, 51.621094f, 52.023438f, 56.933594f);
            pathInstancePath.close();
            pathInstancePath.moveTo(52.023438f, 56.933594f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
