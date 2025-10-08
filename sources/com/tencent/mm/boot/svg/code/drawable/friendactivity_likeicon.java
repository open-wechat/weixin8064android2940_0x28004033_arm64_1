package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class friendactivity_likeicon extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 90;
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
                paintInstancePaint3.setColor(-11048043);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(71.1331f, 24.4856f);
                pathInstancePath.cubicTo(68.5289f, 21.8813f, 65.1512f, 20.5581f, 61.6891f, 20.5581f);
                pathInstancePath.cubicTo(58.2601f, 20.5581f, 54.6961f, 21.8563f, 51.6857f, 24.5752f);
                pathInstancePath.lineTo(45.0153f, 31.2457f);
                pathInstancePath.lineTo(37.6783f, 23.9679f);
                pathInstancePath.cubicTo(35.0008f, 21.5641f, 31.6037f, 20.4006f, 28.2205f, 20.4803f);
                pathInstancePath.cubicTo(24.823f, 20.5603f, 21.4579f, 21.8945f, 18.8669f, 24.4856f);
                pathInstancePath.cubicTo(16.1936f, 27.1588f, 14.8578f, 30.657f, 14.8578f, 34.1644f);
                pathInstancePath.cubicTo(14.8578f, 37.6548f, 16.1808f, 41.1361f, 18.8283f, 43.8044f);
                pathInstancePath.lineTo(44.9973f, 67.9201f);
                pathInstancePath.lineTo(71.6923f, 43.2505f);
                pathInstancePath.cubicTo(74.068f, 40.5803f, 75.2176f, 37.2028f, 75.1384f, 33.8392f);
                pathInstancePath.cubicTo(75.0583f, 30.4416f, 73.7241f, 27.0766f, 71.1331f, 24.4856f);
                pathInstancePath.close();
                pathInstancePath.moveTo(61.6891f, 14.9331f);
                pathInstancePath.cubicTo(66.6099f, 14.9331f, 71.4282f, 16.8257f, 75.1106f, 20.5081f);
                pathInstancePath.cubicTo(78.7642f, 24.1617f, 80.6491f, 28.9214f, 80.7618f, 33.7067f);
                pathInstancePath.cubicTo(80.8745f, 38.4913f, 79.217f, 43.3207f, 75.7825f, 47.1146f);
                pathInstancePath.lineTo(75.6983f, 47.2076f);
                pathInstancePath.lineTo(47.6713f, 73.1081f);
                pathInstancePath.cubicTo(46.1641f, 74.501f, 43.8398f, 74.5026f, 42.3306f, 73.1119f);
                pathInstancePath.lineTo(14.93f, 47.8613f);
                pathInstancePath.lineTo(14.8894f, 47.8207f);
                pathInstancePath.cubicTo(11.1189f, 44.0502f, 9.23282f, 39.1026f, 9.23282f, 34.1644f);
                pathInstancePath.cubicTo(9.23281f, 29.2261f, 11.1189f, 24.2786f, 14.8894f, 20.5081f);
                pathInstancePath.cubicTo(18.5431f, 16.8544f, 23.3027f, 14.9696f, 28.088f, 14.8569f);
                pathInstancePath.cubicTo(32.8742f, 14.7441f, 37.7053f, 16.4027f, 41.4997f, 19.8396f);
                pathInstancePath.lineTo(41.547f, 19.8824f);
                pathInstancePath.lineTo(44.9992f, 23.3068f);
                pathInstancePath.lineTo(47.8038f, 20.5023f);
                pathInstancePath.lineTo(47.8528f, 20.4576f);
                pathInstancePath.cubicTo(51.8712f, 16.8012f, 56.7921f, 14.9331f, 61.6891f, 14.9331f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
