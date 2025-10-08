package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_arrow_down_grey extends c {
    private final int width = 12;
    private final int height = 8;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 12;
        }
        if (i16 == 1) {
            return 8;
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
            paintInstancePaint3.setColor(Integer.MIN_VALUE);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 6.123234E-17f, -1.0f, 9.74822f, 1.0f, 6.123234E-17f, -1.93222f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.07022f, 8.492f);
            pathInstancePath.lineTo(3.31422f, 7.736f);
            pathInstancePath.lineTo(7.15422f, 3.908f);
            pathInstancePath.lineTo(3.31422f, 0.08f);
            pathInstancePath.lineTo(4.07022f, -0.676f);
            pathInstancePath.lineTo(8.15022f, 3.404f);
            pathInstancePath.cubicTo(8.29422f, 3.548f, 8.36622f, 3.72f, 8.36622f, 3.92f);
            pathInstancePath.cubicTo(8.36622f, 4.112f, 8.29422f, 4.272f, 8.15022f, 4.4f);
            pathInstancePath.lineTo(4.07022f, 8.492f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
