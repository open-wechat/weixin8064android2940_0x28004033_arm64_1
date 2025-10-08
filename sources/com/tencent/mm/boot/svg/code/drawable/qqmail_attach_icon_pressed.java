package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class qqmail_attach_icon_pressed extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        paintInstancePaint3.setColor(-10653805);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 48.0f, 0.70710677f, 0.70710677f, -19.882248f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(62.0f, 28.517904f);
        pathInstancePath.lineTo(62.0f, 66.0f);
        pathInstancePath.lineTo(67.0f, 66.0f);
        pathInstancePath.lineTo(67.0f, 28.517904f);
        pathInstancePath.cubicTo(66.99998f, 28.51194f, 67.0f, 28.505972f, 67.0f, 28.5f);
        pathInstancePath.cubicTo(67.0f, 27.119287f, 65.880714f, 26.0f, 64.5f, 26.0f);
        pathInstancePath.cubicTo(63.11929f, 26.0f, 62.0f, 27.119287f, 62.0f, 28.5f);
        pathInstancePath.cubicTo(62.0f, 28.505972f, 62.00002f, 28.51194f, 62.00006f, 28.517904f);
        pathInstancePath.close();
        pathInstancePath.moveTo(40.0f, 39.482143f);
        pathInstancePath.lineTo(40.0f, 66.0f);
        pathInstancePath.lineTo(45.0f, 66.0f);
        pathInstancePath.lineTo(45.0f, 39.482143f);
        pathInstancePath.cubicTo(44.990337f, 38.10965f, 43.874756f, 37.0f, 42.5f, 37.0f);
        pathInstancePath.cubicTo(41.125244f, 37.0f, 40.009663f, 38.10965f, 40.00006f, 39.482143f);
        pathInstancePath.lineTo(40.0f, 39.482143f);
        pathInstancePath.close();
        pathInstancePath.moveTo(55.99748f, 24.0f);
        pathInstancePath.cubicTo(55.857f, 16.7968f, 49.867767f, 11.0f, 42.5f, 11.0f);
        pathInstancePath.cubicTo(35.132233f, 11.0f, 29.143f, 16.7968f, 29.002523f, 24.0f);
        pathInstancePath.lineTo(34.01446f, 24.0f);
        pathInstancePath.cubicTo(34.27327f, 19.538311f, 37.973427f, 16.0f, 42.5f, 16.0f);
        pathInstancePath.cubicTo(47.026573f, 16.0f, 50.72673f, 19.538311f, 50.98554f, 24.0f);
        pathInstancePath.lineTo(55.99748f, 24.0f);
        pathInstancePath.lineTo(55.99748f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(67.0f, 66.0f);
        pathInstancePath.cubicTo(67.0f, 76.49341f, 58.493412f, 85.0f, 48.0f, 85.0f);
        pathInstancePath.cubicTo(37.506588f, 85.0f, 29.0f, 76.49341f, 29.0f, 66.0f);
        pathInstancePath.lineTo(34.0f, 66.0f);
        pathInstancePath.cubicTo(34.0f, 73.73199f, 40.268013f, 80.0f, 48.0f, 80.0f);
        pathInstancePath.cubicTo(55.731987f, 80.0f, 62.0f, 73.73199f, 62.0f, 66.0f);
        pathInstancePath.lineTo(67.0f, 66.0f);
        pathInstancePath.lineTo(67.0f, 66.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(56.0f, 66.0f);
        pathInstancePath.cubicTo(56.0f, 70.41828f, 52.418278f, 74.0f, 48.0f, 74.0f);
        pathInstancePath.cubicTo(43.581722f, 74.0f, 40.0f, 70.41828f, 40.0f, 66.0f);
        pathInstancePath.lineTo(45.0f, 66.0f);
        pathInstancePath.cubicTo(45.0f, 67.65685f, 46.343147f, 69.0f, 48.0f, 69.0f);
        pathInstancePath.cubicTo(49.656853f, 69.0f, 51.0f, 67.65685f, 51.0f, 66.0f);
        pathInstancePath.lineTo(56.0f, 66.0f);
        pathInstancePath.lineTo(56.0f, 66.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.0f, 24.0f);
        pathInstancePath.lineTo(34.0f, 24.0f);
        pathInstancePath.lineTo(34.0f, 66.0f);
        pathInstancePath.lineTo(29.0f, 66.0f);
        pathInstancePath.lineTo(29.0f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.0f, 24.0f);
        pathInstancePath.lineTo(56.0f, 24.0f);
        pathInstancePath.lineTo(56.0f, 66.0f);
        pathInstancePath.lineTo(51.0f, 66.0f);
        pathInstancePath.lineTo(51.0f, 24.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
