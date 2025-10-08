package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class apply_credit_card extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -160.0f, 0.0f, 1.0f, -984.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 160.0f, 0.0f, 1.0f, 984.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15658735);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(17.50683f, 3.3333333f);
        pathInstancePath.cubicTo(17.963295f, 3.3333333f, 18.333334f, 3.703859f, 18.333334f, 4.167393f);
        pathInstancePath.lineTo(18.333334f, 15.832607f);
        pathInstancePath.cubicTo(18.333334f, 16.293245f, 17.953913f, 16.666666f, 17.50683f, 16.666666f);
        pathInstancePath.lineTo(2.4931693f, 16.666666f);
        pathInstancePath.cubicTo(2.0367045f, 16.666666f, 1.6666666f, 16.29614f, 1.6666666f, 15.832607f);
        pathInstancePath.lineTo(1.6666666f, 4.167393f);
        pathInstancePath.cubicTo(1.6666666f, 3.7067547f, 2.046088f, 3.3333333f, 2.4931693f, 3.3333333f);
        pathInstancePath.lineTo(17.50683f, 3.3333333f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.333334f, 4.3333335f);
        pathInstancePath.lineTo(2.6666667f, 4.3333335f);
        pathInstancePath.lineTo(2.6666667f, 15.666667f);
        pathInstancePath.lineTo(17.333334f, 15.666667f);
        pathInstancePath.lineTo(17.333334f, 4.3333335f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.6666665f, 10.0f);
        pathInstancePath.cubicTo(7.126904f, 10.0f, 7.5f, 10.373096f, 7.5f, 10.833333f);
        pathInstancePath.lineTo(7.5f, 12.5f);
        pathInstancePath.cubicTo(7.5f, 12.9602375f, 7.126904f, 13.333333f, 6.6666665f, 13.333333f);
        pathInstancePath.lineTo(5.0f, 13.333333f);
        pathInstancePath.cubicTo(4.5397625f, 13.333333f, 4.1666665f, 12.9602375f, 4.1666665f, 12.5f);
        pathInstancePath.lineTo(4.1666665f, 10.833333f);
        pathInstancePath.cubicTo(4.1666665f, 10.373096f, 4.5397625f, 10.0f, 5.0f, 10.0f);
        pathInstancePath.lineTo(6.6666665f, 10.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.5f, 11.0f);
        pathInstancePath.lineTo(5.1666665f, 11.0f);
        pathInstancePath.lineTo(5.1666665f, 12.333333f);
        pathInstancePath.lineTo(6.5f, 12.333333f);
        pathInstancePath.lineTo(6.5f, 11.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.833333f, 6.6666665f);
        pathInstancePath.lineTo(15.833333f, 7.6666665f);
        pathInstancePath.lineTo(4.1666665f, 7.6666665f);
        pathInstancePath.lineTo(4.1666665f, 6.6666665f);
        pathInstancePath.lineTo(15.833333f, 6.6666665f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-2565928);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(20.0f, 0.0f);
        pathInstancePath2.lineTo(20.0f, 20.0f);
        pathInstancePath2.lineTo(0.0f, 20.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint6, looper));
        canvas.restore();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-2565928);
        paintInstancePaint8.setColor(-6842473);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 0.0f);
        pathInstancePath3.lineTo(20.0f, 0.0f);
        pathInstancePath3.lineTo(20.0f, 20.0f);
        pathInstancePath3.lineTo(0.0f, 20.0f);
        pathInstancePath3.lineTo(0.0f, 0.0f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 0, 31);
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint7, looper);
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint8, looper);
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.drawPath(pathInstancePath3, paintInstancePaint10);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
