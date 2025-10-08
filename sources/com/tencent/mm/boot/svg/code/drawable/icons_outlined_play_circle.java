package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_play_circle extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                pathInstancePath.moveTo(36.0003f, 62.401f);
                pathInstancePath.cubicTo(50.5806f, 62.401f, 62.4003f, 50.5813f, 62.4003f, 36.001f);
                pathInstancePath.cubicTo(62.4003f, 21.4207f, 50.5806f, 9.60098f, 36.0003f, 9.60098f);
                pathInstancePath.cubicTo(21.42f, 9.60098f, 9.60031f, 21.4207f, 9.60031f, 36.001f);
                pathInstancePath.cubicTo(9.60031f, 50.5813f, 21.42f, 62.401f, 36.0003f, 62.401f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0003f, 66.001f);
                pathInstancePath.cubicTo(19.4318f, 66.001f, 6.00031f, 52.5695f, 6.00031f, 36.001f);
                pathInstancePath.cubicTo(6.00031f, 19.4324f, 19.4318f, 6.00098f, 36.0003f, 6.00098f);
                pathInstancePath.cubicTo(52.5689f, 6.00098f, 66.0003f, 19.4324f, 66.0003f, 36.001f);
                pathInstancePath.cubicTo(66.0003f, 52.5695f, 52.5689f, 66.001f, 36.0003f, 66.001f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(31.2237f, 24.4049f);
                pathInstancePath2.lineTo(49.0185f, 34.5733f);
                pathInstancePath2.cubicTo(49.7953f, 35.0172f, 50.0652f, 36.0068f, 49.6213f, 36.7836f);
                pathInstancePath2.cubicTo(49.4778f, 37.0347f, 49.2697f, 37.2429f, 49.0185f, 37.3864f);
                pathInstancePath2.lineTo(31.2237f, 47.5549f);
                pathInstancePath2.cubicTo(30.4469f, 47.9988f, 29.4573f, 47.7289f, 29.0134f, 46.952f);
                pathInstancePath2.cubicTo(28.8736f, 46.7073f, 28.8f, 46.4302f, 28.8f, 46.1483f);
                pathInstancePath2.lineTo(28.8f, 25.8114f);
                pathInstancePath2.cubicTo(28.8f, 24.9167f, 29.5253f, 24.1914f, 30.42f, 24.1914f);
                pathInstancePath2.cubicTo(30.7019f, 24.1914f, 30.979f, 24.265f, 31.2237f, 24.4049f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
