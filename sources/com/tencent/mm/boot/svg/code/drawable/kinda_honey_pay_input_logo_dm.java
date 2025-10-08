package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_honey_pay_input_logo_dm extends c {
    private final int width = 112;
    private final int height = 102;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 112;
        }
        if (i16 == 1) {
            return 102;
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
        paintInstancePaint4.setColor(-3637969);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.89879405f, -0.43837115f, 28.1632f, 0.43837115f, 0.89879405f, -19.495651f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(29.793938f, 16.856665f);
        pathInstancePath.lineTo(98.79637f, 41.881905f);
        pathInstancePath.cubicTo(100.528595f, 42.510136f, 101.42174f, 44.418655f, 100.79126f, 46.144703f);
        pathInstancePath.lineTo(87.09226f, 83.648125f);
        pathInstancePath.cubicTo(86.461784f, 85.374176f, 84.54643f, 86.26413f, 82.8142f, 85.6359f);
        pathInstancePath.lineTo(13.811771f, 60.61066f);
        pathInstancePath.cubicTo(12.079545f, 59.982433f, 11.186401f, 58.073914f, 11.81688f, 56.347866f);
        pathInstancePath.lineTo(25.515879f, 18.84444f);
        pathInstancePath.cubicTo(26.146358f, 17.118393f, 28.06171f, 16.228436f, 29.793938f, 16.856665f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 108, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-3637969);
        paintInstancePaint6.setStrokeWidth(3.0f);
        paintInstancePaint6.setStrokeCap(Paint.Cap.ROUND);
        paintInstancePaint6.setStrokeJoin(Paint.Join.MITER);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.9975641f, 0.06975647f, -3.1715105f, -0.06975647f, 0.9975641f, 4.4762454f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(67.294525f, 19.50847f);
        pathInstancePath2.cubicTo(72.62902f, 16.715134f, 78.33086f, 15.109462f, 84.400024f, 14.691455f);
        pathInstancePath2.cubicTo(93.764915f, 14.630166f, 101.19274f, 17.516296f, 104.61384f, 23.42067f);
        pathInstancePath2.cubicTo(111.76379f, 35.760567f, 98.705086f, 56.61107f, 75.44642f, 69.99156f);
        pathInstancePath2.cubicTo(52.187748f, 83.37206f, 27.536694f, 84.21563f, 20.386744f, 71.87573f);
        pathInstancePath2.cubicTo(19.534513f, 70.40489f, 18.96939f, 68.81314f, 18.674427f, 67.12753f);
        pathInstancePath2.cubicTo(18.217703f, 63.51224f, 18.431046f, 60.472187f, 19.314455f, 58.00737f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
