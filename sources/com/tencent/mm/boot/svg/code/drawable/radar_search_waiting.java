package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radar_search_waiting extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 48;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 7.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.9f, 0.0f);
                pathInstancePath.lineTo(34.1f, 0.0f);
                pathInstancePath.cubicTo(33.86f, 7.5f, 29.44f, 14.06f, 24.1f, 19.0f);
                pathInstancePath.cubicTo(29.21f, 23.71f, 33.38f, 29.87f, 34.09f, 36.94f);
                pathInstancePath.cubicTo(23.03f, 37.05f, 11.96f, 37.01f, 0.9f, 36.97f);
                pathInstancePath.cubicTo(1.62f, 29.89f, 5.78f, 23.72f, 10.9f, 19.01f);
                pathInstancePath.cubicTo(5.57f, 14.06f, 1.14f, 7.5f, 0.9f, 0.0f);
                pathInstancePath.lineTo(0.9f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.27f, 6.01f);
                pathInstancePath.cubicTo(10.16f, 10.93f, 16.03f, 13.56f, 16.48f, 19.02f);
                pathInstancePath.cubicTo(16.19f, 24.12f, 10.8f, 26.53f, 8.87f, 30.95f);
                pathInstancePath.cubicTo(14.62f, 31.03f, 20.37f, 31.03f, 26.12f, 30.94f);
                pathInstancePath.cubicTo(24.2f, 26.52f, 18.8f, 24.11f, 18.52f, 19.01f);
                pathInstancePath.cubicTo(18.99f, 13.55f, 24.84f, 10.93f, 26.73f, 6.01f);
                pathInstancePath.cubicTo(20.58f, 6.0f, 14.42f, 6.0f, 8.27f, 6.01f);
                pathInstancePath.lineTo(8.27f, 6.01f);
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
