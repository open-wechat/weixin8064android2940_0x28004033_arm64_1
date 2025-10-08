package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class shake_success_icon_no_activity extends c {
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
        paintInstancePaint3.setColor(-11286451);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(106.78f, 0.0f);
        pathInstancePath.lineTo(114.26f, 0.0f);
        pathInstancePath.cubicTo(143.67f, 0.83f, 172.5f, 13.86f, 192.4f, 35.56f);
        pathInstancePath.cubicTo(210.27f, 54.61f, 220.71f, 80.13f, 222.0f, 106.17f);
        pathInstancePath.lineTo(222.0f, 115.49f);
        pathInstancePath.cubicTo(220.85f, 140.93f, 210.93f, 165.91f, 193.85f, 184.84f);
        pathInstancePath.cubicTo(173.91f, 207.48f, 144.4f, 221.16f, 114.26f, 222.0f);
        pathInstancePath.lineTo(107.88f, 222.0f);
        pathInstancePath.cubicTo(78.88f, 221.22f, 50.43f, 208.59f, 30.55f, 187.44f);
        pathInstancePath.cubicTo(12.11f, 168.27f, 1.27f, 142.3f, 0.0f, 115.78f);
        pathInstancePath.lineTo(0.0f, 107.09f);
        pathInstancePath.cubicTo(1.01f, 80.27f, 11.92f, 53.95f, 30.53f, 34.57f);
        pathInstancePath.cubicTo(50.17f, 13.67f, 78.16f, 1.14f, 106.78f, 0.0f);
        pathInstancePath.lineTo(106.78f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(166.75f, 67.7f);
        pathInstancePath.cubicTo(141.11f, 93.18f, 115.52f, 118.69f, 89.88f, 144.16f);
        pathInstancePath.cubicTo(78.65f, 133.04f, 67.47f, 121.87f, 56.26f, 110.74f);
        pathInstancePath.cubicTo(55.32f, 109.66f, 53.84f, 108.99f, 52.43f, 109.53f);
        pathInstancePath.cubicTo(49.78f, 111.27f, 45.1f, 115.1f, 48.7f, 118.23f);
        pathInstancePath.cubicTo(60.56f, 130.06f, 72.47f, 141.86f, 84.32f, 153.7f);
        pathInstancePath.cubicTo(85.66f, 154.99f, 86.88f, 156.46f, 88.47f, 157.46f);
        pathInstancePath.cubicTo(90.13f, 158.14f, 91.93f, 157.42f, 93.02f, 156.09f);
        pathInstancePath.cubicTo(120.24f, 128.93f, 147.59f, 101.89f, 174.75f, 74.68f);
        pathInstancePath.cubicTo(177.24f, 72.17f, 174.1f, 69.35f, 172.21f, 67.69f);
        pathInstancePath.cubicTo(170.84f, 65.92f, 168.1f, 65.88f, 166.75f, 67.7f);
        pathInstancePath.lineTo(166.75f, 67.7f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 47.0f, 0.0f, 1.0f, 66.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(119.75f, 1.7f);
        pathInstancePath2.cubicTo(121.1f, -0.12f, 123.84f, -0.08f, 125.21f, 1.69f);
        pathInstancePath2.cubicTo(127.1f, 3.35f, 130.24f, 6.17f, 127.75f, 8.68f);
        pathInstancePath2.cubicTo(100.59f, 35.89f, 73.24f, 62.93f, 46.02f, 90.09f);
        pathInstancePath2.cubicTo(44.93f, 91.42f, 43.13f, 92.14f, 41.47f, 91.46f);
        pathInstancePath2.cubicTo(39.88f, 90.46f, 38.66f, 88.99f, 37.32f, 87.7f);
        pathInstancePath2.cubicTo(25.47f, 75.86f, 13.56f, 64.06f, 1.7f, 52.23f);
        pathInstancePath2.cubicTo(-1.9f, 49.1f, 2.78f, 45.27f, 5.43f, 43.53f);
        pathInstancePath2.cubicTo(6.84f, 42.99f, 8.32f, 43.66f, 9.26f, 44.74f);
        pathInstancePath2.cubicTo(20.47f, 55.87f, 31.65f, 67.04f, 42.88f, 78.16f);
        pathInstancePath2.cubicTo(68.52f, 52.69f, 94.11f, 27.18f, 119.75f, 1.7f);
        pathInstancePath2.lineTo(119.75f, 1.7f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
