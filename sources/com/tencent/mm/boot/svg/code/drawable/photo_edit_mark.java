package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class photo_edit_mark extends c {
    private final int width = 54;
    private final int height = 44;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 54;
        }
        if (i16 == 1) {
            return 44;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.5f, 0.0f, 1.0f, 0.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.5f, 0.5f);
        pathInstancePath.lineTo(46.5f, 0.5f);
        pathInstancePath.lineTo(46.5f, 36.5f);
        pathInstancePath.lineTo(0.5f, 36.5f);
        pathInstancePath.lineTo(0.5f, 0.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(42.5f, 2.5f);
        pathInstancePath.lineTo(42.5f, 32.5f);
        pathInstancePath.lineTo(3.5f, 32.5f);
        pathInstancePath.lineTo(3.5f, 2.5f);
        pathInstancePath.lineTo(42.5f, 2.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(51.0f, 42.5f);
        pathInstancePath2.lineTo(52.5f, 42.5f);
        pathInstancePath2.lineTo(52.5f, 7.5f);
        pathInstancePath2.lineTo(49.5f, 7.5f);
        pathInstancePath2.lineTo(49.5f, 39.5f);
        pathInstancePath2.lineTo(5.5f, 39.5f);
        pathInstancePath2.lineTo(5.5f, 42.5f);
        pathInstancePath2.lineTo(51.0f, 42.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(36.170597f, 14.009804f);
        pathInstancePath3.lineTo(28.390347f, 19.793558f);
        pathInstancePath3.lineTo(15.891026f, 9.5f);
        pathInstancePath3.lineTo(0.5576923f, 22.578432f);
        pathInstancePath3.lineTo(0.5576923f, 32.5f);
        pathInstancePath3.lineTo(46.557693f, 32.5f);
        pathInstancePath3.lineTo(46.557693f, 22.578432f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
