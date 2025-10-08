package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_ad_feedback_no_interesting extends c {
    private final int width = 20;
    private final int height = 22;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 20;
        }
        if (i16 == 1) {
            return 22;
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
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -197.0f, 0.0f, 1.0f, -242.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 67.0f, 0.0f, 1.0f, 149.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 118.0f, 0.0f, 1.0f, 85.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray5);
            canvas.concat(matrixInstanceMatrix);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.229161f, 5.6932807f);
            pathInstancePath.lineTo(3.9407613f, 6.4062424f);
            pathInstancePath.cubicTo(3.0101392f, 7.633529f, 3.0913734f, 9.385633f, 4.182215f, 10.510514f);
            pathInstancePath.lineTo(10.002209f, 16.330568f);
            pathInstancePath.lineTo(11.933f, 14.398f);
            pathInstancePath.lineTo(12.641f, 15.105f);
            pathInstancePath.lineTo(10.5915f, 17.155502f);
            pathInstancePath.cubicTo(10.26608f, 17.480955f, 9.738442f, 17.480984f, 9.412989f, 17.155563f);
            pathInstancePath.lineTo(3.475105f, 11.217618f);
            pathInstancePath.cubicTo(1.9951364f, 9.691675f, 1.9130619f, 7.3134685f, 3.229161f, 5.6932807f);
            pathInstancePath.close();
            pathInstancePath.moveTo(3.014214f, 2.65f);
            pathInstancePath.lineTo(4.8436174f, 4.4779353f);
            pathInstancePath.cubicTo(6.3596025f, 3.837565f, 8.1776495f, 4.1350493f, 9.412989f, 5.3703885f);
            pathInstancePath.cubicTo(9.565328f, 5.5227275f, 9.761746f, 5.712194f, 10.002245f, 5.938788f);
            pathInstancePath.cubicTo(10.242743f, 5.712194f, 10.439161f, 5.5227275f, 10.5915f, 5.3703885f);
            pathInstancePath.cubicTo(12.218685f, 3.7432039f, 14.856873f, 3.7432039f, 16.484056f, 5.3703885f);
            pathInstancePath.cubicTo(18.096106f, 6.982437f, 18.111101f, 9.586767f, 16.529043f, 11.217276f);
            pathInstancePath.lineTo(14.055f, 13.69f);
            pathInstancePath.lineTo(16.95415f, 16.589935f);
            pathInstancePath.lineTo(16.247042f, 17.297043f);
            pathInstancePath.lineTo(4.6635995f, 5.7128177f);
            pathInstancePath.cubicTo(4.6632724f, 5.7130446f, 4.6629453f, 5.713272f, 4.6626177f, 5.7134995f);
            pathInstancePath.lineTo(3.947121f, 4.997492f);
            pathInstancePath.lineTo(2.3071072f, 3.357107f);
            pathInstancePath.lineTo(3.014214f, 2.65f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.298611f, 6.077495f);
            pathInstancePath.cubicTo(11.138386f, 6.2377157f, 10.93516f, 6.4337497f, 10.687999f, 6.666621f);
            pathInstancePath.lineTo(10.002245f, 7.3127294f);
            pathInstancePath.lineTo(9.31649f, 6.666621f);
            pathInstancePath.cubicTo(9.069329f, 6.4337497f, 8.866103f, 6.2377157f, 8.705882f, 6.077495f);
            pathInstancePath.cubicTo(7.8722334f, 5.243847f, 6.6894197f, 4.9721713f, 5.6281943f, 5.262469f);
            pathInstancePath.lineTo(13.348f, 12.983f);
            pathInstancePath.lineTo(15.811353f, 10.520913f);
            pathInstancePath.cubicTo(17.014784f, 9.280626f, 17.000736f, 7.301281f, 15.77695f, 6.077495f);
            pathInstancePath.cubicTo(14.54029f, 4.840835f, 12.535267f, 4.840835f, 11.298611f, 6.077495f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(20.0f, 0.0f);
            pathInstancePath2.lineTo(20.0f, 20.0f);
            pathInstancePath2.lineTo(0.0f, 20.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
