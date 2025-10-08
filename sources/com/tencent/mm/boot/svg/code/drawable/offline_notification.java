package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class offline_notification extends c {
    private final int width = 33;
    private final int height = 42;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 33;
        }
        if (i16 == 1) {
            return 42;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16036);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 6.123234E-17f, -1.0f, 37.0f, 1.0f, 6.123234E-17f, 4.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(-4.0f, 13.0f);
            pathInstancePath.lineTo(6.0f, 13.0f);
            pathInstancePath.lineTo(17.0f, 5.0f);
            pathInstancePath.lineTo(20.0f, 5.0f);
            pathInstancePath.lineTo(20.0f, 36.0f);
            pathInstancePath.lineTo(17.0f, 36.0f);
            pathInstancePath.lineTo(6.0f, 28.0f);
            pathInstancePath.lineTo(-4.0f, 28.0f);
            pathInstancePath.lineTo(-4.0f, 13.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(27.0f, 19.0f);
            pathInstancePath.lineTo(37.0f, 19.0f);
            pathInstancePath.lineTo(37.0f, 22.0f);
            pathInstancePath.lineTo(27.0f, 22.0f);
            pathInstancePath.lineTo(27.0f, 19.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(27.0f, 12.0f);
            pathInstancePath.lineTo(37.0f, 8.0f);
            pathInstancePath.lineTo(37.0f, 11.0f);
            pathInstancePath.lineTo(27.0f, 15.0f);
            pathInstancePath.lineTo(27.0f, 12.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(37.0f, 29.0f);
            pathInstancePath.lineTo(27.0f, 25.0f);
            pathInstancePath.lineTo(27.0f, 28.0f);
            pathInstancePath.lineTo(37.0f, 32.0f);
            pathInstancePath.lineTo(37.0f, 29.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
