package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_wxcredit_success extends c {
    private final int width = 240;
    private final int height = 240;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 240;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
                float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-15879408);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(95.55f, 0.86f);
                pathInstancePath.cubicTo(119.32f, -2.19f, 144.07f, 2.98f, 164.58f, 15.41f);
                pathInstancePath.cubicTo(186.83f, 28.72f, 204.03f, 50.3f, 211.85f, 75.04f);
                pathInstancePath.cubicTo(219.43f, 98.53f, 218.59f, 124.63f, 209.5f, 147.57f);
                pathInstancePath.cubicTo(199.91f, 172.1f, 180.97f, 192.79f, 157.4f, 204.55f);
                pathInstancePath.cubicTo(134.65f, 216.07f, 107.76f, 218.98f, 83.03f, 212.84f);
                pathInstancePath.cubicTo(56.39f, 206.36f, 32.6f, 189.18f, 17.92f, 166.03f);
                pathInstancePath.cubicTo(4.3f, 144.85f, -1.44f, 118.78f, 1.94f, 93.84f);
                pathInstancePath.cubicTo(4.98f, 69.99f, 16.41f, 47.37f, 33.67f, 30.65f);
                pathInstancePath.cubicTo(50.33f, 14.34f, 72.39f, 3.65f, 95.55f, 0.86f);
                pathInstancePath.lineTo(95.55f, 0.86f);
                pathInstancePath.close();
                pathInstancePath.moveTo(158.3f, 71.29f);
                pathInstancePath.cubicTo(138.2f, 94.33f, 118.23f, 117.5f, 98.19f, 140.6f);
                pathInstancePath.cubicTo(88.05f, 130.48f, 77.91f, 120.35f, 67.79f, 110.2f);
                pathInstancePath.cubicTo(66.69f, 109.14f, 65.53f, 108.0f, 63.96f, 107.72f);
                pathInstancePath.cubicTo(58.37f, 106.48f, 52.71f, 114.39f, 57.26f, 118.78f);
                pathInstancePath.cubicTo(69.36f, 131.0f, 81.57f, 143.12f, 93.73f, 155.3f);
                pathInstancePath.cubicTo(96.07f, 158.1f, 100.88f, 158.18f, 103.15f, 155.26f);
                pathInstancePath.cubicTo(124.54f, 130.6f, 145.9f, 105.9f, 167.3f, 81.25f);
                pathInstancePath.cubicTo(168.06f, 80.26f, 168.99f, 79.31f, 169.25f, 78.04f);
                pathInstancePath.cubicTo(170.72f, 72.43f, 162.64f, 66.64f, 158.3f, 71.29f);
                pathInstancePath.lineTo(158.3f, 71.29f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
