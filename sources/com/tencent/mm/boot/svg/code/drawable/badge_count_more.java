package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class badge_count_more extends c {
    private final int width = 89;
    private final int height = 56;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 89;
        }
        if (i16 == 1) {
            return 56;
        }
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-372399);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 27.0f);
            pathInstancePath.cubicTo(0.0f, 12.088312f, 12.096977f, 0.0f, 26.990974f, 0.0f);
            pathInstancePath.lineTo(60.009026f, 0.0f);
            pathInstancePath.cubicTo(74.915726f, 0.0f, 87.0f, 12.085033f, 87.0f, 27.0f);
            pathInstancePath.lineTo(87.0f, 27.0f);
            pathInstancePath.cubicTo(87.0f, 41.91169f, 74.90302f, 54.0f, 60.009026f, 54.0f);
            pathInstancePath.lineTo(26.990974f, 54.0f);
            pathInstancePath.cubicTo(12.084271f, 54.0f, 0.0f, 41.914967f, 0.0f, 27.0f);
            pathInstancePath.lineTo(0.0f, 27.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(30.3f, 24.0f);
            pathInstancePath2.cubicTo(31.2f, 24.0f, 31.98f, 24.3f, 32.64f, 24.96f);
            pathInstancePath2.cubicTo(33.27f, 25.59f, 33.6f, 26.37f, 33.6f, 27.27f);
            pathInstancePath2.cubicTo(33.6f, 28.17f, 33.27f, 28.92f, 32.64f, 29.58f);
            pathInstancePath2.cubicTo(31.98f, 30.24f, 31.2f, 30.57f, 30.3f, 30.57f);
            pathInstancePath2.cubicTo(29.4f, 30.57f, 28.62f, 30.24f, 27.96f, 29.58f);
            pathInstancePath2.cubicTo(27.3f, 28.92f, 27.0f, 28.17f, 27.0f, 27.27f);
            pathInstancePath2.cubicTo(27.0f, 26.37f, 27.3f, 25.59f, 27.96f, 24.96f);
            pathInstancePath2.cubicTo(28.59f, 24.3f, 29.37f, 24.0f, 30.3f, 24.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(42.9f, 24.0f);
            pathInstancePath2.cubicTo(43.8f, 24.0f, 44.58f, 24.3f, 45.24f, 24.96f);
            pathInstancePath2.cubicTo(45.87f, 25.59f, 46.2f, 26.37f, 46.2f, 27.27f);
            pathInstancePath2.cubicTo(46.2f, 28.17f, 45.87f, 28.92f, 45.24f, 29.58f);
            pathInstancePath2.cubicTo(44.58f, 30.24f, 43.8f, 30.57f, 42.9f, 30.57f);
            pathInstancePath2.cubicTo(42.0f, 30.57f, 41.22f, 30.24f, 40.56f, 29.58f);
            pathInstancePath2.cubicTo(39.9f, 28.92f, 39.6f, 28.17f, 39.6f, 27.27f);
            pathInstancePath2.cubicTo(39.6f, 26.37f, 39.9f, 25.59f, 40.56f, 24.96f);
            pathInstancePath2.cubicTo(41.19f, 24.3f, 41.97f, 24.0f, 42.9f, 24.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(55.5f, 24.0f);
            pathInstancePath2.cubicTo(56.4f, 24.0f, 57.18f, 24.3f, 57.84f, 24.96f);
            pathInstancePath2.cubicTo(58.47f, 25.59f, 58.8f, 26.37f, 58.8f, 27.27f);
            pathInstancePath2.cubicTo(58.8f, 28.17f, 58.47f, 28.92f, 57.84f, 29.58f);
            pathInstancePath2.cubicTo(57.18f, 30.24f, 56.4f, 30.57f, 55.5f, 30.57f);
            pathInstancePath2.cubicTo(54.6f, 30.57f, 53.82f, 30.24f, 53.16f, 29.58f);
            pathInstancePath2.cubicTo(52.5f, 28.92f, 52.2f, 28.17f, 52.2f, 27.27f);
            pathInstancePath2.cubicTo(52.2f, 26.37f, 52.5f, 25.59f, 53.16f, 24.96f);
            pathInstancePath2.cubicTo(53.79f, 24.3f, 54.57f, 24.0f, 55.5f, 24.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
