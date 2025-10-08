package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wechat_pay extends c {
    private final int width = 310;
    private final int height = 310;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 310;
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(119.789f, 185.823f);
                pathInstancePath.cubicTo(118.622f, 186.418f, 117.309f, 186.768f, 115.917f, 186.768f);
                pathInstancePath.cubicTo(112.686f, 186.768f, 109.877f, 184.954f, 108.403f, 182.275f);
                pathInstancePath.lineTo(107.841f, 181.02f);
                pathInstancePath.lineTo(84.3223f, 128.381f);
                pathInstancePath.cubicTo(84.0683f, 127.808f, 83.9108f, 127.158f, 83.9108f, 126.527f);
                pathInstancePath.cubicTo(83.9108f, 124.104f, 85.8394f, 122.14f, 88.2153f, 122.14f);
                pathInstancePath.cubicTo(89.1886f, 122.14f, 90.0724f, 122.465f, 90.7951f, 123.012f);
                pathInstancePath.lineTo(118.543f, 143.163f);
                pathInstancePath.cubicTo(120.565f, 144.514f, 122.995f, 145.309f, 125.6f, 145.309f);
                pathInstancePath.cubicTo(127.149f, 145.309f, 128.634f, 145.017f, 130.011f, 144.503f);
                pathInstancePath.lineTo(260.509f, 85.2617f);
                pathInstancePath.cubicTo(237.119f, 57.1358f, 198.593f, 38.7515f, 155.001f, 38.7515f);
                pathInstancePath.cubicTo(83.6604f, 38.7515f, 25.8379f, 87.9115f, 25.8379f, 148.554f);
                pathInstancePath.cubicTo(25.8379f, 181.636f, 43.2311f, 211.423f, 70.4642f, 231.552f);
                pathInstancePath.cubicTo(72.6505f, 233.14f, 74.0781f, 235.749f, 74.0781f, 238.706f);
                pathInstancePath.cubicTo(74.0781f, 239.684f, 73.8813f, 240.567f, 73.6237f, 241.501f);
                pathInstancePath.cubicTo(71.4518f, 249.779f, 67.9703f, 263.028f, 67.8093f, 263.652f);
                pathInstancePath.cubicTo(67.5373f, 264.685f, 67.1115f, 265.773f, 67.1115f, 266.864f);
                pathInstancePath.cubicTo(67.1115f, 269.284f, 69.0366f, 271.251f, 71.4232f, 271.251f);
                pathInstancePath.cubicTo(72.3535f, 271.251f, 73.1156f, 270.897f, 73.9064f, 270.438f);
                pathInstancePath.lineTo(102.184f, 253.78f);
                pathInstancePath.cubicTo(104.31f, 252.528f, 106.56f, 251.754f, 109.044f, 251.754f);
                pathInstancePath.cubicTo(110.364f, 251.754f, 111.641f, 251.962f, 112.84f, 252.338f);
                pathInstancePath.cubicTo(126.032f, 256.207f, 140.266f, 258.357f, 155.001f, 258.357f);
                pathInstancePath.cubicTo(226.338f, 258.357f, 284.171f, 209.196f, 284.171f, 148.554f);
                pathInstancePath.cubicTo(284.171f, 130.192f, 278.836f, 112.891f, 269.454f, 97.6785f);
                pathInstancePath.lineTo(120.733f, 185.264f);
                pathInstancePath.lineTo(119.789f, 185.823f);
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
