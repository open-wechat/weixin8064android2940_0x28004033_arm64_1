package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_filled_loading_fail extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -167.0f, 0.0f, 1.0f, -370.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 128.0f, 0.0f, 1.0f, 346.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 39.0f, 0.0f, 1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 16.036478f);
        pathInstancePath.lineTo(37.1022f, 0.13443516f);
        pathInstancePath.cubicTo(37.29843f, -0.048027184f, 37.612587f, -0.040865954f, 37.798798f, 0.14534536f);
        pathInstancePath.lineTo(39.854656f, 2.201203f);
        pathInstancePath.cubicTo(40.043144f, 2.389691f, 40.049908f, 2.699546f, 39.865566f, 2.897802f);
        pathInstancePath.lineTo(23.963522f, 20.0f);
        pathInstancePath.lineTo(39.865566f, 37.1022f);
        pathInstancePath.cubicTo(40.048027f, 37.29843f, 40.040867f, 37.612587f, 39.854656f, 37.798798f);
        pathInstancePath.lineTo(37.798798f, 39.854656f);
        pathInstancePath.cubicTo(37.61031f, 40.043144f, 37.300453f, 40.049908f, 37.1022f, 39.865566f);
        pathInstancePath.lineTo(20.0f, 23.963522f);
        pathInstancePath.lineTo(2.897802f, 39.865566f);
        pathInstancePath.cubicTo(2.701569f, 40.048027f, 2.3874145f, 40.040867f, 2.201203f, 39.854656f);
        pathInstancePath.lineTo(0.14534536f, 37.798798f);
        pathInstancePath.cubicTo(-0.04314252f, 37.61031f, -0.049908195f, 37.300453f, 0.13443516f, 37.1022f);
        pathInstancePath.lineTo(16.036478f, 20.0f);
        pathInstancePath.lineTo(0.13443516f, 2.897802f);
        pathInstancePath.cubicTo(-0.048027184f, 2.701569f, -0.040865954f, 2.3874145f, 0.14534536f, 2.201203f);
        pathInstancePath.lineTo(2.201203f, 0.14534536f);
        pathInstancePath.cubicTo(2.389691f, -0.04314252f, 2.699546f, -0.049908195f, 2.897802f, 0.13443516f);
        pathInstancePath.lineTo(20.0f, 16.036478f);
        pathInstancePath.lineTo(20.0f, 16.036478f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
