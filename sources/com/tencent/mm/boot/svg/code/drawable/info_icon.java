package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class info_icon extends c {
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
                paintInstancePaint3.setColor(-4868683);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 23.0f, 0.0f, 1.0f, 23.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.43f, 0.56f);
                pathInstancePath.cubicTo(26.75f, -0.88f, 33.58f, 0.53f, 38.89f, 4.21f);
                pathInstancePath.cubicTo(47.37f, 10.01f, 51.78f, 21.3f, 49.26f, 31.28f);
                pathInstancePath.cubicTo(47.01f, 40.43f, 39.16f, 47.82f, 29.91f, 49.59f);
                pathInstancePath.cubicTo(17.72f, 51.88f, 4.26f, 44.13f, 0.95f, 32.0f);
                pathInstancePath.cubicTo(-3.19f, 18.46f, 6.49f, 2.93f, 20.43f, 0.56f);
                pathInstancePath.lineTo(20.43f, 0.56f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.46f, 3.53f);
                pathInstancePath.cubicTo(11.63f, 5.29f, 4.4f, 13.0f, 3.28f, 21.94f);
                pathInstancePath.cubicTo(2.12f, 29.59f, 5.43f, 37.68f, 11.58f, 42.35f);
                pathInstancePath.cubicTo(17.99f, 47.43f, 27.32f, 48.37f, 34.62f, 44.71f);
                pathInstancePath.cubicTo(41.38f, 41.48f, 46.2f, 34.55f, 46.83f, 27.08f);
                pathInstancePath.cubicTo(47.61f, 19.72f, 44.29f, 12.11f, 38.4f, 7.64f);
                pathInstancePath.cubicTo(33.4f, 3.72f, 26.66f, 2.21f, 20.46f, 3.53f);
                pathInstancePath.lineTo(20.46f, 3.53f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(24.26f, 11.33f);
                pathInstancePath2.cubicTo(27.01f, 9.64f, 29.55f, 14.15f, 26.77f, 15.67f);
                pathInstancePath2.cubicTo(24.01f, 17.4f, 21.42f, 12.82f, 24.26f, 11.33f);
                pathInstancePath2.lineTo(24.26f, 11.33f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(21.0f, 19.0f);
                pathInstancePath3.cubicTo(23.29f, 19.0f, 25.58f, 19.0f, 27.87f, 19.01f);
                pathInstancePath3.cubicTo(27.86f, 25.15f, 27.86f, 31.3f, 27.86f, 37.45f);
                pathInstancePath3.cubicTo(28.91f, 37.46f, 29.95f, 37.47f, 31.0f, 37.48f);
                pathInstancePath3.lineTo(31.0f, 38.99f);
                pathInstancePath3.cubicTo(27.67f, 39.0f, 24.33f, 39.0f, 21.0f, 38.99f);
                pathInstancePath3.lineTo(21.0f, 37.49f);
                pathInstancePath3.cubicTo(22.05f, 37.47f, 23.1f, 37.44f, 24.15f, 37.4f);
                pathInstancePath3.cubicTo(24.12f, 31.78f, 24.15f, 26.17f, 24.14f, 20.55f);
                pathInstancePath3.cubicTo(23.09f, 20.54f, 22.05f, 20.53f, 21.0f, 20.53f);
                pathInstancePath3.lineTo(21.0f, 19.0f);
                pathInstancePath3.lineTo(21.0f, 19.0f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint6);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
