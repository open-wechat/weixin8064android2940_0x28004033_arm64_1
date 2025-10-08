package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class guide_ic_01 extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.saveLayerAlpha(null, 38, 31);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -79.0f, 0.0f, 1.0f, -610.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 79.0f, 0.0f, 1.0f, 610.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(24.0f, 4.0f);
        pathInstancePath.cubicTo(35.045696f, 4.0f, 44.0f, 12.954305f, 44.0f, 24.0f);
        pathInstancePath.cubicTo(44.0f, 35.045696f, 35.045696f, 44.0f, 24.0f, 44.0f);
        pathInstancePath.cubicTo(12.954305f, 44.0f, 4.0f, 35.045696f, 4.0f, 24.0f);
        pathInstancePath.cubicTo(4.0f, 12.954305f, 12.954305f, 4.0f, 24.0f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.0f, 6.4f);
        pathInstancePath.cubicTo(14.279788f, 6.4f, 6.4f, 14.279788f, 6.4f, 24.0f);
        pathInstancePath.cubicTo(6.4f, 33.72021f, 14.279788f, 41.6f, 24.0f, 41.6f);
        pathInstancePath.cubicTo(33.72021f, 41.6f, 41.6f, 33.72021f, 41.6f, 24.0f);
        pathInstancePath.cubicTo(41.6f, 14.279788f, 33.72021f, 6.4f, 24.0f, 6.4f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(2.4f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(26.8f, 22.0f);
        pathInstancePath2.cubicTo(26.8f, 18.907206f, 29.307203f, 16.4f, 32.399998f, 16.4f);
        pathInstancePath2.lineTo(33.2f, 16.4f);
        pathInstancePath2.cubicTo(36.292797f, 16.4f, 38.8f, 18.907206f, 38.8f, 22.0f);
        pathInstancePath2.lineTo(38.8f, 21.999998f);
        pathInstancePath2.cubicTo(38.8f, 25.092793f, 36.292797f, 27.599998f, 33.2f, 27.599998f);
        pathInstancePath2.lineTo(32.399998f, 27.599998f);
        pathInstancePath2.cubicTo(29.307203f, 27.599998f, 26.8f, 25.092793f, 26.8f, 21.999998f);
        pathInstancePath2.lineTo(26.8f, 22.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(2.4f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.2f, 22.0f);
        pathInstancePath3.cubicTo(9.2f, 18.907206f, 11.707205f, 16.4f, 14.799999f, 16.4f);
        pathInstancePath3.lineTo(15.6f, 16.4f);
        pathInstancePath3.cubicTo(18.692795f, 16.4f, 21.2f, 18.907206f, 21.2f, 22.0f);
        pathInstancePath3.lineTo(21.2f, 21.999998f);
        pathInstancePath3.cubicTo(21.2f, 25.092793f, 18.692795f, 27.599998f, 15.6f, 27.599998f);
        pathInstancePath3.lineTo(14.799999f, 27.599998f);
        pathInstancePath3.cubicTo(11.707205f, 27.599998f, 9.2f, 25.092793f, 9.2f, 21.999998f);
        pathInstancePath3.lineTo(9.2f, 22.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(2.4f);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(26.8f, 22.8f);
        pathInstancePath4.cubicTo(26.8f, 21.253603f, 25.546398f, 20.0f, 24.0f, 20.0f);
        pathInstancePath4.cubicTo(22.453602f, 20.0f, 21.2f, 21.253603f, 21.2f, 22.8f);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
