package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class on_error_info extends c {
    private final int width = 18;
    private final int height = 18;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 18;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -3.0f, 0.0f, 1.0f, -3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-372399);
        paintInstancePaint4.setStrokeWidth(0.8888889f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.838384f, 8.00678f);
        pathInstancePath.cubicTo(15.838384f, 3.5409493f, 12.2929325f, 0.0f, 7.821424f, 0.0f);
        pathInstancePath.cubicTo(3.5454516f, 0.0f, 0.0f, 3.5409493f, 0.0f, 8.00678f);
        pathInstancePath.cubicTo(0.0f, 12.277322f, 3.5454516f, 15.818272f, 7.821424f, 15.818272f);
        pathInstancePath.cubicTo(12.2929325f, 15.818272f, 15.838384f, 12.277322f, 15.838384f, 8.00678f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-372399);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.129927f, 10.750443f);
        pathInstancePath2.cubicTo(8.558716f, 10.750443f, 8.906318f, 11.097604f, 8.906318f, 11.525848f);
        pathInstancePath2.cubicTo(8.906318f, 11.954093f, 8.558716f, 12.301254f, 8.129927f, 12.301254f);
        pathInstancePath2.cubicTo(7.7011375f, 12.301254f, 7.353535f, 11.954093f, 7.353535f, 11.525848f);
        pathInstancePath2.cubicTo(7.353535f, 11.097604f, 7.7011375f, 10.750443f, 8.129927f, 10.750443f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(8.129927f, 4.237037f);
        pathInstancePath2.cubicTo(8.561706f, 4.237037f, 8.890207f, 4.58459f, 8.870334f, 5.013318f);
        pathInstancePath2.lineTo(8.870334f, 5.013318f);
        pathInstancePath2.lineTo(8.675217f, 9.2224865f);
        pathInstancePath2.cubicTo(8.660004f, 9.55068f, 8.383294f, 9.819957f, 8.057353f, 9.819957f);
        pathInstancePath2.lineTo(8.129536f, 9.814037f);
        pathInstancePath2.lineTo(8.1056795f, 9.812137f);
        pathInstancePath2.cubicTo(7.8529983f, 9.770977f, 7.648717f, 9.571741f, 7.596772f, 9.319399f);
        pathInstancePath2.lineTo(7.5846367f, 9.2224865f);
        pathInstancePath2.lineTo(7.38952f, 5.013318f);
        pathInstancePath2.cubicTo(7.3697243f, 4.5862737f, 7.7011375f, 4.237037f, 8.129927f, 4.237037f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
