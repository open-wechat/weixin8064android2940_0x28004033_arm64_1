package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_delemoji extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.5f, 0.0f);
        pathInstancePath.cubicTo(19.328426f, 0.0f, 20.0f, 0.67157286f, 20.0f, 1.5f);
        pathInstancePath.lineTo(20.0f, 14.5f);
        pathInstancePath.cubicTo(20.0f, 15.328427f, 19.328426f, 16.0f, 18.5f, 16.0f);
        pathInstancePath.lineTo(6.4696865f, 16.0f);
        pathInstancePath.cubicTo(6.00243f, 16.0f, 5.561861f, 15.782256f, 5.278062f, 15.41106f);
        pathInstancePath.lineTo(0.30846515f, 8.91106f);
        pathInstancePath.cubicTo(-0.102702245f, 8.373273f, -0.102702245f, 7.626727f, 0.30846515f, 7.0889397f);
        pathInstancePath.lineTo(5.278062f, 0.58893955f);
        pathInstancePath.cubicTo(5.561861f, 0.21774355f, 6.00243f, 0.0f, 6.4696865f, 0.0f);
        pathInstancePath.lineTo(18.5f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.5f, 1.2f);
        pathInstancePath.lineTo(6.4696865f, 1.2f);
        pathInstancePath.cubicTo(6.376235f, 1.2f, 6.288121f, 1.2435488f, 6.2313614f, 1.3177879f);
        pathInstancePath.lineTo(1.2617648f, 7.817788f);
        pathInstancePath.cubicTo(1.1795312f, 7.9253454f, 1.1795312f, 8.074655f, 1.2617648f, 8.182212f);
        pathInstancePath.lineTo(6.2313614f, 14.682212f);
        pathInstancePath.cubicTo(6.288121f, 14.756452f, 6.376235f, 14.8f, 6.4696865f, 14.8f);
        pathInstancePath.lineTo(18.5f, 14.8f);
        pathInstancePath.cubicTo(18.665686f, 14.8f, 18.8f, 14.665686f, 18.8f, 14.5f);
        pathInstancePath.lineTo(18.8f, 1.5f);
        pathInstancePath.cubicTo(18.8f, 1.3343146f, 18.665686f, 1.2f, 18.5f, 1.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 4.0f);
        pathInstancePath.lineTo(16.0f, 5.0f);
        pathInstancePath.lineTo(13.0f, 8.0f);
        pathInstancePath.lineTo(16.0f, 11.0f);
        pathInstancePath.lineTo(15.0f, 12.0f);
        pathInstancePath.lineTo(12.0f, 9.0f);
        pathInstancePath.lineTo(9.0f, 12.0f);
        pathInstancePath.lineTo(8.0f, 11.0f);
        pathInstancePath.lineTo(11.0f, 8.0f);
        pathInstancePath.lineTo(8.0f, 5.0f);
        pathInstancePath.lineTo(9.0f, 4.0f);
        pathInstancePath.lineTo(12.0f, 7.0f);
        pathInstancePath.lineTo(15.0f, 4.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
