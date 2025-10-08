package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_open_material_badge_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(61.0f, 21.0f);
                pathInstancePath.cubicTo(57.693f, 21.0f, 54.614f, 21.879f, 52.0f, 23.374f);
                pathInstancePath.cubicTo(47.205f, 26.118f, 44.0f, 30.968f, 44.0f, 36.5f);
                pathInstancePath.lineTo(44.0f, 59.5f);
                pathInstancePath.cubicTo(44.0f, 63.642f, 39.97f, 67.0f, 35.0f, 67.0f);
                pathInstancePath.cubicTo(30.029f, 67.0f, 26.0f, 63.642f, 26.0f, 59.5f);
                pathInstancePath.cubicTo(26.0f, 56.552f, 28.046f, 54.009f, 31.015f, 52.783f);
                pathInstancePath.cubicTo(31.229f, 52.695f, 31.446f, 52.611f, 31.669f, 52.537f);
                pathInstancePath.cubicTo(33.538f, 51.787f, 35.141f, 50.379f, 35.736f, 48.744f);
                pathInstancePath.cubicTo(36.615f, 46.33f, 34.979f, 44.374f, 32.083f, 44.374f);
                pathInstancePath.cubicTo(31.361f, 44.374f, 30.629f, 44.496f, 29.923f, 44.716f);
                pathInstancePath.cubicTo(29.92f, 44.717f, 29.917f, 44.718f, 29.913f, 44.719f);
                pathInstancePath.cubicTo(25.726f, 45.921f, 22.231f, 48.557f, 20.133f, 52.0f);
                pathInstancePath.cubicTo(18.778f, 54.225f, 18.0f, 56.78f, 18.0f, 59.5f);
                pathInstancePath.cubicTo(18.0f, 68.047f, 25.626f, 75.0f, 35.0f, 75.0f);
                pathInstancePath.cubicTo(38.307f, 75.0f, 41.386f, 74.121f, 44.0f, 72.626f);
                pathInstancePath.cubicTo(48.795f, 69.882f, 52.0f, 65.032f, 52.0f, 59.5f);
                pathInstancePath.lineTo(52.0f, 36.5f);
                pathInstancePath.cubicTo(52.0f, 32.358f, 56.029f, 29.0f, 61.0f, 29.0f);
                pathInstancePath.cubicTo(65.97f, 29.0f, 70.0f, 32.358f, 70.0f, 36.5f);
                pathInstancePath.cubicTo(70.0f, 39.574f, 67.781f, 42.216f, 64.604f, 43.374f);
                pathInstancePath.cubicTo(62.555f, 44.061f, 60.876f, 45.544f, 60.236f, 47.301f);
                pathInstancePath.cubicTo(59.362f, 49.703f, 60.99f, 51.651f, 63.873f, 51.651f);
                pathInstancePath.cubicTo(64.526f, 51.651f, 65.186f, 51.539f, 65.829f, 51.357f);
                pathInstancePath.cubicTo(65.934f, 51.328f, 66.038f, 51.296f, 66.142f, 51.265f);
                pathInstancePath.cubicTo(70.304f, 50.056f, 73.778f, 47.428f, 75.866f, 44.0f);
                pathInstancePath.cubicTo(77.222f, 41.776f, 78.0f, 39.22f, 78.0f, 36.5f);
                pathInstancePath.cubicTo(78.0f, 27.953f, 70.374f, 21.0f, 61.0f, 21.0f);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
