package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class pick_envelope_refresh extends c {
    private final int width = 28;
    private final int height = 34;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 28;
        }
        if (i16 == 1) {
            return 34;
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -39.0f, 0.0f, 1.0f, -37.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 33.0f, 0.0f, 1.0f, 34.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.57191f, 29.428091f);
        pathInstancePath.cubicTo(8.159051f, 27.015232f, 6.6666665f, 23.681898f, 6.6666665f, 20.0f);
        pathInstancePath.cubicTo(6.6666665f, 12.636204f, 12.636204f, 6.6666665f, 20.0f, 6.6666665f);
        pathInstancePath.lineTo(20.0f, 8.666667f);
        pathInstancePath.cubicTo(13.740773f, 8.666667f, 8.666667f, 13.740773f, 8.666667f, 20.0f);
        pathInstancePath.cubicTo(8.666667f, 23.048483f, 9.87313f, 25.900885f, 11.986123f, 28.013876f);
        pathInstancePath.moveTo(20.0f, 31.333334f);
        pathInstancePath.cubicTo(26.259228f, 31.333334f, 31.333334f, 26.259228f, 31.333334f, 20.0f);
        pathInstancePath.cubicTo(31.333334f, 16.951517f, 30.12687f, 14.099116f, 28.013876f, 11.986123f);
        pathInstancePath.lineTo(29.428091f, 10.57191f);
        pathInstancePath.cubicTo(31.84095f, 12.984768f, 33.333332f, 16.318102f, 33.333332f, 20.0f);
        pathInstancePath.cubicTo(33.333332f, 27.363796f, 27.363796f, 33.333332f, 20.0f, 33.333332f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, -0.70710677f, -0.70710677f, 36.499157f, -0.70710677f, 0.70710677f, 15.118446f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.714045f, 6.7140455f);
        pathInstancePath2.lineTo(16.714045f, 11.380712f);
        pathInstancePath2.lineTo(14.714046f, 11.380712f);
        pathInstancePath2.lineTo(14.714046f, 6.7140455f);
        pathInstancePath2.lineTo(14.714046f, 5.214045f);
        pathInstancePath2.cubicTo(14.714046f, 4.937903f, 14.937902f, 4.714045f, 15.214046f, 4.714045f);
        pathInstancePath2.lineTo(21.380713f, 4.714045f);
        pathInstancePath2.lineTo(21.380713f, 6.7140455f);
        pathInstancePath2.lineTo(16.714045f, 6.7140455f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 0.70710677f, 0.70710677f, -16.161968f, -0.70710677f, 0.70710677f, 24.876308f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(20.614046f, 30.614046f);
        pathInstancePath3.lineTo(20.614046f, 35.280712f);
        pathInstancePath3.lineTo(18.614046f, 35.280712f);
        pathInstancePath3.lineTo(18.614046f, 30.614046f);
        pathInstancePath3.lineTo(18.614046f, 29.114046f);
        pathInstancePath3.cubicTo(18.614046f, 28.837904f, 18.837904f, 28.614046f, 19.114046f, 28.614046f);
        pathInstancePath3.lineTo(25.280712f, 28.614046f);
        pathInstancePath3.lineTo(25.280712f, 30.614046f);
        pathInstancePath3.lineTo(20.614046f, 30.614046f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
