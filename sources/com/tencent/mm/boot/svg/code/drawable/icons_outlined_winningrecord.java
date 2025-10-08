package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_outlined_winningrecord extends c {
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(29.993713f, 0.0f);
        pathInstancePath.lineTo(48.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 57.004063f);
        pathInstancePath.cubicTo(48.0f, 58.66269f, 46.662483f, 60.0f, 45.012573f, 60.0f);
        pathInstancePath.lineTo(2.9874256f, 60.0f);
        pathInstancePath.cubicTo(1.3467606f, 60.0f, 0.0f, 58.658672f, 0.0f, 57.004063f);
        pathInstancePath.lineTo(0.0f, 2.9959373f);
        pathInstancePath.cubicTo(0.0f, 1.3373097f, 1.337516f, 0.0f, 2.9874256f, 0.0f);
        pathInstancePath.lineTo(29.993713f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.197f, 3.597f);
        pathInstancePath.lineTo(3.6f, 3.6f);
        pathInstancePath.lineTo(3.6f, 56.4f);
        pathInstancePath.lineTo(44.4f, 56.4f);
        pathInstancePath.lineTo(44.397f, 22.8f);
        pathInstancePath.lineTo(30.0f, 22.8f);
        pathInstancePath.cubicTo(27.349033f, 22.8f, 25.2f, 20.650967f, 25.2f, 18.0f);
        pathInstancePath.lineTo(25.197f, 3.597f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.106f, 19.2f);
        pathInstancePath.lineTo(28.797f, 3.894f);
        pathInstancePath.lineTo(28.8f, 18.0f);
        pathInstancePath.cubicTo(28.8f, 18.662743f, 29.337257f, 19.2f, 30.0f, 19.2f);
        pathInstancePath.lineTo(44.106f, 19.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 22.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 9.0f);
        pathInstancePath2.lineTo(22.5f, 9.0f);
        pathInstancePath2.lineTo(22.5f, 12.6f);
        pathInstancePath2.lineTo(0.0f, 12.6f);
        pathInstancePath2.lineTo(0.0f, 9.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 18.0f);
        pathInstancePath3.lineTo(12.0f, 18.0f);
        pathInstancePath3.lineTo(12.0f, 21.6f);
        pathInstancePath3.lineTo(0.0f, 21.6f);
        pathInstancePath3.lineTo(0.0f, 18.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(0.0f, 0.0f);
        pathInstancePath4.lineTo(12.0f, 0.0f);
        pathInstancePath4.lineTo(12.0f, 3.6000001f);
        pathInstancePath4.lineTo(0.0f, 3.6000001f);
        pathInstancePath4.lineTo(0.0f, 0.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
