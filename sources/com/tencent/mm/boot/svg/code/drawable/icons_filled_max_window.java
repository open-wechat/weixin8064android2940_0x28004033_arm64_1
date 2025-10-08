package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_max_window extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(54.0f, 36.0f);
        pathInstancePath.lineTo(54.0f, 51.0f);
        pathInstancePath.cubicTo(54.0f, 52.656853f, 52.656853f, 54.0f, 51.0f, 54.0f);
        pathInstancePath.lineTo(36.0f, 54.0f);
        pathInstancePath.lineTo(36.0f, 48.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(48.0f, 36.0f);
        pathInstancePath.lineTo(54.0f, 36.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 0.0f);
        pathInstancePath.lineTo(18.0f, 6.0f);
        pathInstancePath.lineTo(6.0f, 6.0f);
        pathInstancePath.lineTo(6.0f, 18.0f);
        pathInstancePath.lineTo(0.0f, 18.0f);
        pathInstancePath.lineTo(0.0f, 3.0f);
        pathInstancePath.cubicTo(0.0f, 1.3431457f, 1.3431457f, 1.9984014E-15f, 3.0f, 1.9984014E-15f);
        pathInstancePath.lineTo(18.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(43.751884f, 6.0f);
        pathInstancePath.lineTo(36.0f, 6.0f);
        pathInstancePath.lineTo(36.0f, 0.0f);
        pathInstancePath.lineTo(51.0f, 0.0f);
        pathInstancePath.cubicTo(52.656853f, -3.043592E-16f, 54.0f, 1.3431457f, 54.0f, 3.0f);
        pathInstancePath.lineTo(54.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 10.240922f);
        pathInstancePath.lineTo(34.90264f, 23.334524f);
        pathInstancePath.lineTo(30.66f, 19.091883f);
        pathInstancePath.lineTo(43.751884f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.2481165f, 47.994526f);
        pathInstancePath.lineTo(18.0f, 47.994526f);
        pathInstancePath.lineTo(18.0f, 53.994526f);
        pathInstancePath.lineTo(3.0f, 53.994526f);
        pathInstancePath.cubicTo(1.3431457f, 53.994526f, 0.0f, 52.65138f, 0.0f, 50.994526f);
        pathInstancePath.lineTo(0.0f, 35.994526f);
        pathInstancePath.lineTo(6.0f, 35.994526f);
        pathInstancePath.lineTo(6.0f, 43.7536f);
        pathInstancePath.lineTo(19.097359f, 30.66f);
        pathInstancePath.lineTo(23.34f, 34.90264f);
        pathInstancePath.lineTo(10.2481165f, 47.994526f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
