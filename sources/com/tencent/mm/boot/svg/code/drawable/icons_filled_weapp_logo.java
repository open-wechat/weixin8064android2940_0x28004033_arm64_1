package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_weapp_logo extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(20.0f, 0.0f);
        pathInstancePath2.lineTo(20.0f, 20.0f);
        pathInstancePath2.lineTo(0.0f, 20.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(14.1701f, 10.8256f);
        pathInstancePath3.cubicTo(13.569f, 10.9301f, 12.9583f, 10.561f, 13.2566f, 9.8899f);
        pathInstancePath3.cubicTo(13.4096f, 9.53283f, 13.7549f, 9.25706f, 14.1626f, 9.16649f);
        pathInstancePath3.cubicTo(15.2536f, 8.90316f, 15.9948f, 8.05054f, 15.9948f, 7.05931f);
        pathInstancePath3.cubicTo(15.9948f, 5.85758f, 14.8474f, 4.87827f, 13.4144f, 4.87827f);
        pathInstancePath3.cubicTo(11.9813f, 4.87827f, 10.834f, 5.85758f, 10.834f, 7.05931f);
        pathInstancePath3.lineTo(10.834f, 13.0497f);
        pathInstancePath3.cubicTo(10.834f, 15.1597f, 8.94809f, 16.8591f, 6.62524f, 16.8591f);
        pathInstancePath3.cubicTo(4.30239f, 16.8591f, 2.4165f, 15.1597f, 2.4165f, 13.0497f);
        pathInstancePath3.cubicTo(2.4165f, 11.1997f, 3.87679f, 9.62049f, 5.86645f, 9.32023f);
        pathInstancePath3.cubicTo(6.30637f, 9.25384f, 6.80042f, 9.45149f, 6.80042f, 9.9744f);
        pathInstancePath3.cubicTo(6.80189f, 10.4796f, 6.28588f, 10.8703f, 5.83705f, 10.9825f);
        pathInstancePath3.cubicTo(4.754f, 11.2439f, 4.0049f, 12.0913f, 4.0049f, 13.0497f);
        pathInstancePath3.cubicTo(4.0049f, 14.2515f, 5.15224f, 15.2308f, 6.5853f, 15.2308f);
        pathInstancePath3.cubicTo(8.01836f, 15.2308f, 9.16571f, 14.2515f, 9.16571f, 13.0497f);
        pathInstancePath3.lineTo(9.16571f, 7.05931f);
        pathInstancePath3.cubicTo(9.16571f, 4.94938f, 11.0516f, 3.24994f, 13.3744f, 3.24994f);
        pathInstancePath3.cubicTo(15.6973f, 3.24994f, 17.5832f, 4.94938f, 17.5832f, 7.05931f);
        pathInstancePath3.cubicTo(17.5832f, 8.9192f, 16.1572f, 10.48f, 14.1701f, 10.8256f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
