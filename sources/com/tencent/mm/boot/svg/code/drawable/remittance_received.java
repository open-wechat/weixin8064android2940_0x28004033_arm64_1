package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class remittance_received extends c {
    private final int width = 270;
    private final int height = 270;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 270;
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
                paintInstancePaint3.setColor(-12601288);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(131.16f, 0.0f);
                pathInstancePath.lineTo(138.59f, 0.0f);
                pathInstancePath.cubicTo(169.69f, 0.83f, 200.36f, 12.7f, 223.71f, 33.28f);
                pathInstancePath.cubicTo(251.77f, 57.44f, 268.83f, 93.6f, 270.0f, 130.59f);
                pathInstancePath.lineTo(270.0f, 137.53f);
                pathInstancePath.cubicTo(269.48f, 168.53f, 257.86f, 199.15f, 237.66f, 222.67f);
                pathInstancePath.cubicTo(213.11f, 251.69f, 175.86f, 269.39f, 137.83f, 270.0f);
                pathInstancePath.lineTo(132.41f, 270.0f);
                pathInstancePath.cubicTo(106.69f, 269.5f, 81.14f, 261.55f, 59.82f, 247.12f);
                pathInstancePath.cubicTo(35.24f, 230.72f, 16.33f, 205.99f, 7.01f, 177.95f);
                pathInstancePath.cubicTo(2.53f, 164.82f, 0.31f, 150.97f, 0.0f, 137.13f);
                pathInstancePath.lineTo(0.0f, 133.07f);
                pathInstancePath.cubicTo(0.36f, 94.51f, 18.29f, 56.6f, 47.89f, 31.9f);
                pathInstancePath.cubicTo(70.96f, 12.2f, 100.85f, 0.89f, 131.16f, 0.0f);
                pathInstancePath.lineTo(131.16f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(203.02f, 82.05f);
                pathInstancePath.cubicTo(171.35f, 113.7f, 139.71f, 145.38f, 108.03f, 177.02f);
                pathInstancePath.cubicTo(95.98f, 165.08f, 84.03f, 153.03f, 72.01f, 141.05f);
                pathInstancePath.cubicTo(71.22f, 140.01f, 69.44f, 139.34f, 68.41f, 140.39f);
                pathInstancePath.cubicTo(65.92f, 142.65f, 63.6f, 145.1f, 61.23f, 147.49f);
                pathInstancePath.cubicTo(59.98f, 148.45f, 60.3f, 150.46f, 61.49f, 151.33f);
                pathInstancePath.cubicTo(76.33f, 166.21f, 91.18f, 181.09f, 106.08f, 195.91f);
                pathInstancePath.cubicTo(107.0f, 197.16f, 108.96f, 197.19f, 109.91f, 195.94f);
                pathInstancePath.cubicTo(144.3f, 161.65f, 178.59f, 127.26f, 212.96f, 92.94f);
                pathInstancePath.cubicTo(214.03f, 91.97f, 215.05f, 90.77f, 214.44f, 89.23f);
                pathInstancePath.cubicTo(211.96f, 86.51f, 209.35f, 83.91f, 206.66f, 81.41f);
                pathInstancePath.cubicTo(205.59f, 80.26f, 203.84f, 81.02f, 203.02f, 82.05f);
                pathInstancePath.lineTo(203.02f, 82.05f);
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
