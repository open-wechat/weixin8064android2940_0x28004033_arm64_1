package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_lottery_cheers_left_new extends c {
    private final int width = 30;
    private final int height = 87;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 30;
        }
        if (i16 == 1) {
            return 87;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -114.0f, 0.0f, 1.0f, -203.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 114.0f, 0.0f, 1.0f, 205.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-5642283);
        paintInstancePaint4.setStrokeWidth(3.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(23.76f, 76.93109f);
        pathInstancePath.cubicTo(25.35058f, 76.93109f, 26.64f, 78.220505f, 26.64f, 79.81109f);
        pathInstancePath.cubicTo(26.64f, 81.40167f, 25.35058f, 82.691086f, 23.76f, 82.691086f);
        pathInstancePath.cubicTo(22.16942f, 82.691086f, 20.880001f, 81.40167f, 20.880001f, 79.81109f);
        pathInstancePath.cubicTo(20.880001f, 78.220505f, 22.16942f, 76.93109f, 23.76f, 76.93109f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-9745153);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, -1.8369701E-16f, -1.0f, 60.65109f, 1.0f, -1.8369701E-16f, 43.37109f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.48f, 43.37109f);
        pathInstancePath2.lineTo(10.8f, 43.37109f);
        pathInstancePath2.lineTo(10.8f, 60.651093f);
        pathInstancePath2.lineTo(6.48f, 60.651093f);
        pathInstancePath2.lineTo(6.48f, 43.37109f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-40093);
        paintInstancePaint6.setStrokeWidth(4.0f);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, -0.8660254f, 0.5f, 25.26622f, -0.5f, -0.8660254f, 24.832241f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(3.96f, 11.937564f);
        pathInstancePath3.lineTo(6.808884f, 8.895679f);
        pathInstancePath3.cubicTo(8.368317f, 7.230602f, 10.982299f, 7.1449594f, 12.647377f, 8.704392f);
        pathInstancePath3.cubicTo(12.757472f, 8.807502f, 12.8618355f, 8.916564f, 12.96f, 9.031089f);
        pathInstancePath3.cubicTo(14.38016f, 10.687943f, 16.874575f, 10.879821f, 18.53143f, 9.459661f);
        pathInstancePath3.cubicTo(18.685047f, 9.327987f, 18.828327f, 9.184709f, 18.96f, 9.031089f);
        pathInstancePath3.cubicTo(20.444649f, 7.2989993f, 23.05233f, 7.0984087f, 24.784418f, 8.583056f);
        pathInstancePath3.cubicTo(24.898945f, 8.681221f, 25.008007f, 8.785585f, 25.111116f, 8.895679f);
        pathInstancePath3.lineTo(27.96f, 11.937564f);
        pathInstancePath3.lineTo(27.96f, 11.937564f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
