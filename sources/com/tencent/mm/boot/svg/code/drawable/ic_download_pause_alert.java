package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_download_pause_alert extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -148.0f, 0.0f, 1.0f, -486.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 446.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, -1.0f, -1.2246469E-16f, 212.0f, 1.2246469E-16f, -1.0f, 104.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(64.0f, 0.0f);
        pathInstancePath.lineTo(64.0f, 64.0f);
        pathInstancePath.lineTo(0.0f, 64.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, -1.0f, 0.0f, 56.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(419430400);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 0.0f);
        pathInstancePath2.cubicTo(37.254833f, 0.0f, 48.0f, 10.745166f, 48.0f, 24.0f);
        pathInstancePath2.cubicTo(48.0f, 37.254833f, 37.254833f, 48.0f, 24.0f, 48.0f);
        pathInstancePath2.cubicTo(10.745166f, 48.0f, 0.0f, 37.254833f, 0.0f, 24.0f);
        pathInstancePath2.cubicTo(0.0f, 10.745166f, 10.745166f, 0.0f, 24.0f, 0.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.0f, 4.0f);
        pathInstancePath2.cubicTo(12.954305f, 4.0f, 4.0f, 12.954305f, 4.0f, 24.0f);
        pathInstancePath2.cubicTo(4.0f, 35.045696f, 12.954305f, 44.0f, 24.0f, 44.0f);
        pathInstancePath2.cubicTo(35.045696f, 44.0f, 44.0f, 35.045696f, 44.0f, 24.0f);
        pathInstancePath2.cubicTo(44.0f, 12.954305f, 35.045696f, 4.0f, 24.0f, 4.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(Integer.MIN_VALUE);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(46.0f, 22.0f);
        pathInstancePath3.cubicTo(47.10457f, 22.0f, 48.0f, 22.89543f, 48.0f, 24.0f);
        pathInstancePath3.lineTo(48.0f, 24.0f);
        pathInstancePath3.lineTo(48.0f, 24.0f);
        pathInstancePath3.cubicTo(48.0f, 37.2217f, 37.308495f, 47.94626f, 24.099363f, 47.999798f);
        pathInstancePath3.lineTo(24.025f, 47.999f);
        pathInstancePath3.lineTo(24.0f, 48.0f);
        pathInstancePath3.cubicTo(22.945639f, 48.0f, 22.081835f, 47.184124f, 22.005486f, 46.14926f);
        pathInstancePath3.lineTo(22.0f, 46.0f);
        pathInstancePath3.cubicTo(22.0f, 44.89543f, 22.89543f, 44.0f, 24.0f, 44.0f);
        pathInstancePath3.lineTo(24.0f, 44.0f);
        pathInstancePath3.cubicTo(35.045696f, 44.0f, 44.0f, 35.045696f, 44.0f, 24.0f);
        pathInstancePath3.lineTo(44.0f, 23.999f);
        pathInstancePath3.lineTo(44.005486f, 23.850739f);
        pathInstancePath3.cubicTo(44.078197f, 22.865156f, 44.865158f, 22.0782f, 45.85074f, 22.005486f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(Integer.MIN_VALUE);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(28.0f, 24.0f);
        pathInstancePath4.lineTo(28.0f, 40.0f);
        pathInstancePath4.lineTo(24.0f, 40.0f);
        pathInstancePath4.lineTo(24.0f, 24.0f);
        pathInstancePath4.lineTo(28.0f, 24.0f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(40.0f, 24.0f);
        pathInstancePath4.lineTo(40.0f, 40.0f);
        pathInstancePath4.lineTo(36.0f, 40.0f);
        pathInstancePath4.lineTo(36.0f, 24.0f);
        pathInstancePath4.lineTo(40.0f, 24.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
