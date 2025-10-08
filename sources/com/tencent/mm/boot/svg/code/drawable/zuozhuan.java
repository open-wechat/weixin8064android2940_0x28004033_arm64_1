package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class zuozhuan extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-855638017);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 18.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -1.0f, 0.0f, 44.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(35.96871f, 3.6252928f);
                pathInstancePath.cubicTo(43.908043f, 9.608009f, 45.49418f, 20.894049f, 39.51146f, 28.833387f);
                pathInstancePath.cubicTo(33.595215f, 36.68451f, 22.49285f, 38.322857f, 14.569242f, 32.572792f);
                pathInstancePath.lineTo(14.3033695f, 32.37617f);
                pathInstancePath.lineTo(17.91426f, 27.584358f);
                pathInstancePath.cubicTo(23.207146f, 31.572834f, 30.731163f, 30.515392f, 34.719646f, 25.222498f);
                pathInstancePath.cubicTo(38.70813f, 19.929602f, 37.650707f, 12.405581f, 32.35782f, 8.417106f);
                pathInstancePath.cubicTo(27.06493f, 4.4286265f, 19.540894f, 5.486061f, 15.520621f, 10.820387f);
                pathInstancePath.cubicTo(14.559699f, 12.050423f, 13.854734f, 13.4099655f, 13.406418f, 14.915149f);
                pathInstancePath.lineTo(20.786894f, 15.609411f);
                pathInstancePath.lineTo(9.16957f, 26.340914f);
                pathInstancePath.lineTo(0.29198435f, 13.682716f);
                pathInstancePath.lineTo(7.3525424f, 14.3464985f);
                pathInstancePath.cubicTo(7.9301133f, 11.843923f, 8.976221f, 9.561095f, 10.486247f, 7.52814f);
                pathInstancePath.lineTo(10.760601f, 7.1680617f);
                pathInstancePath.cubicTo(16.74332f, -0.77127427f, 28.029375f, -2.357426f, 35.96871f, 3.6252928f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
