package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radio_on_red extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
        paintInstancePaint3.setColor(-899014);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -218.0f, 0.0f, 1.0f, -230.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 224.0f, 0.0f, 1.0f, 236.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 24.0f);
        pathInstancePath.cubicTo(0.0f, 10.8f, 10.8f, 0.0f, 24.0f, 0.0f);
        pathInstancePath.cubicTo(37.2f, 0.0f, 48.0f, 10.8f, 48.0f, 24.0f);
        pathInstancePath.cubicTo(48.0f, 37.2f, 37.2f, 48.0f, 24.0f, 48.0f);
        pathInstancePath.cubicTo(10.8f, 48.0f, 0.0f, 37.2f, 0.0f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.0f, 24.0f);
        pathInstancePath.cubicTo(4.0f, 35.0f, 13.0f, 44.0f, 24.0f, 44.0f);
        pathInstancePath.cubicTo(35.0f, 44.0f, 44.0f, 35.0f, 44.0f, 24.0f);
        pathInstancePath.cubicTo(44.0f, 13.0f, 35.0f, 4.0f, 24.0f, 4.0f);
        pathInstancePath.cubicTo(13.0f, 4.0f, 4.0f, 13.0f, 4.0f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 24.0f);
        pathInstancePath.cubicTo(10.0f, 31.7f, 16.3f, 38.0f, 24.0f, 38.0f);
        pathInstancePath.cubicTo(31.7f, 38.0f, 38.0f, 31.7f, 38.0f, 24.0f);
        pathInstancePath.cubicTo(38.0f, 16.3f, 31.7f, 10.0f, 24.0f, 10.0f);
        pathInstancePath.cubicTo(16.3f, 10.0f, 10.0f, 16.3f, 10.0f, 24.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
