package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class top_story_fullscreen extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-1);
            paintInstancePaint4.setStrokeWidth(1.3f);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.0198066E-14f, 5.8581343f);
            pathInstancePath.lineTo(3.0142555E-14f, 0.37615737f);
            pathInstancePath.cubicTo(3.0122264E-14f, 0.21047194f, 0.13431458f, 0.07615736f, 0.3f, 0.07615736f);
            pathInstancePath.lineTo(6.0260386f, 0.07615736f);
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(3.0198066E-14f, 10.096506f);
            pathInstancePath2.lineTo(3.0142555E-14f, 15.578483f);
            pathInstancePath2.cubicTo(3.06779E-14f, 15.744168f, 0.13431458f, 15.878483f, 0.3f, 15.878483f);
            pathInstancePath2.lineTo(6.0260386f, 15.878483f);
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(15.876585f, 9.997669f);
            pathInstancePath3.lineTo(15.876585f, 15.6773205f);
            pathInstancePath3.cubicTo(15.876585f, 15.843005f, 15.74227f, 15.977321f, 15.576586f, 15.977321f);
            pathInstancePath3.lineTo(9.850547f, 15.977321f);
            canvas.drawPath(pathInstancePath3, paintInstancePaint7);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(15.876585f, 5.9344497f);
            pathInstancePath4.lineTo(15.876585f, 0.3f);
            pathInstancePath4.cubicTo(15.876585f, 0.13431458f, 15.74227f, 7.796637E-15f, 15.576586f, 7.827072E-15f);
            pathInstancePath4.lineTo(9.916438f, 7.1054274E-15f);
            canvas.drawPath(pathInstancePath4, paintInstancePaint8);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
