package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_lottery_cheers_right_new extends c {
    private final int width = 35;
    private final int height = 75;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 35;
        }
        if (i16 == 1) {
            return 75;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -274.0f, 0.0f, 1.0f, -210.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 276.0f, 0.0f, 1.0f, 210.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-5642283);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 0.70710677f, -0.70710677f, 5.0389657f, 0.70710677f, 0.70710677f, -3.0010347f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.9820518f, 0.26205194f);
        pathInstancePath.lineTo(8.302052f, 0.26205194f);
        pathInstancePath.lineTo(8.302052f, 8.902052f);
        pathInstancePath.lineTo(3.9820518f, 8.902052f);
        pathInstancePath.lineTo(3.9820518f, 0.26205194f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-29042);
        paintInstancePaint5.setStrokeWidth(4.0f);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 0.9961947f, -0.087155744f, 2.902948f, 0.087155744f, 0.9961947f, -1.7613473f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.622223f, 35.27002f);
        pathInstancePath2.lineTo(15.471107f, 32.228134f);
        pathInstancePath2.cubicTo(17.03054f, 30.563055f, 19.644522f, 30.477413f, 21.309599f, 32.036846f);
        pathInstancePath2.cubicTo(21.419695f, 32.139954f, 21.524057f, 32.249016f, 21.622223f, 32.363544f);
        pathInstancePath2.cubicTo(23.042383f, 34.020397f, 25.536797f, 34.212276f, 27.193651f, 32.792114f);
        pathInstancePath2.cubicTo(27.347271f, 32.660442f, 27.49055f, 32.517162f, 27.622223f, 32.363544f);
        pathInstancePath2.lineTo(30.622223f, 28.863543f);
        pathInstancePath2.lineTo(30.622223f, 28.863543f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-12126);
        paintInstancePaint6.setStrokeWidth(3.456f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(5.76f, 61.4f);
        pathInstancePath3.cubicTo(8.94116f, 61.4f, 11.52f, 63.978844f, 11.52f, 67.16f);
        pathInstancePath3.cubicTo(11.52f, 70.34116f, 8.94116f, 72.920006f, 5.76f, 72.920006f);
        pathInstancePath3.cubicTo(2.5788398f, 72.920006f, 0.0f, 70.34116f, 0.0f, 67.16f);
        pathInstancePath3.cubicTo(0.0f, 63.978844f, 2.5788398f, 61.4f, 5.76f, 61.4f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
