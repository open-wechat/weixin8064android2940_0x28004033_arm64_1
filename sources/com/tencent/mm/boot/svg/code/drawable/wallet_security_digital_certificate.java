package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_security_digital_certificate extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.666667f, 0.0f, 1.0f, 0.333333f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-15616);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(40.0f, 0.0f);
            pathInstancePath.cubicTo(41.47276f, 0.0f, 42.666668f, 1.1939074f, 42.666668f, 2.6666667f);
            pathInstancePath.lineTo(42.666668f, 50.666668f);
            pathInstancePath.cubicTo(42.666668f, 52.139427f, 41.47276f, 53.333332f, 40.0f, 53.333332f);
            pathInstancePath.lineTo(2.6666667f, 53.333332f);
            pathInstancePath.cubicTo(1.1939074f, 53.333332f, 0.0f, 52.139427f, 0.0f, 50.666668f);
            pathInstancePath.lineTo(0.0f, 2.6666667f);
            pathInstancePath.cubicTo(0.0f, 1.1939074f, 1.1939074f, 0.0f, 2.6666667f, 0.0f);
            pathInstancePath.lineTo(40.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.466667f, 3.2f);
            pathInstancePath.lineTo(3.2f, 3.2f);
            pathInstancePath.lineTo(3.2f, 50.133335f);
            pathInstancePath.lineTo(39.466667f, 50.133335f);
            pathInstancePath.lineTo(39.466667f, 3.2f);
            pathInstancePath.close();
            pathInstancePath.moveTo(18.666666f, 18.666666f);
            pathInstancePath.lineTo(18.666666f, 21.866667f);
            pathInstancePath.lineTo(8.0f, 21.866667f);
            pathInstancePath.lineTo(8.0f, 18.666666f);
            pathInstancePath.lineTo(18.666666f, 18.666666f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 10.666667f);
            pathInstancePath.lineTo(24.0f, 13.866667f);
            pathInstancePath.lineTo(8.0f, 13.866667f);
            pathInstancePath.lineTo(8.0f, 10.666667f);
            pathInstancePath.lineTo(24.0f, 10.666667f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(64.0f, 0.0f);
            pathInstancePath2.lineTo(64.0f, 64.0f);
            pathInstancePath2.lineTo(0.0f, 64.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            c.done(looper);
        }
        return 0;
    }
}
