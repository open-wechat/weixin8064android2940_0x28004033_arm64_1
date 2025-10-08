package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class cast_successful extends c {
    private final int width = 20;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 20;
        }
        if (i16 == 1) {
            return 14;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16268960);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -362.0f, 0.0f, 1.0f, -659.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 534.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 104.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 360.0f, 0.0f, 1.0f, 16.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray5);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(6.863961f, 11.617009f);
            pathInstancePath.lineTo(1.5606601f, 6.3137083f);
            pathInstancePath.lineTo(0.5f, 7.3743687f);
            pathInstancePath.lineTo(6.156854f, 13.031223f);
            pathInstancePath.cubicTo(6.5473785f, 13.421747f, 7.1805434f, 13.421747f, 7.571068f, 13.031223f);
            pathInstancePath.lineTo(19.238329f, 1.363961f);
            pathInstancePath.lineTo(19.238329f, 1.363961f);
            pathInstancePath.lineTo(18.17767f, 0.30330086f);
            pathInstancePath.lineTo(6.863961f, 11.617009f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
