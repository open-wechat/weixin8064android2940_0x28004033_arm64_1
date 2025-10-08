package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class honey_pay_watermask extends c {
    private final int width = 121;
    private final int height = 111;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 121;
        }
        if (i16 == 1) {
            return 111;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1203649);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.89879405f, -0.43837115f, 30.552965f, 0.43837115f, 0.89879405f, -20.803411f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(31.45411f, 18.344019f);
        pathInstancePath.lineTo(106.61748f, 45.577366f);
        pathInstancePath.cubicTo(108.504364f, 46.26103f, 109.47725f, 48.337948f, 108.79048f, 50.216293f);
        pathInstancePath.lineTo(93.868355f, 91.02885f);
        pathInstancePath.cubicTo(93.18159f, 92.90719f, 91.09522f, 93.87567f, 89.20833f, 93.19201f);
        pathInstancePath.lineTo(14.044966f, 65.958664f);
        pathInstancePath.cubicTo(12.158075f, 65.275f, 11.185187f, 63.198082f, 11.871959f, 61.319736f);
        pathInstancePath.lineTo(26.794083f, 20.507185f);
        pathInstancePath.cubicTo(27.480854f, 18.62884f, 29.56722f, 17.660357f, 31.45411f, 18.344019f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 108, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-1203649);
        paintInstancePaint6.setStrokeWidth(2.216448f);
        paintInstancePaint6.setStrokeCap(Paint.Cap.ROUND);
        paintInstancePaint6.setStrokeJoin(Paint.Join.MITER);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.9975641f, 0.06975647f, -3.4536302f, -0.06975647f, 0.9975641f, 4.806033f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(72.30296f, 21.229805f);
        pathInstancePath2.cubicTo(78.113754f, 18.189999f, 84.32468f, 16.44265f, 90.93574f, 15.98776f);
        pathInstancePath2.cubicTo(101.13679f, 15.921063f, 109.227806f, 19.061852f, 112.95436f, 25.4872f);
        pathInstancePath2.cubicTo(120.7427f, 38.915913f, 106.51804f, 61.60616f, 81.18271f, 76.16729f);
        pathInstancePath2.cubicTo(55.84737f, 90.72842f, 28.995327f, 91.64642f, 21.20699f, 78.21771f);
        pathInstancePath2.cubicTo(20.278666f, 76.61709f, 19.663086f, 74.88489f, 19.341787f, 73.05055f);
        pathInstancePath2.cubicTo(18.844284f, 69.116264f, 19.076675f, 65.80797f, 20.03896f, 63.125668f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
