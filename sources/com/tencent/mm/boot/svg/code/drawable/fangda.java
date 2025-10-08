package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fangda extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-855638017);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 17.0f, 0.0f, 1.0f, 15.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -6.123234E-17f, 1.0f, -23.840988f, 1.0f, 6.123234E-17f, 23.840988f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.25f, 24.75f);
        pathInstancePath.lineTo(15.25f, 39.0f);
        pathInstancePath.lineTo(10.75f, 39.0f);
        pathInstancePath.lineTo(10.75f, 32.43f);
        pathInstancePath.lineTo(4.09099f, 39.090992f);
        pathInstancePath.lineTo(0.90900975f, 35.909008f);
        pathInstancePath.lineTo(7.568f, 29.25f);
        pathInstancePath.lineTo(1.0f, 29.25f);
        pathInstancePath.lineTo(1.0f, 24.75f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 6.123234E-17f, -1.0f, 64.0f, 1.0f, 6.123234E-17f, -0.15901184f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(39.25f, 24.75f);
        pathInstancePath2.lineTo(39.25f, 39.0f);
        pathInstancePath2.lineTo(34.75f, 39.0f);
        pathInstancePath2.lineTo(34.75f, 32.43f);
        pathInstancePath2.lineTo(28.09099f, 39.090992f);
        pathInstancePath2.lineTo(24.90901f, 35.909008f);
        pathInstancePath2.lineTo(31.569f, 29.249f);
        pathInstancePath2.lineTo(25.0f, 29.25f);
        pathInstancePath2.lineTo(25.0f, 24.75f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, -6.123234E-17f, 1.0f, 0.15900993f, -1.0f, -6.123234E-17f, 16.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(15.25f, 0.75f);
        pathInstancePath3.lineTo(15.25f, 15.0f);
        pathInstancePath3.lineTo(10.75f, 15.0f);
        pathInstancePath3.lineTo(10.75f, 8.43f);
        pathInstancePath3.lineTo(4.09099f, 15.09099f);
        pathInstancePath3.lineTo(0.90900975f, 11.90901f);
        pathInstancePath3.lineTo(7.57f, 5.249f);
        pathInstancePath3.lineTo(1.0f, 5.25f);
        pathInstancePath3.lineTo(1.0f, 0.75f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 6.123234E-17f, -1.0f, 40.0f, -1.0f, -6.123234E-17f, 40.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray5);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(39.25f, 0.75f);
        pathInstancePath4.lineTo(39.25f, 15.0f);
        pathInstancePath4.lineTo(34.75f, 15.0f);
        pathInstancePath4.lineTo(34.75f, 8.43f);
        pathInstancePath4.lineTo(28.09099f, 15.09099f);
        pathInstancePath4.lineTo(24.90901f, 11.90901f);
        pathInstancePath4.lineTo(31.569f, 5.25f);
        pathInstancePath4.lineTo(25.0f, 5.25f);
        pathInstancePath4.lineTo(25.0f, 0.75f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
