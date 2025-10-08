package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pic_error1 extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 40;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint4.setColor(201326592);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(40.0f, 0.0f);
                pathInstancePath.lineTo(40.0f, 40.0f);
                pathInstancePath.lineTo(0.0f, 40.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint5.setColor(419430400);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.50683f, 3.3333333f);
                pathInstancePath2.cubicTo(17.953913f, 3.3333333f, 18.333334f, 3.7342808f, 18.333334f, 4.2288747f);
                pathInstancePath2.lineTo(18.333334f, 15.771126f);
                pathInstancePath2.cubicTo(18.333334f, 16.267626f, 17.963295f, 16.666666f, 17.50683f, 16.666666f);
                pathInstancePath2.lineTo(2.4931693f, 16.666666f);
                pathInstancePath2.cubicTo(2.046088f, 16.666666f, 1.6666666f, 16.265718f, 1.6666666f, 15.771126f);
                pathInstancePath2.lineTo(1.6666666f, 4.2288747f);
                pathInstancePath2.cubicTo(1.6666666f, 3.7323735f, 2.0367045f, 3.3333333f, 2.4931693f, 3.3333333f);
                pathInstancePath2.lineTo(17.50683f, 3.3333333f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(17.083334f, 4.5833335f);
                pathInstancePath2.lineTo(2.9166667f, 4.5833335f);
                pathInstancePath2.lineTo(2.9166667f, 11.541333f);
                pathInstancePath2.lineTo(6.8327045f, 8.374382f);
                pathInstancePath2.cubicTo(7.218166f, 8.0626545f, 7.8371882f, 8.077773f, 8.208746f, 8.404237f);
                pathInstancePath2.lineTo(11.939102f, 11.681855f);
                pathInstancePath2.lineTo(13.840919f, 10.064582f);
                pathInstancePath2.cubicTo(14.226098f, 9.737031f, 14.838936f, 9.743686f, 15.212859f, 10.079236f);
                pathInstancePath2.lineTo(17.082666f, 11.779333f);
                pathInstancePath2.lineTo(17.083334f, 4.5833335f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint6);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
