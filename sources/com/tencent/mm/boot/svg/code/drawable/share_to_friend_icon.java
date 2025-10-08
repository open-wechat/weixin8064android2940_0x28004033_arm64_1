package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class share_to_friend_icon extends c {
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
                paintInstancePaint3.setColor(-12799249);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 11.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(27.39f, 1.59f);
                pathInstancePath.cubicTo(34.1f, -0.34f, 42.03f, 2.41f, 45.55f, 8.57f);
                pathInstancePath.cubicTo(50.69f, 17.75f, 47.8f, 30.26f, 40.07f, 37.12f);
                pathInstancePath.cubicTo(38.37f, 38.32f, 38.73f, 41.26f, 40.63f, 42.07f);
                pathInstancePath.cubicTo(48.12f, 45.88f, 55.8f, 50.27f, 60.7f, 57.32f);
                pathInstancePath.cubicTo(63.44f, 60.98f, 63.18f, 65.75f, 62.92f, 70.07f);
                pathInstancePath.cubicTo(62.88f, 71.98f, 60.86f, 73.2f, 59.09f, 72.98f);
                pathInstancePath.cubicTo(41.02f, 73.01f, 22.93f, 73.01f, 4.86f, 72.98f);
                pathInstancePath.cubicTo(3.09f, 73.2f, 1.11f, 71.94f, 1.08f, 70.05f);
                pathInstancePath.cubicTo(0.85f, 65.98f, 0.57f, 61.52f, 2.96f, 57.98f);
                pathInstancePath.cubicTo(7.67f, 50.59f, 15.53f, 46.13f, 23.04f, 42.09f);
                pathInstancePath.cubicTo(25.09f, 41.02f, 25.02f, 38.06f, 23.18f, 36.81f);
                pathInstancePath.cubicTo(16.97f, 30.9f, 14.24f, 21.58f, 16.21f, 13.24f);
                pathInstancePath.cubicTo(17.51f, 7.74f, 21.84f, 2.97f, 27.39f, 1.59f);
                pathInstancePath.lineTo(27.39f, 1.59f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(57.39f, 12.35f);
                pathInstancePath2.cubicTo(61.78f, 5.69f, 72.63f, 5.2f, 77.63f, 11.4f);
                pathInstancePath2.cubicTo(82.95f, 18.02f, 81.57f, 28.16f, 76.57f, 34.55f);
                pathInstancePath2.cubicTo(75.23f, 36.15f, 72.17f, 38.3f, 74.42f, 40.47f);
                pathInstancePath2.cubicTo(80.64f, 43.86f, 87.25f, 47.44f, 91.24f, 53.54f);
                pathInstancePath2.cubicTo(93.55f, 56.87f, 93.11f, 61.13f, 92.88f, 64.96f);
                pathInstancePath2.cubicTo(92.77f, 66.27f, 91.38f, 67.11f, 90.15f, 66.98f);
                pathInstancePath2.cubicTo(82.44f, 67.05f, 74.73f, 66.97f, 67.02f, 67.0f);
                pathInstancePath2.cubicTo(66.74f, 57.77f, 60.71f, 49.78f, 52.66f, 45.67f);
                pathInstancePath2.cubicTo(55.44f, 43.69f, 58.58f, 42.3f, 61.36f, 40.34f);
                pathInstancePath2.cubicTo(62.61f, 39.12f, 61.92f, 37.31f, 60.74f, 36.34f);
                pathInstancePath2.cubicTo(54.71f, 30.25f, 52.54f, 19.75f, 57.39f, 12.35f);
                pathInstancePath2.lineTo(57.39f, 12.35f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
