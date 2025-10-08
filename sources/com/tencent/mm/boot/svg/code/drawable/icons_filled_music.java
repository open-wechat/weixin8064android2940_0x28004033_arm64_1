package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_music extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(54.0f, 12.926538f);
                pathInstancePath.lineTo(24.0f, 19.503462f);
                pathInstancePath.lineTo(24.0f, 54.587288f);
                pathInstancePath.lineTo(24.0f, 57.603806f);
                pathInstancePath.cubicTo(24.0f, 60.412968f, 22.11874f, 63.15209f, 19.588413f, 64.3322f);
                pathInstancePath.cubicTo(19.118036f, 64.551575f, 16.14658f, 65.21572f, 15.758582f, 65.29378f);
                pathInstancePath.cubicTo(12.030496f, 66.043785f, 9.166035f, 62.850475f, 9.008285f, 59.62134f);
                pathInstancePath.cubicTo(8.850535f, 56.39221f, 10.96819f, 53.699585f, 13.425209f, 53.205288f);
                pathInstancePath.lineTo(17.218742f, 52.253464f);
                pathInstancePath.cubicTo(18.559702f, 51.917004f, 19.5f, 50.711636f, 19.5f, 49.32911f);
                pathInstancePath.lineTo(19.5f, 18.935236f);
                pathInstancePath.lineTo(19.5f, 17.881247f);
                pathInstancePath.cubicTo(19.5f, 16.471695f, 20.481295f, 15.252241f, 21.858213f, 14.950698f);
                pathInstancePath.lineTo(56.679108f, 7.3249645f);
                pathInstancePath.cubicTo(57.488354f, 7.1477404f, 58.288048f, 7.660097f, 58.465275f, 8.469345f);
                pathInstancePath.cubicTo(58.488358f, 8.574749f, 58.5f, 8.682337f, 58.5f, 8.790238f);
                pathInstancePath.lineTo(58.5f, 10.462189f);
                pathInstancePath.lineTo(58.5f, 46.601345f);
                pathInstancePath.lineTo(58.5f, 49.617863f);
                pathInstancePath.cubicTo(58.5f, 52.427025f, 56.602406f, 55.166145f, 54.050106f, 56.346252f);
                pathInstancePath.cubicTo(53.575645f, 56.56563f, 50.57839f, 57.229782f, 50.187023f, 57.30784f);
                pathInstancePath.cubicTo(46.426563f, 58.057846f, 43.53723f, 54.864536f, 43.37811f, 51.635403f);
                pathInstancePath.cubicTo(43.21899f, 48.40627f, 45.355034f, 45.713642f, 47.833385f, 45.219345f);
                pathInstancePath.lineTo(51.70845f, 44.261543f);
                pathInstancePath.cubicTo(53.054424f, 43.928856f, 54.0f, 42.721104f, 54.0f, 41.334625f);
                pathInstancePath.lineTo(54.0f, 12.926538f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
