package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class wecoin_product_list_icons extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.5f, 0.8660254f, 0.7303667f, -0.8660254f, 0.5f, 13.685536f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.801277f, 0.0f, 1.0f, 0.787784f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-7746194);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(6.798704f, 0.0015978813f);
            pathInstancePath.cubicTo(10.554192f, 0.0015978813f, 13.598616f, 2.4758546f, 13.598616f, 5.528005f);
            pathInstancePath.cubicTo(13.598616f, 8.580155f, 10.554192f, 11.054413f, 6.798704f, 11.054413f);
            pathInstancePath.cubicTo(3.0432167f, 11.054413f, -0.0012068748f, 8.580155f, -0.0012068748f, 5.528005f);
            pathInstancePath.cubicTo(-0.0012068748f, 2.4758546f, 3.0432167f, 0.0015978813f, 6.798704f, 0.0015978813f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-2130706433);
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 0.95105654f, -0.309017f, 1.4288014f, 0.309017f, 0.95105654f, -2.972626f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(10.098612f, 2.0242364f);
            pathInstancePath2.cubicTo(10.834071f, 2.0242364f, 11.430279f, 2.4719517f, 11.430279f, 3.0242364f);
            pathInstancePath2.cubicTo(11.430279f, 3.5765212f, 10.834071f, 4.0242367f, 10.098612f, 4.0242367f);
            pathInstancePath2.cubicTo(9.3631525f, 4.0242367f, 8.766945f, 3.5765212f, 8.766945f, 3.0242364f);
            pathInstancePath2.cubicTo(8.766945f, 2.4719517f, 9.3631525f, 2.0242364f, 10.098612f, 2.0242364f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
