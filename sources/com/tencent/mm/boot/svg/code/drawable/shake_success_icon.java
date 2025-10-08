package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class shake_success_icon extends c {
    private final int width = 222;
    private final int height = 222;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 222;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-8806);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(108.41f, 0.0f);
        pathInstancePath.lineTo(113.56f, 0.0f);
        pathInstancePath.cubicTo(139.19f, 0.58f, 164.5f, 10.31f, 183.78f, 27.22f);
        pathInstancePath.cubicTo(206.99f, 47.15f, 221.11f, 77.02f, 222.0f, 107.59f);
        pathInstancePath.lineTo(222.0f, 111.72f);
        pathInstancePath.cubicTo(221.92f, 139.4f, 210.98f, 166.83f, 191.95f, 186.92f);
        pathInstancePath.cubicTo(171.7f, 208.74f, 142.35f, 221.7f, 112.58f, 222.0f);
        pathInstancePath.lineTo(107.9f, 222.0f);
        pathInstancePath.cubicTo(79.15f, 221.23f, 50.91f, 208.82f, 31.06f, 187.98f);
        pathInstancePath.cubicTo(12.03f, 168.43f, 0.85f, 141.66f, 0.0f, 114.41f);
        pathInstancePath.lineTo(0.0f, 107.69f);
        pathInstancePath.cubicTo(0.84f, 79.23f, 13.02f, 51.32f, 33.52f, 31.54f);
        pathInstancePath.cubicTo(53.31f, 12.06f, 80.65f, 0.61f, 108.41f, 0.0f);
        pathInstancePath.lineTo(108.41f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(166.8f, 67.65f);
        pathInstancePath.cubicTo(141.14f, 93.13f, 115.55f, 118.68f, 89.88f, 144.15f);
        pathInstancePath.cubicTo(78.41f, 132.89f, 67.14f, 121.42f, 55.64f, 110.2f);
        pathInstancePath.cubicTo(53.08f, 107.82f, 50.36f, 110.96f, 48.69f, 112.83f);
        pathInstancePath.cubicTo(47.23f, 114.01f, 46.74f, 116.38f, 48.25f, 117.73f);
        pathInstancePath.cubicTo(61.05f, 130.61f, 73.99f, 143.36f, 86.84f, 156.19f);
        pathInstancePath.cubicTo(88.39f, 158.28f, 91.57f, 158.14f, 93.05f, 156.06f);
        pathInstancePath.cubicTo(120.26f, 128.91f, 147.6f, 101.88f, 174.75f, 74.68f);
        pathInstancePath.cubicTo(177.24f, 72.19f, 174.13f, 69.37f, 172.24f, 67.73f);
        pathInstancePath.cubicTo(170.89f, 65.97f, 168.16f, 65.84f, 166.8f, 67.65f);
        pathInstancePath.lineTo(166.8f, 67.65f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1940159);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 47.0f, 0.0f, 1.0f, 66.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(119.8f, 1.65f);
        pathInstancePath2.cubicTo(121.16f, -0.16f, 123.89f, -0.03f, 125.24f, 1.73f);
        pathInstancePath2.cubicTo(127.13f, 3.37f, 130.24f, 6.19f, 127.75f, 8.68f);
        pathInstancePath2.cubicTo(100.6f, 35.88f, 73.26f, 62.91f, 46.05f, 90.06f);
        pathInstancePath2.cubicTo(44.57f, 92.14f, 41.39f, 92.28f, 39.84f, 90.19f);
        pathInstancePath2.cubicTo(26.99f, 77.36f, 14.05f, 64.61f, 1.25f, 51.73f);
        pathInstancePath2.cubicTo(-0.26f, 50.38f, 0.23f, 48.01f, 1.69f, 46.83f);
        pathInstancePath2.cubicTo(3.36f, 44.96f, 6.08f, 41.82f, 8.64f, 44.2f);
        pathInstancePath2.cubicTo(20.14f, 55.42f, 31.41f, 66.89f, 42.88f, 78.15f);
        pathInstancePath2.cubicTo(68.55f, 52.68f, 94.14f, 27.13f, 119.8f, 1.65f);
        pathInstancePath2.lineTo(119.8f, 1.65f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
