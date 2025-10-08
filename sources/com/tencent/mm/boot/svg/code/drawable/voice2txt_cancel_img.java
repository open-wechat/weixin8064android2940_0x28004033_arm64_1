package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice2txt_cancel_img extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 80;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 13.333333f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.952621f, 20.0f);
        pathInstancePath.lineTo(28.047379f, 26.094757f);
        pathInstancePath.lineTo(23.333334f, 30.808802f);
        pathInstancePath.lineTo(11.548221f, 19.02369f);
        pathInstancePath.cubicTo(10.246472f, 17.721941f, 10.246472f, 15.611392f, 11.548221f, 14.309644f);
        pathInstancePath.lineTo(23.333334f, 2.5245311f);
        pathInstancePath.lineTo(28.047379f, 7.2385764f);
        pathInstancePath.lineTo(21.952621f, 13.333333f);
        pathInstancePath.lineTo(36.666668f, 13.333333f);
        pathInstancePath.cubicTo(47.71236f, 13.333333f, 56.666668f, 22.287638f, 56.666668f, 33.333332f);
        pathInstancePath.cubicTo(56.666668f, 44.37903f, 47.71236f, 53.333332f, 36.666668f, 53.333332f);
        pathInstancePath.lineTo(0.0f, 53.333332f);
        pathInstancePath.lineTo(0.0f, 46.666668f);
        pathInstancePath.lineTo(36.666668f, 46.666668f);
        pathInstancePath.cubicTo(44.030464f, 46.666668f, 50.0f, 40.69713f, 50.0f, 33.333332f);
        pathInstancePath.cubicTo(50.0f, 25.969536f, 44.030464f, 20.0f, 36.666668f, 20.0f);
        pathInstancePath.lineTo(21.952621f, 20.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
