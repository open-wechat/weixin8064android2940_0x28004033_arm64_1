package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_quote_voice extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 0.0f, 58.5f, 0.0f, 1.0f, 4.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -1.0f, 0.0f, 45.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(45.0f, 31.5f);
            pathInstancePath.cubicTo(45.0f, 43.80101f, 39.963615f, 54.937534f, 31.820807f, 62.99901f);
            pathInstancePath.lineTo(27.822594f, 59.043167f);
            pathInstancePath.cubicTo(34.82541f, 51.969753f, 39.15f, 42.23991f, 39.15f, 31.5f);
            pathInstancePath.cubicTo(39.15f, 20.760595f, 34.825813f, 11.031158f, 27.82358f, 3.9578285f);
            pathInstancePath.lineTo(31.819805f, -1.314504E-13f);
            pathInstancePath.cubicTo(39.963203f, 8.061553f, 45.0f, 19.198484f, 45.0f, 31.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(29.25f, 31.5f);
            pathInstancePath.cubicTo(29.25f, 39.49548f, 25.976496f, 46.734077f, 20.683876f, 51.974007f);
            pathInstancePath.lineTo(16.629457f, 47.962723f);
            pathInstancePath.cubicTo(20.815128f, 43.734924f, 23.4f, 37.919327f, 23.4f, 31.5f);
            pathInstancePath.cubicTo(23.4f, 25.081179f, 20.815536f, 19.265991f, 16.630445f, 15.038276f);
            pathInstancePath.lineTo(20.683878f, 11.025995f);
            pathInstancePath.cubicTo(25.976496f, 16.265926f, 29.25f, 23.50452f, 29.25f, 31.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.546944f, 22.050993f);
            pathInstancePath.cubicTo(11.989374f, 24.46938f, 13.5f, 27.810051f, 13.5f, 31.5f);
            pathInstancePath.cubicTo(13.5f, 35.190456f, 11.988961f, 38.531532f, 9.545941f, 40.95f);
            pathInstancePath.lineTo(0.0f, 31.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
