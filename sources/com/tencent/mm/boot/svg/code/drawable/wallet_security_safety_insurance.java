package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_security_safety_insurance extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.666667f, 0.0f, 1.0f, 0.666667f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-352965);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.133333f, 25.066668f);
        pathInstancePath.cubicTo(11.458817f, 25.066668f, 12.533333f, 23.99215f, 12.533333f, 22.666666f);
        pathInstancePath.lineTo(12.533f, 18.666f);
        pathInstancePath.lineTo(1.3333334f, 18.666666f);
        pathInstancePath.cubicTo(0.5969537f, 18.666666f, 0.0f, 18.069714f, 0.0f, 17.333334f);
        pathInstancePath.lineTo(0.0f, 14.666667f);
        pathInstancePath.cubicTo(0.0f, 7.5714493f, 5.542025f, 1.7706409f, 12.533382f, 1.3569347f);
        pathInstancePath.lineTo(12.533333f, 0.0f);
        pathInstancePath.lineTo(14.133333f, 0.0f);
        pathInstancePath.lineTo(14.133875f, 1.3569697f);
        pathInstancePath.cubicTo(21.124954f, 1.7709676f, 26.666666f, 7.571649f, 26.666666f, 14.666667f);
        pathInstancePath.lineTo(26.666666f, 17.333334f);
        pathInstancePath.cubicTo(26.666666f, 18.069714f, 26.069714f, 18.666666f, 25.333334f, 18.666666f);
        pathInstancePath.lineTo(14.133f, 18.666f);
        pathInstancePath.lineTo(14.133333f, 22.666666f);
        pathInstancePath.cubicTo(14.133333f, 24.808863f, 12.449365f, 26.557745f, 10.3329735f, 26.661772f);
        pathInstancePath.lineTo(10.133333f, 26.666666f);
        pathInstancePath.lineTo(10.133333f, 26.666666f);
        pathInstancePath.cubicTo(7.9241943f, 26.666666f, 6.133333f, 24.875805f, 6.133333f, 22.666666f);
        pathInstancePath.lineTo(7.733333f, 22.666666f);
        pathInstancePath.cubicTo(7.733333f, 23.99215f, 8.80785f, 25.066668f, 10.133333f, 25.066668f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.333333f, 2.9333334f);
        pathInstancePath.cubicTo(6.8531923f, 2.9333334f, 1.6f, 8.186525f, 1.6f, 14.666667f);
        pathInstancePath.lineTo(1.6f, 17.066668f);
        pathInstancePath.lineTo(25.066668f, 17.066668f);
        pathInstancePath.lineTo(25.066668f, 14.666667f);
        pathInstancePath.cubicTo(25.066668f, 8.186525f, 19.813475f, 2.9333334f, 13.333333f, 2.9333334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.666666f, 7.0666666f);
        pathInstancePath.lineTo(19.756598f, 8.238011f);
        pathInstancePath.lineTo(12.591957f, 14.904678f);
        pathInstancePath.cubicTo(12.284842f, 15.190449f, 11.809142f, 15.190449f, 11.502026f, 14.904678f);
        pathInstancePath.lineTo(8.0f, 11.646059f);
        pathInstancePath.lineTo(9.0899315f, 10.474713f);
        pathInstancePath.lineTo(12.046991f, 13.226245f);
        pathInstancePath.lineTo(18.666666f, 7.0666666f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(32.0f, 0.0f);
        pathInstancePath2.lineTo(32.0f, 32.0f);
        pathInstancePath2.lineTo(0.0f, 32.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        c.done(looper);
        return 0;
    }
}
