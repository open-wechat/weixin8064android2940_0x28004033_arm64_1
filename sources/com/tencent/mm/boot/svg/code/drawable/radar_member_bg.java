package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radar_member_bg extends c {
    private final int width = 210;
    private final int height = 210;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 210;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-263173);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(24.7f, 33.63f);
        pathInstancePath.cubicTo(40.27f, 15.91f, 62.45f, 4.14f, 85.88f, 1.28f);
        pathInstancePath.cubicTo(108.44f, -1.63f, 131.96f, 3.59f, 151.09f, 15.93f);
        pathInstancePath.cubicTo(172.67f, 29.61f, 188.49f, 52.03f, 194.03f, 76.98f);
        pathInstancePath.cubicTo(200.74f, 105.79f, 193.44f, 137.4f, 174.77f, 160.34f);
        pathInstancePath.cubicTo(173.15f, 160.22f, 171.53f, 160.1f, 169.92f, 159.98f);
        pathInstancePath.cubicTo(183.87f, 143.67f, 192.18f, 122.51f, 192.44f, 100.99f);
        pathInstancePath.cubicTo(193.16f, 79.56f, 185.98f, 58.09f, 172.86f, 41.17f);
        pathInstancePath.cubicTo(159.56f, 23.77f, 139.95f, 11.4f, 118.6f, 6.64f);
        pathInstancePath.cubicTo(99.24f, 2.59f, 78.5f, 4.25f, 60.39f, 12.4f);
        pathInstancePath.cubicTo(38.52f, 21.96f, 20.59f, 40.16f, 11.33f, 62.16f);
        pathInstancePath.cubicTo(-0.62f, 90.04f, 2.12f, 123.71f, 18.58f, 149.22f);
        pathInstancePath.cubicTo(17.56f, 149.45f, 15.51f, 149.9f, 14.49f, 150.13f);
        pathInstancePath.cubicTo(3.87f, 132.83f, -1.21f, 112.21f, 0.26f, 91.96f);
        pathInstancePath.cubicTo(1.63f, 70.52f, 10.41f, 49.66f, 24.7f, 33.63f);
        pathInstancePath.lineTo(24.7f, 33.63f);
        pathInstancePath.lineTo(24.7f, 33.63f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(99.0f, 198.0f);
        pathInstancePath2.cubicTo(153.6762f, 198.0f, 198.0f, 153.6762f, 198.0f, 99.0f);
        pathInstancePath2.cubicTo(198.0f, 44.32381f, 153.6762f, 0.0f, 99.0f, 0.0f);
        pathInstancePath2.cubicTo(44.32381f, 0.0f, 0.0f, 44.32381f, 0.0f, 99.0f);
        pathInstancePath2.cubicTo(0.0f, 153.6762f, 44.32381f, 198.0f, 99.0f, 198.0f);
        pathInstancePath2.lineTo(99.0f, 198.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(99.0f, 193.0f);
        pathInstancePath2.cubicTo(150.91476f, 193.0f, 193.0f, 150.91476f, 193.0f, 99.0f);
        pathInstancePath2.cubicTo(193.0f, 47.08523f, 150.91476f, 5.0f, 99.0f, 5.0f);
        pathInstancePath2.cubicTo(47.08523f, 5.0f, 5.0f, 47.08523f, 5.0f, 99.0f);
        pathInstancePath2.cubicTo(5.0f, 150.91476f, 47.08523f, 193.0f, 99.0f, 193.0f);
        pathInstancePath2.lineTo(99.0f, 193.0f);
        pathInstancePath2.close();
        Paint paintInstancePaint6 = c.instancePaint(looper);
        paintInstancePaint6.setFlags(385);
        paintInstancePaint6.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.STROKE);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(1.0f);
        paintInstancePaint7.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint7.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint7.setStrokeMiter(4.0f);
        paintInstancePaint7.setPathEffect(null);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 198.0f, 0.0f, 0.0f, 0.0f, 198.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint5, 0.5f, 0.0f, 0.5f, 1.0f, new int[]{-1, -1184275}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
