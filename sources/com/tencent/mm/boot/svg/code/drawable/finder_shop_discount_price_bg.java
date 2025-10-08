package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_shop_discount_price_bg extends c {
    private final int width = 201;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 201;
        }
        if (i16 == 1) {
            return 32;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(-1.7136293E-14f, 0.0f);
        pathInstancePath.lineTo(201.0f, 0.0f);
        pathInstancePath.lineTo(201.0f, 32.0f);
        pathInstancePath.lineTo(-1.7136293E-14f, 32.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 201.0f, 0.0f, -1.7136293E-14f, 0.0f, 32.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.0f, 1.0f, 1.0f, 1.0f, new int[]{-40634, -33971}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.9945219f, 0.104528464f, -12.793014f, -0.104528464f, 0.9945219f, 22.566837f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.992486f, 330.764f);
        pathInstancePath2.lineTo(-1.4669633f, 330.764f);
        pathInstancePath2.cubicTo(-2.4251113f, 319.90546f, -3.0f, 310.31314f, -3.0f, 301.41144f);
        pathInstancePath2.cubicTo(-3.0f, 119.694145f, 153.10147f, -31.903204f, 358.22177f, -63.059124f);
        pathInstancePath2.cubicTo(358.78442f, -64.436295f, 358.78442f, -64.436295f, 359.24298f, -63.059124f);
        pathInstancePath2.cubicTo(383.77155f, -56.26775f, 419.81152f, -20.008703f, 420.76968f, -0.4019586f);
        pathInstancePath2.cubicTo(420.76968f, -0.1333731f, 420.808f, 0.1735818f, 420.808f, 0.44216734f);
        pathInstancePath2.cubicTo(205.83792f, 7.0800667f, 26.85589f, 149.77573f, 9.992486f, 330.764f);
        pathInstancePath2.close();
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint8 = c.instancePaint(looper);
        paintInstancePaint8.setFlags(385);
        paintInstancePaint8.setStyle(Paint.Style.STROKE);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint8.setStrokeMiter(4.0f);
        paintInstancePaint8.setPathEffect(null);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 420.808f, 0.0f, -3.0f, 0.0f, 330.764f, -64.436295f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 0.712871f, 0.14770126f, 0.36606425f, 0.36894768f, new int[]{16777215, 654311423, 16777215}, new float[]{0.0f, 0.5132928f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
