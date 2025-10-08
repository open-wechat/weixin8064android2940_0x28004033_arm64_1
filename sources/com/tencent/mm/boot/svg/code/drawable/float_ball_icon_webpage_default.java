package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_webpage_default extends c {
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
        paintInstancePaint3.setColor(-855310);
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
        paintInstancePaint4.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 29.803303f, 0.70710677f, 0.70710677f, 13.332738f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 16.5f);
        pathInstancePath2.lineTo(1.7777778f, 16.5f);
        pathInstancePath2.lineTo(1.7777778f, 19.5f);
        pathInstancePath2.cubicTo(1.7777778f, 21.00344f, 2.9965582f, 22.222221f, 4.5f, 22.222221f);
        pathInstancePath2.cubicTo(6.003442f, 22.222221f, 7.2222223f, 21.00344f, 7.2222223f, 19.5f);
        pathInstancePath2.lineTo(7.2222223f, 13.5f);
        pathInstancePath2.cubicTo(7.2222223f, 11.996558f, 6.003442f, 10.777778f, 4.5f, 10.777778f);
        pathInstancePath2.lineTo(4.5f, 9.0f);
        pathInstancePath2.cubicTo(6.9852815f, 9.0f, 9.0f, 11.014719f, 9.0f, 13.5f);
        pathInstancePath2.lineTo(9.0f, 19.5f);
        pathInstancePath2.cubicTo(9.0f, 21.985281f, 6.9852815f, 24.0f, 4.5f, 24.0f);
        pathInstancePath2.cubicTo(2.0147185f, 24.0f, 0.0f, 21.985281f, 0.0f, 19.5f);
        pathInstancePath2.lineTo(0.0f, 16.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.0f, 7.5f);
        pathInstancePath3.lineTo(7.2222223f, 7.5f);
        pathInstancePath3.lineTo(7.2222223f, 4.5f);
        pathInstancePath3.cubicTo(7.2222223f, 2.9965582f, 6.003442f, 1.7777778f, 4.5f, 1.7777778f);
        pathInstancePath3.cubicTo(2.9965582f, 1.7777778f, 1.7777778f, 2.9965582f, 1.7777778f, 4.5f);
        pathInstancePath3.lineTo(1.7777778f, 10.5f);
        pathInstancePath3.cubicTo(1.7777778f, 12.003442f, 2.9965582f, 13.222222f, 4.5f, 13.222222f);
        pathInstancePath3.lineTo(4.5f, 15.0f);
        pathInstancePath3.cubicTo(2.0147185f, 15.0f, 0.0f, 12.985281f, 0.0f, 10.5f);
        pathInstancePath3.lineTo(0.0f, 4.5f);
        pathInstancePath3.cubicTo(0.0f, 2.0147185f, 2.0147185f, 4.565388E-16f, 4.5f, 0.0f);
        pathInstancePath3.cubicTo(6.9852815f, -4.565388E-16f, 9.0f, 2.0147185f, 9.0f, 4.5f);
        pathInstancePath3.lineTo(9.0f, 7.5f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
