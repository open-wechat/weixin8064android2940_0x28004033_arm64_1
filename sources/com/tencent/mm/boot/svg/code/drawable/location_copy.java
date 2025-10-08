package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class location_copy extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -216.0f, 0.0f, 1.0f, -713.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 216.0f, 0.0f, 1.0f, 713.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(16777215);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.0f, 21.33337f);
        pathInstancePath2.lineTo(16.0f, 21.33337f);
        pathInstancePath2.lineTo(16.0f, 25.33337f);
        pathInstancePath2.cubicTo(16.0f, 26.06967f, 15.40309f, 26.66667f, 14.66669f, 26.66667f);
        pathInstancePath2.lineTo(1.33333f, 26.66667f);
        pathInstancePath2.cubicTo(0.59695f, 26.66667f, 0.0f, 26.06967f, 0.0f, 25.33337f);
        pathInstancePath2.lineTo(0.0f, 6.66666f);
        pathInstancePath2.cubicTo(0.0f, 5.93028f, 0.59695f, 5.33333f, 1.33333f, 5.33333f);
        pathInstancePath2.lineTo(5.33329f, 5.33333f);
        pathInstancePath2.lineTo(5.33329f, 1.33333f);
        pathInstancePath2.cubicTo(5.33329f, 0.59695f, 5.93029f, 4.440892E-16f, 6.66669f, 4.440892E-16f);
        pathInstancePath2.lineTo(20.0f, 4.440892E-16f);
        pathInstancePath2.cubicTo(20.73639f, 4.440892E-16f, 21.33329f, 0.59695f, 21.33329f, 1.33333f);
        pathInstancePath2.lineTo(21.33329f, 19.99997f);
        pathInstancePath2.cubicTo(21.33329f, 20.73637f, 20.73639f, 21.33337f, 20.0f, 21.33337f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(6.93329f, 5.33333f);
        pathInstancePath2.lineTo(14.66669f, 5.33333f);
        pathInstancePath2.cubicTo(15.40309f, 5.33333f, 15.99999f, 5.93028f, 15.99999f, 6.66666f);
        pathInstancePath2.lineTo(15.99999f, 19.73337f);
        pathInstancePath2.lineTo(19.73329f, 19.73337f);
        pathInstancePath2.lineTo(19.73329f, 1.6f);
        pathInstancePath2.lineTo(6.93329f, 1.6f);
        pathInstancePath2.lineTo(6.93329f, 5.33333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(1.6f, 25.06667f);
        pathInstancePath2.lineTo(14.39999f, 25.06667f);
        pathInstancePath2.lineTo(14.39999f, 6.93333f);
        pathInstancePath2.lineTo(1.6f, 6.93333f);
        pathInstancePath2.lineTo(1.6f, 25.06667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
