package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_pages extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        paintInstancePaint3.setColor(-28160);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 14.0f, 0.0f, 1.0f, 14.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.892308f, 0.0f, 1.0f, 0.4f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 17.73077f);
        pathInstancePath2.cubicTo(0.0f, 17.454628f, 0.22385761f, 17.23077f, 0.5f, 17.23077f);
        pathInstancePath2.lineTo(18.207693f, 17.23077f);
        pathInstancePath2.cubicTo(18.483835f, 17.23077f, 18.707693f, 17.454628f, 18.707693f, 17.73077f);
        pathInstancePath2.lineTo(18.707693f, 17.73077f);
        pathInstancePath2.cubicTo(18.707693f, 18.006912f, 18.483835f, 18.23077f, 18.207693f, 18.23077f);
        pathInstancePath2.lineTo(0.5f, 18.23077f);
        pathInstancePath2.cubicTo(0.22385761f, 18.23077f, 0.0f, 18.006912f, 0.0f, 17.73077f);
        pathInstancePath2.lineTo(0.0f, 17.73077f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 0.70710677f, -0.70710677f, 8.598819f, 0.70710677f, 0.70710677f, -3.5617476f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.703012f, 6.054795f);
        pathInstancePath3.cubicTo(9.661864f, 8.2097f, 9.477281f, 11.611098f, 9.149263f, 16.258991f);
        pathInstancePath3.lineTo(8.048376f, 16.258991f);
        pathInstancePath3.cubicTo(7.720358f, 11.611098f, 7.5357747f, 8.2097f, 7.4946265f, 6.054795f);
        pathInstancePath3.lineTo(9.703012f, 6.054795f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(9.711865f, 5.2044454f);
        pathInstancePath3.lineTo(7.4857736f, 5.2044454f);
        pathInstancePath3.cubicTo(7.4857736f, 3.151405f, 7.555957f, 0.86601716f, 7.6963243f, -1.6517187f);
        pathInstancePath3.cubicTo(7.7212486f, -2.0988798f, 8.091116f, -2.4487016f, 8.538972f, -2.4487016f);
        pathInstancePath3.lineTo(8.658668f, -2.4487014f);
        pathInstancePath3.cubicTo(9.10652f, -2.4487014f, 9.476385f, -2.0988822f, 9.501314f, -1.6517242f);
        pathInstancePath3.cubicTo(9.641682f, 0.86601377f, 9.711865f, 3.1514037f, 9.711865f, 5.2044454f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(9.088652f, 17.10934f);
        pathInstancePath3.cubicTo(9.068558f, 17.388567f, 9.047978f, 17.672018f, 9.026913f, 17.95969f);
        pathInstancePath3.lineTo(8.765283f, 19.518766f);
        pathInstancePath3.cubicTo(8.749855f, 19.610703f, 8.662821f, 19.672724f, 8.570885f, 19.657297f);
        pathInstancePath3.cubicTo(8.499893f, 19.645384f, 8.444269f, 19.589758f, 8.432356f, 19.518766f);
        pathInstancePath3.lineTo(8.170726f, 17.95969f);
        pathInstancePath3.cubicTo(8.14966f, 17.672018f, 8.129081f, 17.388567f, 8.108988f, 17.10934f);
        pathInstancePath3.lineTo(9.088652f, 17.10934f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
