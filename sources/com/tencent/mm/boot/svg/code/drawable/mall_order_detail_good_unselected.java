package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_order_detail_good_unselected extends c {
    private final int width = 132;
    private final int height = 132;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 132;
        }
        if (i16 != 2) {
            return 0;
        }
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 1.2246469E-16f, 132.0f, -1.2246469E-16f, -1.0f, 132.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1907998);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(65.38f, 0.0f);
        pathInstancePath.lineTo(68.18f, 0.0f);
        pathInstancePath.cubicTo(85.21f, 0.57f, 101.88f, 7.96f, 113.62f, 20.32f);
        pathInstancePath.cubicTo(124.75f, 31.8f, 131.3f, 47.43f, 132.0f, 63.38f);
        pathInstancePath.lineTo(132.0f, 66.62f);
        pathInstancePath.cubicTo(131.9f, 83.95f, 124.61f, 101.09f, 112.16f, 113.16f);
        pathInstancePath.cubicTo(100.64f, 124.56f, 84.79f, 131.31f, 68.62f, 132.0f);
        pathInstancePath.lineTo(63.81f, 132.0f);
        pathInstancePath.cubicTo(47.0f, 131.44f, 30.52f, 124.23f, 18.82f, 112.13f);
        pathInstancePath.cubicTo(6.97f, 100.12f, 0.08f, 83.42f, 0.0f, 66.54f);
        pathInstancePath.lineTo(0.0f, 65.4f);
        pathInstancePath.cubicTo(0.1f, 48.3f, 7.18f, 31.4f, 19.33f, 19.36f);
        pathInstancePath.cubicTo(31.36f, 7.2f, 48.27f, 0.11f, 65.38f, 0.0f);
        pathInstancePath.lineTo(65.38f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(43.89f, 43.93f);
        pathInstancePath.cubicTo(39.92f, 44.73f, 38.86f, 49.15f, 40.22f, 52.51f);
        pathInstancePath.cubicTo(39.07f, 53.92f, 37.35f, 55.16f, 37.21f, 57.14f);
        pathInstancePath.cubicTo(37.06f, 58.92f, 38.18f, 60.48f, 38.79f, 62.08f);
        pathInstancePath.cubicTo(37.49f, 63.78f, 35.58f, 65.5f, 36.05f, 67.89f);
        pathInstancePath.cubicTo(36.16f, 70.06f, 38.14f, 71.22f, 39.59f, 72.52f);
        pathInstancePath.cubicTo(38.44f, 74.14f, 36.68f, 75.73f, 37.02f, 77.93f);
        pathInstancePath.cubicTo(37.17f, 80.87f, 39.95f, 83.2f, 42.86f, 82.97f);
        pathInstancePath.cubicTo(49.81f, 83.1f, 56.76f, 82.95f, 63.71f, 82.99f);
        pathInstancePath.cubicTo(62.69f, 87.61f, 62.31f, 92.38f, 63.05f, 97.07f);
        pathInstancePath.cubicTo(63.6f, 100.51f, 63.89f, 104.86f, 67.46f, 106.59f);
        pathInstancePath.cubicTo(69.15f, 107.71f, 72.47f, 108.45f, 73.28f, 105.92f);
        pathInstancePath.cubicTo(73.72f, 101.08f, 72.82f, 96.08f, 74.5f, 91.38f);
        pathInstancePath.cubicTo(76.47f, 85.0f, 81.87f, 78.59f, 89.07f, 78.7f);
        pathInstancePath.cubicTo(90.86f, 78.38f, 93.95f, 78.6f, 93.92f, 76.02f);
        pathInstancePath.cubicTo(94.0f, 66.77f, 94.24f, 57.49f, 93.74f, 48.25f);
        pathInstancePath.cubicTo(88.93f, 47.98f, 84.07f, 47.45f, 79.68f, 45.33f);
        pathInstancePath.cubicTo(68.56f, 40.0f, 55.49f, 40.72f, 43.89f, 43.93f);
        pathInstancePath.lineTo(43.89f, 43.93f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-5000269);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 35.0f, 0.0f, 1.0f, 41.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.89f, 2.93f);
        pathInstancePath2.cubicTo(20.49f, -0.28f, 33.56f, -1.0f, 44.68f, 4.33f);
        pathInstancePath2.cubicTo(49.07f, 6.45f, 53.93f, 6.98f, 58.74f, 7.25f);
        pathInstancePath2.cubicTo(59.24f, 16.49f, 59.0f, 25.77f, 58.92f, 35.02f);
        pathInstancePath2.cubicTo(58.95f, 37.6f, 55.86f, 37.38f, 54.07f, 37.7f);
        pathInstancePath2.cubicTo(46.87f, 37.59f, 41.47f, 44.0f, 39.5f, 50.38f);
        pathInstancePath2.cubicTo(37.82f, 55.08f, 38.72f, 60.08f, 38.28f, 64.92f);
        pathInstancePath2.cubicTo(37.47f, 67.45f, 34.15f, 66.71f, 32.46f, 65.59f);
        pathInstancePath2.cubicTo(28.89f, 63.86f, 28.6f, 59.51f, 28.05f, 56.07f);
        pathInstancePath2.cubicTo(27.31f, 51.38f, 27.69f, 46.61f, 28.71f, 41.99f);
        pathInstancePath2.cubicTo(21.76f, 41.95f, 14.81f, 42.1f, 7.86f, 41.97f);
        pathInstancePath2.cubicTo(4.95f, 42.2f, 2.17f, 39.87f, 2.02f, 36.93f);
        pathInstancePath2.cubicTo(1.68f, 34.73f, 3.44f, 33.14f, 4.59f, 31.52f);
        pathInstancePath2.cubicTo(3.14f, 30.22f, 1.16f, 29.06f, 1.05f, 26.89f);
        pathInstancePath2.cubicTo(0.58f, 24.5f, 2.49f, 22.78f, 3.79f, 21.08f);
        pathInstancePath2.cubicTo(3.18f, 19.48f, 2.06f, 17.92f, 2.21f, 16.14f);
        pathInstancePath2.cubicTo(2.35f, 14.16f, 4.07f, 12.92f, 5.22f, 11.51f);
        pathInstancePath2.cubicTo(3.86f, 8.15f, 4.92f, 3.73f, 8.89f, 2.93f);
        pathInstancePath2.lineTo(8.89f, 2.93f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
