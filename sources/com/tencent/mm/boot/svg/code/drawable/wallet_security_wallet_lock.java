package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_security_wallet_lock extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.333333f, 0.0f, 1.0f, 0.666667f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-15432210);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.666667f, 0.53333336f);
            pathInstancePath.cubicTo(14.790393f, 0.53333336f, 18.133333f, 3.8762739f, 18.133333f, 8.0f);
            pathInstancePath.cubicTo(18.133333f, 8.441828f, 17.775162f, 8.8f, 17.333334f, 8.8f);
            pathInstancePath.cubicTo(16.891506f, 8.8f, 16.533333f, 8.441828f, 16.533333f, 8.0f);
            pathInstancePath.cubicTo(16.533333f, 4.7599297f, 13.906737f, 2.1333334f, 10.666667f, 2.1333334f);
            pathInstancePath.cubicTo(7.500234f, 2.1333334f, 4.919708f, 4.6418953f, 4.8040466f, 7.7800603f);
            pathInstancePath.lineTo(4.8f, 8.0f);
            pathInstancePath.lineTo(4.8f, 10.666667f);
            pathInstancePath.lineTo(20.133333f, 10.666667f);
            pathInstancePath.cubicTo(20.796076f, 10.666667f, 21.333334f, 11.203925f, 21.333334f, 11.866667f);
            pathInstancePath.lineTo(21.333334f, 25.466667f);
            pathInstancePath.cubicTo(21.333334f, 26.129408f, 20.796076f, 26.666666f, 20.133333f, 26.666666f);
            pathInstancePath.lineTo(1.2f, 26.666666f);
            pathInstancePath.cubicTo(0.5372583f, 26.666666f, 0.0f, 26.129408f, 0.0f, 25.466667f);
            pathInstancePath.lineTo(0.0f, 11.866667f);
            pathInstancePath.cubicTo(0.0f, 11.203925f, 0.5372583f, 10.666667f, 1.2f, 10.666667f);
            pathInstancePath.lineTo(3.2f, 10.666667f);
            pathInstancePath.lineTo(3.2f, 8.0f);
            pathInstancePath.cubicTo(3.2f, 3.8762739f, 6.5429406f, 0.53333336f, 10.666667f, 0.53333336f);
            pathInstancePath.close();
            pathInstancePath.moveTo(19.733334f, 12.266666f);
            pathInstancePath.lineTo(1.6f, 12.266666f);
            pathInstancePath.lineTo(1.6f, 25.066668f);
            pathInstancePath.lineTo(19.733334f, 25.066668f);
            pathInstancePath.lineTo(19.733334f, 12.266666f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.455034f, 14.747661f);
            pathInstancePath.lineTo(16.544966f, 15.919006f);
            pathInstancePath.lineTo(9.380325f, 22.585672f);
            pathInstancePath.cubicTo(9.073209f, 22.871443f, 8.597509f, 22.871443f, 8.290394f, 22.585672f);
            pathInstancePath.lineTo(4.7883677f, 19.327053f);
            pathInstancePath.lineTo(5.878299f, 18.155708f);
            pathInstancePath.lineTo(8.83536f, 20.90724f);
            pathInstancePath.lineTo(15.455034f, 14.747661f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(32.0f, 0.0f);
            pathInstancePath2.lineTo(32.0f, 32.0f);
            pathInstancePath2.lineTo(0.0f, 32.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            c.done(looper);
        }
        return 0;
    }
}
