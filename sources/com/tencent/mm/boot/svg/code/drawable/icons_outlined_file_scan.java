package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_file_scan extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.6f, 40.2f);
        pathInstancePath.lineTo(12.6f, 56.4f);
        pathInstancePath.lineTo(50.4f, 56.4f);
        pathInstancePath.lineTo(50.4f, 40.2f);
        pathInstancePath.lineTo(54.0f, 40.2f);
        pathInstancePath.lineTo(54.0f, 57.004063f);
        pathInstancePath.cubicTo(54.0f, 58.66269f, 52.662483f, 60.0f, 51.012573f, 60.0f);
        pathInstancePath.lineTo(11.987426f, 60.0f);
        pathInstancePath.cubicTo(10.346761f, 60.0f, 9.0f, 58.658672f, 9.0f, 57.004063f);
        pathInstancePath.lineTo(9.0f, 40.2f);
        pathInstancePath.lineTo(12.6f, 40.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(0.0f, 36.6f);
        pathInstancePath.lineTo(0.0f, 33.0f);
        pathInstancePath.lineTo(9.0f, 33.0f);
        pathInstancePath.lineTo(9.0f, 2.9959373f);
        pathInstancePath.cubicTo(9.0f, 1.3373097f, 10.337516f, 0.0f, 11.987426f, 0.0f);
        pathInstancePath.lineTo(35.993713f, 0.0f);
        pathInstancePath.lineTo(54.0f, 18.0f);
        pathInstancePath.lineTo(54.0f, 33.0f);
        pathInstancePath.lineTo(60.0f, 33.0f);
        pathInstancePath.lineTo(60.0f, 36.6f);
        pathInstancePath.lineTo(0.0f, 36.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(31.199f, 3.6f);
        pathInstancePath.lineTo(12.6f, 3.6f);
        pathInstancePath.lineTo(12.6f, 33.0f);
        pathInstancePath.lineTo(50.4f, 33.0f);
        pathInstancePath.lineTo(50.4f, 22.799f);
        pathInstancePath.lineTo(36.0f, 22.8f);
        pathInstancePath.cubicTo(33.349033f, 22.8f, 31.2f, 20.650967f, 31.2f, 18.0f);
        pathInstancePath.lineTo(31.199f, 3.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(34.799f, 3.897f);
        pathInstancePath.lineTo(34.8f, 18.0f);
        pathInstancePath.cubicTo(34.8f, 18.662743f, 35.337257f, 19.2f, 36.0f, 19.2f);
        pathInstancePath.lineTo(50.109f, 19.2f);
        pathInstancePath.lineTo(34.799f, 3.897f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
