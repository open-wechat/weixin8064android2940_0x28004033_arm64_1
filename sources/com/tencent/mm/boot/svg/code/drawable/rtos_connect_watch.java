package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class rtos_connect_watch extends c {
    private final int width = 70;
    private final int height = 104;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 70;
        }
        if (i16 == 1) {
            return 104;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -172.0f, 0.0f, 1.0f, -279.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 32.0f, 0.0f, 1.0f, 273.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 117.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(0.8f);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 23.423077f, 0.0f, 1.0f, 6.692308f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 24.629887f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray5);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(55.758347f, 0.0f);
        pathInstancePath.lineTo(51.595768f, 21.134918f);
        pathInstancePath.cubicTo(51.194424f, 23.065136f, 49.318867f, 24.629887f, 47.39626f, 24.629887f);
        pathInstancePath.lineTo(21.746704f, 24.629887f);
        pathInstancePath.cubicTo(19.828724f, 24.629887f, 17.949306f, 23.068823f, 17.547197f, 21.134918f);
        pathInstancePath.lineTo(13.384615f, 0.0f);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(55.758347f, 78.07692f);
        pathInstancePath2.lineTo(51.595768f, 99.13339f);
        pathInstancePath2.cubicTo(51.194424f, 101.05644f, 49.318867f, 102.61539f, 47.39626f, 102.61539f);
        pathInstancePath2.lineTo(21.746704f, 102.61539f);
        pathInstancePath2.cubicTo(19.828724f, 102.61539f, 17.949306f, 101.06012f, 17.547197f, 99.13339f);
        pathInstancePath2.lineTo(13.384615f, 78.07692f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(34.576923f, 17.130772f);
        pathInstancePath3.cubicTo(53.452316f, 17.130772f, 68.753845f, 32.4323f, 68.753845f, 51.307693f);
        pathInstancePath3.cubicTo(68.753845f, 70.18309f, 53.452316f, 85.48462f, 34.576923f, 85.48462f);
        pathInstancePath3.cubicTo(15.70153f, 85.48462f, 0.40000153f, 70.18309f, 0.40000153f, 51.307693f);
        pathInstancePath3.cubicTo(0.40000153f, 32.4323f, 15.70153f, 17.130772f, 34.576923f, 17.130772f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(34.576923f, 26.053846f);
        pathInstancePath4.cubicTo(48.52424f, 26.053846f, 59.830772f, 37.36038f, 59.830772f, 51.307693f);
        pathInstancePath4.cubicTo(59.830772f, 65.255005f, 48.52424f, 76.56154f, 34.576923f, 76.56154f);
        pathInstancePath4.cubicTo(20.629608f, 76.56154f, 9.323076f, 65.255005f, 9.323076f, 51.307693f);
        pathInstancePath4.cubicTo(9.323076f, 37.36038f, 20.629608f, 26.053846f, 34.576923f, 26.053846f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(16777215);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.0f, 0.0f);
        pathInstancePath5.lineTo(116.0f, 0.0f);
        pathInstancePath5.lineTo(116.0f, 116.0f);
        pathInstancePath5.lineTo(0.0f, 116.0f);
        pathInstancePath5.lineTo(0.0f, 0.0f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
