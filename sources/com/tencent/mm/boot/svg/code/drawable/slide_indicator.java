package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class slide_indicator extends c {
    private final int width = 27;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 27;
        }
        if (i16 == 1) {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 2.6666667f, 0.0f, 0.16666667f, 0.0f, 2.6666667f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.74175f, 3.97746f);
        pathInstancePath.lineTo(2.2998f, 3.53552f);
        pathInstancePath.lineTo(4.70768f, 1.12765f);
        pathInstancePath.cubicTo(4.87023f, 0.965095f, 5.13234f, 0.963653f, 5.29633f, 1.12765f);
        pathInstancePath.lineTo(7.70421f, 3.53552f);
        pathInstancePath.lineTo(7.26226f, 3.97746f);
        pathInstancePath.lineTo(5.00201f, 1.7172f);
        pathInstancePath.lineTo(2.74175f, 3.97746f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(2.74175f, 8.02254f);
        pathInstancePath2.lineTo(2.2998f, 8.46448f);
        pathInstancePath2.lineTo(4.70768f, 10.8724f);
        pathInstancePath2.cubicTo(4.87023f, 11.0349f, 5.13234f, 11.0363f, 5.29633f, 10.8724f);
        pathInstancePath2.lineTo(7.70421f, 8.46448f);
        pathInstancePath2.lineTo(7.26226f, 8.02254f);
        pathInstancePath2.lineTo(5.00201f, 10.2828f);
        pathInstancePath2.lineTo(2.74175f, 8.02254f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
