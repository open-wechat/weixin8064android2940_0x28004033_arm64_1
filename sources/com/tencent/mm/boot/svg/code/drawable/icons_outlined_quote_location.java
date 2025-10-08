package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_quote_location extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(5.0625f);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.6875f, 0.0f, 1.0f, 3.9375f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(25.3125f, 2.53125f);
            pathInstancePath.cubicTo(31.605444f, 2.53125f, 37.303436f, 5.0624957f, 41.427666f, 9.1574335f);
            pathInstancePath.cubicTo(45.545345f, 13.245865f, 48.09375f, 18.893545f, 48.09375f, 25.132717f);
            pathInstancePath.cubicTo(48.09375f, 43.167248f, 26.02464f, 61.312508f, 26.02464f, 61.312508f);
            pathInstancePath.cubicTo(25.772068f, 61.53961f, 25.541258f, 61.596313f, 25.320568f, 61.59681f);
            pathInstancePath.cubicTo(25.09186f, 61.59732f, 24.853292f, 61.537315f, 24.675802f, 61.378483f);
            pathInstancePath.cubicTo(24.611698f, 61.32302f, 2.53125f, 43.167595f, 2.53125f, 25.132717f);
            pathInstancePath.cubicTo(2.53125f, 18.893545f, 5.079656f, 13.245865f, 9.197333f, 9.1574335f);
            pathInstancePath.cubicTo(13.321564f, 5.0624957f, 19.019556f, 2.53125f, 25.3125f, 2.53125f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(25.3125f, 16.03125f);
            pathInstancePath2.cubicTo(30.438393f, 16.03125f, 34.59375f, 20.186607f, 34.59375f, 25.3125f);
            pathInstancePath2.cubicTo(34.59375f, 30.438393f, 30.438393f, 34.59375f, 25.3125f, 34.59375f);
            pathInstancePath2.cubicTo(20.186607f, 34.59375f, 16.03125f, 30.438393f, 16.03125f, 25.3125f);
            pathInstancePath2.cubicTo(16.03125f, 20.186607f, 20.186607f, 16.03125f, 25.3125f, 16.03125f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
