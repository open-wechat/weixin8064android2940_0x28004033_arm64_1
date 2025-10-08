package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ofm_emostore_icon extends c {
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
                paintInstancePaint3.setColor(-1);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 16.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(24.45f, 1.72f);
                pathInstancePath.cubicTo(40.07f, -2.09f, 57.26f, 8.51f, 60.97f, 24.12f);
                pathInstancePath.cubicTo(65.19f, 38.86f, 56.54f, 55.72f, 42.15f, 60.92f);
                pathInstancePath.cubicTo(28.52f, 66.5f, 11.52f, 60.56f, 4.31f, 47.73f);
                pathInstancePath.cubicTo(-2.87f, 36.0f, -0.8f, 19.65f, 9.09f, 10.08f);
                pathInstancePath.cubicTo(13.27f, 5.9f, 18.67f, 2.96f, 24.45f, 1.72f);
                pathInstancePath.lineTo(24.45f, 1.72f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.17f, 17.07f);
                pathInstancePath.cubicTo(13.49f, 18.92f, 13.95f, 25.17f, 17.95f, 26.36f);
                pathInstancePath.cubicTo(21.46f, 27.53f, 24.61f, 23.5f, 23.56f, 20.23f);
                pathInstancePath.cubicTo(23.05f, 17.48f, 19.71f, 15.55f, 17.17f, 17.07f);
                pathInstancePath.lineTo(17.17f, 17.07f);
                pathInstancePath.close();
                pathInstancePath.moveTo(41.36f, 17.28f);
                pathInstancePath.cubicTo(38.2f, 19.32f, 38.58f, 24.76f, 42.09f, 26.21f);
                pathInstancePath.cubicTo(45.34f, 27.7f, 48.8f, 24.25f, 48.24f, 20.98f);
                pathInstancePath.cubicTo(48.14f, 17.74f, 44.14f, 15.22f, 41.36f, 17.28f);
                pathInstancePath.lineTo(41.36f, 17.28f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.9f, 36.58f);
                pathInstancePath.cubicTo(12.04f, 40.99f, 14.08f, 45.33f, 17.62f, 48.33f);
                pathInstancePath.cubicTo(23.73f, 53.55f, 32.94f, 54.15f, 40.17f, 51.04f);
                pathInstancePath.cubicTo(46.02f, 48.47f, 49.67f, 42.62f, 51.09f, 36.57f);
                pathInstancePath.cubicTo(44.43f, 35.73f, 37.76f, 34.82f, 31.03f, 34.74f);
                pathInstancePath.cubicTo(24.29f, 34.82f, 17.59f, 35.73f, 10.9f, 36.58f);
                pathInstancePath.lineTo(10.9f, 36.58f);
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
