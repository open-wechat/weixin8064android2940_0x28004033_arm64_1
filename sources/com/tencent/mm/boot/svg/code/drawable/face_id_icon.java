package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class face_id_icon extends c {
    private final int width = 70;
    private final int height = 70;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 70;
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
        canvas.saveLayerAlpha(null, 172, 31);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -145.0f, 0.0f, 1.0f, -231.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 144.0f, 0.0f, 1.0f, 230.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-5526613);
        paintInstancePaint4.setStrokeWidth(3.6f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.ROUND);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.0f, 27.0f);
        pathInstancePath.lineTo(33.0f, 36.0f);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-5526613);
        paintInstancePaint5.setStrokeWidth(3.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.ROUND);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 42.0f);
        pathInstancePath2.cubicTo(26.185297f, 43.986816f, 29.185297f, 44.980225f, 33.0f, 44.980225f);
        pathInstancePath2.cubicTo(36.8147f, 44.980225f, 39.8147f, 43.986816f, 42.0f, 42.0f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-5526613);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(21.0f, 21.0f);
        pathInstancePath3.cubicTo(22.656855f, 21.0f, 24.0f, 22.343145f, 24.0f, 24.0f);
        pathInstancePath3.cubicTo(24.0f, 25.656855f, 22.656855f, 27.0f, 21.0f, 27.0f);
        pathInstancePath3.cubicTo(19.343145f, 27.0f, 18.0f, 25.656855f, 18.0f, 24.0f);
        pathInstancePath3.cubicTo(18.0f, 22.343145f, 19.343145f, 21.0f, 21.0f, 21.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-5526613);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(45.0f, 21.0f);
        pathInstancePath4.cubicTo(46.656853f, 21.0f, 48.0f, 22.343145f, 48.0f, 24.0f);
        pathInstancePath4.cubicTo(48.0f, 25.656855f, 46.656853f, 27.0f, 45.0f, 27.0f);
        pathInstancePath4.cubicTo(43.343147f, 27.0f, 42.0f, 25.656855f, 42.0f, 24.0f);
        pathInstancePath4.cubicTo(42.0f, 22.343145f, 43.343147f, 21.0f, 45.0f, 21.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint8.setColor(-5526613);
        paintInstancePaint8.setStrokeWidth(3.6f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.ROUND);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.0f, 18.0f);
        pathInstancePath5.lineTo(0.0f, 9.0f);
        pathInstancePath5.cubicTo(-6.661338E-16f, 4.029437f, 4.029437f, 6.661338E-16f, 9.0f, 0.0f);
        pathInstancePath5.cubicTo(13.0476885f, 0.0f, 15.976155f, 0.0f, 18.0f, 0.0f);
        pathInstancePath5.moveTo(48.0f, 0.0f);
        pathInstancePath5.cubicTo(49.891644f, 0.0f, 52.935345f, 0.0f, 57.0f, 0.0f);
        pathInstancePath5.cubicTo(61.970562f, -9.992007E-16f, 66.0f, 4.029437f, 66.0f, 9.0f);
        pathInstancePath5.cubicTo(66.0f, 13.024577f, 66.0f, 15.987712f, 66.0f, 18.0f);
        pathInstancePath5.moveTo(66.0f, 48.0f);
        pathInstancePath5.cubicTo(66.0f, 49.88775f, 66.0f, 52.944878f, 66.0f, 57.0f);
        pathInstancePath5.cubicTo(66.0f, 61.970562f, 61.970562f, 66.0f, 57.0f, 66.0f);
        pathInstancePath5.cubicTo(52.98454f, 66.0f, 50.007732f, 66.0f, 48.0f, 66.0f);
        pathInstancePath5.moveTo(18.0f, 66.0f);
        pathInstancePath5.cubicTo(16.081131f, 66.0f, 13.127518f, 66.0f, 9.0f, 66.0f);
        pathInstancePath5.cubicTo(4.029437f, 66.0f, 6.661338E-16f, 61.970562f, 0.0f, 57.0f);
        pathInstancePath5.lineTo(0.0f, 48.0f);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
