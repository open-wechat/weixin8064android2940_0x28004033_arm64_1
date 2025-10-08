package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_grouptool extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(15.652174f, 0.0f);
            pathInstancePath.cubicTo(24.29663f, 0.0f, 31.304348f, 7.007716f, 31.304348f, 15.652174f);
            pathInstancePath.cubicTo(31.304348f, 24.29663f, 24.29663f, 31.304348f, 15.652174f, 31.304348f);
            pathInstancePath.cubicTo(7.007716f, 31.304348f, 0.0f, 24.29663f, 0.0f, 15.652174f);
            pathInstancePath.cubicTo(0.0f, 7.007716f, 7.007716f, 0.0f, 15.652174f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(56.347828f, 0.0f);
            pathInstancePath2.cubicTo(64.99229f, 0.0f, 72.0f, 7.007716f, 72.0f, 15.652174f);
            pathInstancePath2.cubicTo(72.0f, 24.29663f, 64.99229f, 31.304348f, 56.347828f, 31.304348f);
            pathInstancePath2.cubicTo(47.70337f, 31.304348f, 40.695656f, 24.29663f, 40.695656f, 15.652174f);
            pathInstancePath2.cubicTo(40.695656f, 7.007716f, 47.70337f, 0.0f, 56.347828f, 0.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(15.652174f, 40.695656f);
            pathInstancePath3.cubicTo(24.29663f, 40.695656f, 31.304348f, 47.70337f, 31.304348f, 56.347828f);
            pathInstancePath3.cubicTo(31.304348f, 64.99229f, 24.29663f, 72.0f, 15.652174f, 72.0f);
            pathInstancePath3.cubicTo(7.007716f, 72.0f, 0.0f, 64.99229f, 0.0f, 56.347828f);
            pathInstancePath3.cubicTo(0.0f, 47.70337f, 7.007716f, 40.695656f, 15.652174f, 40.695656f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(56.347828f, 40.695656f);
            pathInstancePath4.cubicTo(64.99229f, 40.695656f, 72.0f, 47.70337f, 72.0f, 56.347828f);
            pathInstancePath4.cubicTo(72.0f, 64.99229f, 64.99229f, 72.0f, 56.347828f, 72.0f);
            pathInstancePath4.cubicTo(47.70337f, 72.0f, 40.695656f, 64.99229f, 40.695656f, 56.347828f);
            pathInstancePath4.cubicTo(40.695656f, 47.70337f, 47.70337f, 40.695656f, 56.347828f, 40.695656f);
            pathInstancePath4.close();
            canvas.drawPath(pathInstancePath4, paintInstancePaint7);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
