package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class websearch_icon_emoji extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-5066062);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -72.0f, 0.0f, 1.0f, -603.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 66.0f, 0.0f, 1.0f, 602.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 1.5f, 0.0f, 1.0f, 1.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.5f, 14.1f);
        pathInstancePath.cubicTo(11.14508f, 14.1f, 14.1f, 11.14508f, 14.1f, 7.5f);
        pathInstancePath.cubicTo(14.1f, 3.8549206f, 11.14508f, 0.9f, 7.5f, 0.9f);
        pathInstancePath.cubicTo(3.8549206f, 0.9f, 0.9f, 3.8549206f, 0.9f, 7.5f);
        pathInstancePath.cubicTo(0.9f, 11.14508f, 3.8549206f, 14.1f, 7.5f, 14.1f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 15.0f);
        pathInstancePath.cubicTo(3.3578644f, 15.0f, 0.0f, 11.642136f, 0.0f, 7.5f);
        pathInstancePath.cubicTo(0.0f, 3.3578644f, 3.3578644f, 0.0f, 7.5f, 0.0f);
        pathInstancePath.cubicTo(11.642136f, 0.0f, 15.0f, 3.3578644f, 15.0f, 7.5f);
        pathInstancePath.cubicTo(15.0f, 11.642136f, 11.642136f, 15.0f, 7.5f, 15.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.5f, 11.475f);
        pathInstancePath2.cubicTo(9.177456f, 11.475f, 10.586946f, 10.327704f, 10.986585f, 8.775f);
        pathInstancePath2.lineTo(4.013416f, 8.775f);
        pathInstancePath2.cubicTo(4.4130545f, 10.327704f, 5.8225446f, 11.475f, 7.5f, 11.475f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(3.0f, 7.875f);
        pathInstancePath2.lineTo(12.0f, 7.875f);
        pathInstancePath2.cubicTo(12.0f, 10.360281f, 9.985281f, 12.375f, 7.5f, 12.375f);
        pathInstancePath2.cubicTo(5.0147185f, 12.375f, 3.0f, 10.360281f, 3.0f, 7.875f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.875f, 6.375f);
        pathInstancePath3.cubicTo(4.2536798f, 6.375f, 3.75f, 5.8713202f, 3.75f, 5.25f);
        pathInstancePath3.cubicTo(3.75f, 4.6286798f, 4.2536798f, 4.125f, 4.875f, 4.125f);
        pathInstancePath3.cubicTo(5.4963202f, 4.125f, 6.0f, 4.6286798f, 6.0f, 5.25f);
        pathInstancePath3.cubicTo(6.0f, 5.8713202f, 5.4963202f, 6.375f, 4.875f, 6.375f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(10.125f, 6.375f);
        pathInstancePath3.cubicTo(9.503679f, 6.375f, 9.0f, 5.8713202f, 9.0f, 5.25f);
        pathInstancePath3.cubicTo(9.0f, 4.6286798f, 9.503679f, 4.125f, 10.125f, 4.125f);
        pathInstancePath3.cubicTo(10.746321f, 4.125f, 11.25f, 4.6286798f, 11.25f, 5.25f);
        pathInstancePath3.cubicTo(11.25f, 5.8713202f, 10.746321f, 6.375f, 10.125f, 6.375f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
