package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class amp1 extends c {
    private final int width = 34;
    private final int height = 51;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 34;
        }
        if (i16 == 1) {
            return 51;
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
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -50.0f, 0.0f, 1.0f, -50.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 50.666668f, 0.0f, 1.0f, 50.25f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 46.666668f);
        pathInstancePath.lineTo(10.0f, 46.666668f);
        pathInstancePath.lineTo(10.0f, 50.0f);
        pathInstancePath.lineTo(0.0f, 50.0f);
        pathInstancePath.lineTo(0.0f, 46.666668f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 40.0f);
        pathInstancePath2.lineTo(13.333333f, 40.0f);
        pathInstancePath2.lineTo(13.333333f, 43.333332f);
        pathInstancePath2.lineTo(0.0f, 43.333332f);
        pathInstancePath2.lineTo(0.0f, 40.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint5, looper));
        canvas.restore();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 33.333332f);
        pathInstancePath3.lineTo(16.666666f, 33.333332f);
        pathInstancePath3.lineTo(16.666666f, 36.666664f);
        pathInstancePath3.lineTo(0.0f, 36.666664f);
        pathInstancePath3.lineTo(0.0f, 33.333332f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath3, c.instancePaint(paintInstancePaint6, looper));
        canvas.restore();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(0.0f, 26.666666f);
        pathInstancePath4.lineTo(20.0f, 26.666666f);
        pathInstancePath4.lineTo(20.0f, 30.0f);
        pathInstancePath4.lineTo(0.0f, 30.0f);
        pathInstancePath4.lineTo(0.0f, 26.666666f);
        pathInstancePath4.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath4, c.instancePaint(paintInstancePaint7, looper));
        canvas.restore();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint8.setColor(-1);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.0f, 20.0f);
        pathInstancePath5.lineTo(23.333334f, 20.0f);
        pathInstancePath5.lineTo(23.333334f, 23.333334f);
        pathInstancePath5.lineTo(0.0f, 23.333334f);
        pathInstancePath5.lineTo(0.0f, 20.0f);
        pathInstancePath5.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath5, c.instancePaint(paintInstancePaint8, looper));
        canvas.restore();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint9.setColor(-1);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(0.0f, 13.333333f);
        pathInstancePath6.lineTo(26.666666f, 13.333333f);
        pathInstancePath6.lineTo(26.666666f, 16.666666f);
        pathInstancePath6.lineTo(0.0f, 16.666666f);
        pathInstancePath6.lineTo(0.0f, 13.333333f);
        pathInstancePath6.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath6, c.instancePaint(paintInstancePaint9, looper));
        canvas.restore();
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint10.setColor(-1);
        Path pathInstancePath7 = c.instancePath(looper);
        pathInstancePath7.moveTo(0.0f, 6.6666665f);
        pathInstancePath7.lineTo(30.0f, 6.6666665f);
        pathInstancePath7.lineTo(30.0f, 10.0f);
        pathInstancePath7.lineTo(0.0f, 10.0f);
        pathInstancePath7.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath7, 1);
        canvas.saveLayerAlpha(null, 76, 31);
        Paint paintInstancePaint11 = c.instancePaint(paintInstancePaint10, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath7, 2);
        canvas.drawPath(pathInstancePath7, paintInstancePaint11);
        canvas.restore();
        Paint paintInstancePaint12 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint12.setColor(-1);
        Path pathInstancePath8 = c.instancePath(looper);
        pathInstancePath8.moveTo(0.0f, 0.0f);
        pathInstancePath8.lineTo(33.333332f, 0.0f);
        pathInstancePath8.lineTo(33.333332f, 3.3333333f);
        pathInstancePath8.lineTo(0.0f, 3.3333333f);
        pathInstancePath8.lineTo(0.0f, 0.0f);
        pathInstancePath8.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath8, c.instancePaint(paintInstancePaint12, looper));
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
